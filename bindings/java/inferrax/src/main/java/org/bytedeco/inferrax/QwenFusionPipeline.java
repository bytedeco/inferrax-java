package org.bytedeco.inferrax;
import java.nio.file.Path;
import java.util.List;
import org.bytedeco.inferrax.InferraxRouter;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.pytorch.*;
import org.bytedeco.pytorch.global.torch;
import org.bytedeco.pytorch.llm.tokenizers.FastTokenizer;
import org.bytedeco.pytorch.llm.transformers.PretrainedConfig;
import org.bytedeco.pytorch.llm.transformers.generation.GenerationConfig;
import org.bytedeco.pytorch.llm.transformers.loading.WeightLoader;
import org.bytedeco.pytorch.llm.transformers.mapping.WeightMap;
import org.bytedeco.pytorch.llm.transformers.modeling.Qwen3ForCausalLM;
import org.bytedeco.pytorch.llm.transformers.modeling.ModelingAttention;
import org.bytedeco.pytorch.llm.transformers.modeling.ModelingRope;
import org.bytedeco.pytorch.data.safetensors.router.SafetensorsRouter;
import java.nio.file.*;
import java.util.*;
public final class QwenFusionPipeline implements AutoCloseable{
 public final Path dir; public PretrainedConfig cfg; public FastTokenizer tok; public Qwen3ForCausalLM model;
 public Device device= new Device(torch.kCUDA(),(byte)0); public boolean cudaAvailable=false; public SafetensorsRouter.Backend stBackend;
 private QwenFusionPipeline(Path d){dir=d;}
 public static QwenFusionPipeline Open(Path dir)throws Exception{ var p=new QwenFusionPipeline(dir); p.Init(); return p; }
 public void Init()throws Exception{
  cudaAvailable=torch.cuda_is_available();
  torch.manual_seed(42);
  cfg=PretrainedConfig.fromDirectory(dir);
  tok=FastTokenizer.fromDirectory(dir);
  stBackend=InferraxRouter.SafetensorsBackend();
  // Transpiled checkpoint smoke: summary + embed row
  try(Checkpoint ck=Checkpoint.Open(dir)){ System.out.println("INFERRAX_CKPT "+ck.Summary()); System.out.println("INFERRAX_EOS "+ck.EosJson()); float[] r=ck.Row("model.embed_tokens",0); System.out.println("INFERRAX_EMBED_ROW0 len="+r.length+" first="+r[0]+" norm2="+Norm2(r)); }
  model=new Qwen3ForCausalLM(cfg);
  WeightLoader.LoadReport rep=WeightLoader.loadAndBind(model,dir,WeightMap.identity(),WeightLoader.BindMode.ZERO_COPY,true,false,Set.of("lm_head.weight"),device);
  System.out.println("WEIGHTLOAD "+rep);
  try{ model.to(device,torch.ScalarType.BFloat16,false);}catch(Throwable t){System.out.println("to bf16 skip "+t);}
  model.to(device,false); model.retieWordEmbeddings(); model.eval();
 }
 static double Norm2(float[] a){double s=0;for(float v:a)s+=(double)v*v;return Math.sqrt(s);}
 public int[] Encode(String s){return tok.encodeToIds(s,true);}
 public String Decode(int[] ids){return tok.decode(ids,true);}
 public String GenerateText(String prompt,int maxNew){
  int[] ids=Encode(prompt);
  GenerationConfig gc=GenerationConfig.builder().maxNewTokens(maxNew).doSample(false).eosStop(true).eosTokenIds(EosList()).useCache(false).build();
  long t0=System.nanoTime(); int[] out;
  try(NoGradGuard g=new NoGradGuard()){ out=model.generate(ids,gc); }
  Reclaim();
  long ms=(System.nanoTime()-t0)/1000000;
  System.out.println("GEN ms="+ms+" promptTok="+ids.length+" outTok="+out.length);
  return Decode(out);
 }
 public static void Reclaim(){
   for(int i=0;i<3;i++){ System.gc(); try{ Thread.sleep(20); }catch(Throwable ignored){} }
   try{ org.bytedeco.javacpp.Pointer.deallocateReferences(); }catch(Throwable ignored){}
   try{ torch.emptyCache(); }catch(Throwable ignored){}
 }
 private List<Integer> EosList(){List<Integer> l=new ArrayList<>(); if(cfg!=null)l.add(cfg.eosTokenId()); l.add(151645);l.add(151643); return l;}
 public Tensor ForwardLogits(int[] ids){
  Tensor t=torch.tensor(ids).to(device,torch.ScalarType.Long).unsqueeze(0);
  try{
   try(NoGradGuard g=new NoGradGuard()){ return model.forward(t); }
  } finally { try{ t.close(); }catch(Throwable ignored){} }
 }
 public int GreedyNext(int[] ids){
  Tensor logits=ForwardLogits(ids);
  Tensor last=null;
  try{
   last=logits.select(1,logits.size(1)-1).to(torch.ScalarType.Float).cpu().contiguous();
   long n=last.numel(); float[] arr=new float[(int)n];
   org.bytedeco.javacpp.FloatPointer p=last.data_ptr_float(); if(p!=null) p.get(arr);
   return InferraxRouter.GreedyToken(arr,InferraxRouter.GetDefaultBackend());
  } finally {
   try{ if(last!=null) last.close(); }catch(Throwable ignored){}
   try{ logits.close(); }catch(Throwable ignored){}
   Reclaim();
  }
 }
 public long ParamCount(){long n=0; for(var e:WeightLoader.collectNamedParameters(model).entrySet()){try{n+=e.getValue().numel();}catch(Throwable ignored){}} return n;}
 
 // ---------- fused KV-cache batched generation (PascalCase) ----------
 private static void CloseQuiet(Tensor t){ if(t!=null){ try{t.close();}catch(Throwable ignored){} } }
 private int PadId(){ try{ int id=cfg.padTokenId(); if(id>0) return id; }catch(Throwable ignored){} return 151643; }
 private Tensor AdditiveMask(Tensor allowFloat){
   // allowFloat in {0,1} broadcastable -> additive mask: allow*1e9-1e9 (0 for allow, -1e9 for deny), bf16
   Tensor m = allowFloat.to(torch.ScalarType.Float).mul(new Scalar(1e9)).add(new Scalar(-1e9));
   return m.to(torch.ScalarType.BFloat16);
 }
 private Tensor FusedLayer(Tensor x, Qwen3ForCausalLM.Qwen3DecoderLayer layer, Tensor cacheK, Tensor cacheV,
                           int startCol, long[] ropeOffsets, Tensor mask){
   ModelingAttention attn = layer.self_attn;
   long B = x.size(0), T = x.size(1);
   int nH = attn.nHeads(), nKv = attn.nKvHeads(), hd = attn.headDim();
   Tensor h = layer.input_layernorm.forward(x);
   Tensor q = attn.q_proj.forward(h).view(B,T,nH,hd);
   Tensor k = attn.k_proj.forward(h).view(B,T,nKv,hd);
   Tensor v = attn.v_proj.forward(h).view(B,T,nKv,hd);
   CloseQuiet(h);
   if (attn.useQkNorm()){ Tensor qn = attn.q_norm.forward(q); CloseQuiet(q); q = qn; Tensor kn = attn.k_norm.forward(k); CloseQuiet(k); k = kn; }
   q = q.transpose(1,2); k = k.transpose(1,2); v = v.transpose(1,2);
   double theta = cfg.ropeTheta();
   Tensor qr = ModelingRope.applyBatched(q, theta, ropeOffsets); CloseQuiet(q); q = qr;
   Tensor kr = ModelingRope.applyBatched(k, theta, ropeOffsets); CloseQuiet(k); k = kr;
   // write new K/V into preallocated cache at [startCol, startCol+T)
   Tensor kNarrow = cacheK.narrow(2, startCol, T); kNarrow.copy_(kr); CloseQuiet(kNarrow);
   Tensor vNarrow = cacheV.narrow(2, startCol, T); vNarrow.copy_(v); CloseQuiet(vNarrow);
   CloseQuiet(kr);
   Tensor fullK = cacheK.narrow(2, 0, startCol + T);
   Tensor fullV = cacheV.narrow(2, 0, startCol + T);
   double scale = 1.0/Math.sqrt(hd);
   Tensor y = torch.scaled_dot_product_attention(q, fullK, fullV, new TensorOptional(mask), 0.0d, false, new DoubleOptional(scale), true);
   CloseQuiet(fullK); CloseQuiet(fullV); CloseQuiet(q); CloseQuiet(v);
   Tensor y2 = y.transpose(1,2).contiguous().view(B,T,(long)nH*hd); CloseQuiet(y);
   Tensor o = attn.o_proj.forward(y2); CloseQuiet(y2);
   Tensor out = x.add(o); CloseQuiet(o);
   Tensor mh = layer.post_attention_layernorm.forward(out);
   Tensor down = layer.mlp.forward(mh); CloseQuiet(mh);
   Tensor res = out.add(down); CloseQuiet(out); CloseQuiet(down);
   return res;
 }
 private int[] ArgmaxRows(Tensor logits2d){
   Tensor idx = torch.argmax(logits2d, new LongOptional(1L), false);
   Tensor cpu = idx.to(torch.ScalarType.Long).cpu().contiguous();
   long n = cpu.numel(); int[] out = new int[(int)n];
   org.bytedeco.javacpp.LongPointer ptr = cpu.data_ptr_long();
   if (ptr != null) for(int i=0;i<n;i++) out[i]=(int)ptr.get(i);
   CloseQuiet(idx); CloseQuiet(cpu);
   return out;
 }
 public List<int[]> GenerateBatchCached(List<String> prompts, int maxNew, int batchSize){
   List<int[]> results = new ArrayList<>();
   if (prompts == null || prompts.isEmpty()) return results;
   int bs = Math.max(1, batchSize);
   Set<Integer> eos = new HashSet<>(EosList());
   int nLayers = cfg.numHiddenLayers(), nKv = cfg.numKeyValueHeads(), hd = cfg.headDim();
   int padId = PadId();
   for (int g0 = 0; g0 < prompts.size(); g0 += bs){
     List<String> group = prompts.subList(g0, Math.min(prompts.size(), g0+bs));
     int B = group.size();
     List<int[]> promptIds = new ArrayList<>();
     int maxP = 0;
     for (String pr : group){ int[] ids = Encode(pr); promptIds.add(ids); maxP = Math.max(maxP, ids.length); }
     if (maxP == 0) maxP = 1;
     long[] pads = new long[B]; long[] promptLens = new long[B];
     long[][] input = new long[B][maxP];
     for (int b=0;b<B;b++){ pads[b]=maxP-promptIds.get(b).length; promptLens[b]=promptIds.get(b).length;
       for(int i=0;i<maxP;i++) input[b][i] = i < pads[b] ? padId : promptIds.get(b)[i-(int)pads[b]]; }
     int maxLen = maxP + Math.max(0,maxNew);
     Tensor[] cacheKs = new Tensor[nLayers]; Tensor[] cacheVs = new Tensor[nLayers];
     TensorOptions bf16dev = new TensorOptions(torch.ScalarType.BFloat16).device(new DeviceOptional(device));
     for(int l=0;l<nLayers;l++){ cacheKs[l]=torch.zeros(new long[]{B,nKv,maxLen,hd}, bf16dev); cacheVs[l]=torch.zeros(new long[]{B,nKv,maxLen,hd}, bf16dev); }
     List<List<Integer>> seqs = new ArrayList<>();
     for(int b=0;b<B;b++){ List<Integer> s=new ArrayList<>(); for(int id:promptIds.get(b)) s.add(id); seqs.add(s); }
     boolean[] finished = new boolean[B];
     int generatedTotalMax = Math.max(0,maxNew);
     try (NoGradGuard guard = new NoGradGuard()){
       // ---- prefill (batched, left-padded, negative RoPE offsets for pad rows) ----
       Tensor idsT = torch.tensor(input).to(device, torch.ScalarType.Long);
       Tensor x = model.model.embed_tokens.forward(idsT); CloseQuiet(idsT);
       Tensor preMask = null;
       try{
         Tensor colIdx = torch.arange(new Scalar((long)maxP), new TensorOptions(torch.ScalarType.Long).device(new DeviceOptional(device))).reshape(new long[]{1,1,1,maxP});
         Tensor rowIdx = torch.arange(new Scalar((long)maxP), new TensorOptions(torch.ScalarType.Long).device(new DeviceOptional(device))).reshape(new long[]{1,1,maxP,1});
         Tensor padCol = torch.tensor(pads).to(device, torch.ScalarType.Long).reshape(new long[]{B,1,1,1});
         Tensor ge = colIdx.ge(padCol);
         Tensor le = colIdx.le(rowIdx);
         Tensor allowF = ge.to(torch.ScalarType.Float).mul(le.to(torch.ScalarType.Float));
         CloseQuiet(colIdx); CloseQuiet(rowIdx); CloseQuiet(padCol); CloseQuiet(ge); CloseQuiet(le);
         preMask = AdditiveMask(allowF); CloseQuiet(allowF);
         long[] ropeOff = new long[B]; for(int b=0;b<B;b++) ropeOff[b]=-pads[b];
         for(int l=0;l<nLayers;l++){ Tensor nx = FusedLayer(x, model.model.layers.get(l), cacheKs[l], cacheVs[l], 0, ropeOff, preMask); CloseQuiet(x); x=nx; }
         Tensor normed = model.model.norm.forward(x); CloseQuiet(x); x=normed;
       } finally { CloseQuiet(preMask); }
       Tensor logits = model.lmHead().forward(x); CloseQuiet(x);
       Tensor lastLogits = logits.select(1, maxP-1L); CloseQuiet(logits);
       int[] next = ArgmaxRows(lastLogits); CloseQuiet(lastLogits);
       int[] genCount = new int[B];
       for(int b=0;b<B;b++){
         if (generatedTotalMax==0){ finished[b]=true; continue; }
         seqs.get(b).add(next[b]); genCount[b]=1;
         if (eos.contains(next[b])) finished[b]=true;
       }
       // ---- decode steps ----
       int[] cur = next.clone();
       for(int step=0; step<generatedTotalMax-1; step++){
         boolean anyActive=false; for(boolean f:finished) if(!f){anyActive=true;break;}
         if(!anyActive) break;
         int col = maxP+step;
         long[][] stepInput = new long[B][1]; for(int b=0;b<B;b++) stepInput[b][0]=cur[b];
         long[] ropeOff = new long[B]; for(int b=0;b<B;b++) ropeOff[b]=promptLens[b]+step;
         Tensor sIds = torch.tensor(stepInput).to(device, torch.ScalarType.Long);
         Tensor sx = model.model.embed_tokens.forward(sIds); CloseQuiet(sIds);
         Tensor dMask = null;
         try{
           int totalLen = col+1;
           Tensor colIdx = torch.arange(new Scalar((long)totalLen), new TensorOptions(torch.ScalarType.Long).device(new DeviceOptional(device))).reshape(new long[]{1,1,1,totalLen});
           Tensor padCol = torch.tensor(pads).to(device, torch.ScalarType.Long).reshape(new long[]{B,1,1,1});
           Tensor ge = colIdx.ge(padCol);
           Tensor allowF = ge.to(torch.ScalarType.Float);
           CloseQuiet(colIdx); CloseQuiet(padCol); CloseQuiet(ge);
           dMask = AdditiveMask(allowF); CloseQuiet(allowF);
           for(int l=0;l<nLayers;l++){ Tensor nx = FusedLayer(sx, model.model.layers.get(l), cacheKs[l], cacheVs[l], col, ropeOff, dMask); CloseQuiet(sx); sx=nx; }
           Tensor normed = model.model.norm.forward(sx); CloseQuiet(sx); sx=normed;
         } finally { CloseQuiet(dMask); }
         Tensor slogits = model.lmHead().forward(sx); CloseQuiet(sx);
         Tensor slast = slogits.select(1, 0L); CloseQuiet(slogits);
         int[] snext = ArgmaxRows(slast); CloseQuiet(slast);
         for(int b=0;b<B;b++){
           if(!finished[b]){ seqs.get(b).add(snext[b]); genCount[b]++; if(eos.contains(snext[b])) finished[b]=true; }
           cur[b]=snext[b];
         }
       }
     } finally {
       for(int l=0;l<nLayers;l++){ CloseQuiet(cacheKs[l]); CloseQuiet(cacheVs[l]); }
     }
     for(List<Integer> s: seqs){ int[] a=new int[s.size()]; for(int i=0;i<s.size();i++) a[i]=s.get(i); results.add(a); }
   }
   return results;
 }
 public String GenerateTextCached(String prompt,int maxNew,int batchSize){
   List<int[]> out = GenerateBatchCached(List.of(prompt), maxNew, batchSize);
   return Decode(out.get(0));
 }
public void close(){try{if(tok!=null)tok.close();}catch(Throwable ignored){} try{if(model!=null)model.close();}catch(Throwable ignored){}}
}
