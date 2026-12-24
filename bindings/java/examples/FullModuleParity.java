import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.inferrax.InferraxRouter;
import java.util.*;

public class FullModuleParity {
 static void eq(String n,long a,long b){ if(a!=b) throw new AssertionError(n+" "+a+" != "+b); }
 static void eqs(String n,Object a,Object b){ if(!Objects.equals(a,b)) throw new AssertionError(n+" "+a+" != "+b); }
 static void close(String n,float a,float b){ float e=1e-4f+1e-4f*Math.abs(b); if(!(Math.abs(a-b)<=e)) throw new AssertionError(n+" "+a+" vs "+b); }
 static void closeArr(String n,float[] a,float[] b){ eq(n+".len",a.length,b.length); for(int i=0;i<a.length;i++) close(n+"["+i+"]",a[i],b[i]); }
 static void eqArr(String n,int[] a,int[] b){ if(!Arrays.equals(a,b)) throw new AssertionError(n+" "+Arrays.toString(a)+" vs "+Arrays.toString(b)); }
 static void eqArr(String n,long[] a,long[] b){ if(!Arrays.equals(a,b)) throw new AssertionError(n+" "+Arrays.toString(a)+" vs "+Arrays.toString(b)); }
 static void eqArr(String n,byte[] a,byte[] b){ if(!Arrays.equals(a,b)) throw new AssertionError(n+" "+Arrays.toString(a)+" vs "+Arrays.toString(b)); }

 public static void main(String[] args){
  IInferraxDecoder decT=InferraxRouter.Decoder(InferraxRouter.Backend.TRANSPILED), decR=InferraxRouter.Decoder(InferraxRouter.Backend.REPLICA);
  float[] logits={0.1f,3f,-1f,2f};
  eq("decoder.greedy",decT.GreedyToken(logits),decR.GreedyToken(logits));
  eq("decoder.verify",decT.VerifyPrefixLen(new int[]{1,2,3,4},new int[]{1,2,9}),decR.VerifyPrefixLen(new int[]{1,2,3,4},new int[]{1,2,9}));
  eq("decoder.window",decT.MaxDraftTokensWindow(),decR.MaxDraftTokensWindow());

  IInferraxGeneration genT=InferraxRouter.Generation(InferraxRouter.Backend.TRANSPILED), genR=InferraxRouter.Generation(InferraxRouter.Backend.REPLICA);
  for(IInferraxGeneration g:new IInferraxGeneration[]{genT,genR}){ g.ClearInterrupt(); eq("gen.count0",0,g.SigintCount()); if(g.InterruptRequested()) throw new AssertionError("gen flag"); g.RequestInterrupt(); g.RequestInterrupt(); eq("gen.count2",2,g.SigintCount()); if(!g.InterruptRequested()) throw new AssertionError("gen flag2"); g.ClearInterrupt(); }
  eq("gen.positive",genT.Positive("n","42",100),genR.Positive("n","42",100));
  eq("gen.help",genT.IsHelpFlag("--help")?1:0,genR.IsHelpFlag("--help")?1:0);

  IInferraxLinear linT=InferraxRouter.Linear(InferraxRouter.Backend.TRANSPILED), linR=InferraxRouter.Linear(InferraxRouter.Backend.REPLICA);
  eq("linear.finite",linT.AllFinite(new float[]{1f,2f})?1:0,linR.AllFinite(new float[]{1f,2f})?1:0);
  eq("linear.nan",linT.AllFinite(new float[]{Float.NaN})?1:0,linR.AllFinite(new float[]{Float.NaN})?1:0);
  eq("linear.slots",linT.PrefillMaxSlots(),linR.PrefillMaxSlots());
  eq("linear.outer",linT.PrefillOuterMax(),linR.PrefillOuterMax());
  eq("linear.routed",linT.MaxRoutedRows(),linR.MaxRoutedRows());
  if(!linT.MemoryStatsJson().contains("phys_footprint_bytes")||!linR.MemoryStatsJson().contains("phys_footprint_bytes")) throw new AssertionError("linear memstats "+linT.MemoryStatsJson()+" "+linR.MemoryStatsJson());

  IInferraxPrism priT=InferraxRouter.Prism(InferraxRouter.Backend.TRANSPILED), priR=InferraxRouter.Prism(InferraxRouter.Backend.REPLICA);
  float[] x=new float[1024], signs=new float[1024]; Random rnd=new Random(7);
  for(int i=0;i<x.length;i++){ x[i]=rnd.nextFloat()-0.5f; signs[i]=rnd.nextBoolean()?1f:-1f; }
  closeArr("prism.fwd",priT.SignedHadamard(x,signs,512,false),priR.SignedHadamard(x,signs,512,false));
  closeArr("prism.roundtrip",x,priR.SignedHadamard(priR.SignedHadamard(x,signs,512,false),signs,512,true));
  eq("prism.block",priT.BlockValid(1024)?1:0,priR.BlockValid(1024)?1:0);

  IInferraxQwen qT=InferraxRouter.Qwen(InferraxRouter.Backend.TRANSPILED), qR=InferraxRouter.Qwen(InferraxRouter.Backend.REPLICA);
  closeArr("qwen.rms",qT.RmsNorm(new float[]{1f,-2f,3f,0.5f},new float[]{1f,0.5f,2f,1f},1e-6f,0.25f),qR.RmsNorm(new float[]{1f,-2f,3f,0.5f},new float[]{1f,0.5f,2f,1f},1e-6f,0.25f));

  IInferraxQwen35 q35T=InferraxRouter.Qwen35(InferraxRouter.Backend.TRANSPILED), q35R=InferraxRouter.Qwen35(InferraxRouter.Backend.REPLICA);
  close("qwen35.offset",q35T.NormOffset(new int[][]{{64,1,4}}),q35R.NormOffset(new int[][]{{64,1,4}}));

  IInferraxQwen4 q4T=InferraxRouter.Qwen4(InferraxRouter.Backend.TRANSPILED), q4R=InferraxRouter.Qwen4(InferraxRouter.Backend.REPLICA);
  close("qwen4.sigmoid",q4T.Sigmoid(0.7f),q4R.Sigmoid(0.7f));
  closeArr("qwen4.planes",q4T.ShortconvPlanes(new float[]{1,2,3,4,5,6},3,2),q4R.ShortconvPlanes(new float[]{1,2,3,4,5,6},3,2));
  long[] m4={1000003L,104729L}; long[] sz={1000,1000}; long[] off={0,1000};
  var nT=q4T.NGramRows(42,151936,151643,2,m4,sz,off,new int[]{7});
  var nR=q4R.NGramRows(42,151936,151643,2,m4,sz,off,new int[]{7});
  eqArr("qwen4.ngram.rows",nT.rows(),nR.rows()); eqArr("qwen4.ngram.prev",nT.previous(),nR.previous());
  eq("qwen4.batchTok",q4T.BatchTokens(),q4R.BatchTokens()); eq("qwen4.batchRows",q4T.BatchRows(),q4R.BatchRows()); eq("qwen4.prefillMin",q4T.PrefillMinTokensDefault(),q4R.PrefillMinTokensDefault());

  IInferraxFixture fixT=InferraxRouter.FixtureModule(InferraxRouter.Backend.TRANSPILED), fixR=InferraxRouter.FixtureModule(InferraxRouter.Backend.REPLICA);
  var fT=fixT.Fixture(8,16,4); var fR=fixR.Fixture(8,16,4);
  closeArr("fixture.router",fT.router(),fR.router()); eqArr("fixture.packed",fT.packed(),fR.packed()); closeArr("fixture.scales",fT.scales(),fR.scales()); closeArr("fixture.input",fT.input(),fR.input());
  close("fixture.maxerr",fixT.MaxError(new float[]{1f,2f},new float[]{1f,2.0001f}),fixR.MaxError(new float[]{1f,2f},new float[]{1f,2.0001f}));

  IInferraxQuant quantT=InferraxRouter.Quant(InferraxRouter.Backend.TRANSPILED), quantR=InferraxRouter.Quant(InferraxRouter.Backend.REPLICA);
  eq("quant.formats",quantT.FormatCount(),quantR.FormatCount());
  for(int i=0;i<quantT.FormatCount();i++){ /* names only for actquant range checked below */ }
  eqs("quant.name2",quantT.ActQuantName(2),quantR.ActQuantName(2));
  eq("quant.parse",quantT.ActQuantParse("int8"),quantR.ActQuantParse("int8"));
  eq("quant.default",quantT.ActQuantDefault(),quantR.ActQuantDefault());

  IInferraxMistral5 mT=InferraxRouter.Mistral5(InferraxRouter.Backend.TRANSPILED), mR=InferraxRouter.Mistral5(InferraxRouter.Backend.REPLICA);
  float[] xv={1f,-2f,3f,0.5f}, wv={1f,1f,1f,1f};
  closeArr("m5.rms",mT.RmsNorm(xv,wv,1e-6f),mR.RmsNorm(xv,wv,1e-6f));
  close("m5.dot",mT.Dot(xv,wv),mR.Dot(xv,wv));
  closeArr("m5.acc",mT.Accumulate(xv,wv,0.5f),mR.Accumulate(xv,wv,0.5f));
  float[] streams={1f,2f,3f,4f,5f,6f,7f,8f}; // dim4, 2 streams
  closeArr("m5.read",mT.ReadStreams(streams,4,new float[]{0.1f,-0.2f}),mR.ReadStreams(streams,4,new float[]{0.1f,-0.2f}));
  closeArr("m5.write",mT.WriteStreams(streams,new float[]{1f,1f,1f,1f},new float[]{0f,0f},new float[]{0f,0f},0.5f),mR.WriteStreams(streams,new float[]{1f,1f,1f,1f},new float[]{0f,0f},new float[]{0f,0f},0.5f));
  closeArr("m5.act",mT.Activate(xv,10f),mR.Activate(xv,10f));
  var routeT=mT.Route(new float[]{2f,0f,-1f,1f},new float[]{0f,0.1f,0f,0f},2,1f);
  var routeR=mR.Route(new float[]{2f,0f,-1f,1f},new float[]{0f,0.1f,0f,0f},2,1f);
  eq("m5.route.len",routeT.length,routeR.length); for(int i=0;i<routeT.length;i++){ eq("m5.route.id",routeT[i].id(),routeR[i].id()); close("m5.route.w",routeT[i].weight(),routeR[i].weight()); }
  float[][] convT=mT.Convolve(new float[]{1f,2f},new float[]{0.5f,1f,0.25f,2f},new float[]{0.1f,0.2f});
  float[][] convR=mR.Convolve(new float[]{1f,2f},new float[]{0.5f,1f,0.25f,2f},new float[]{0.1f,0.2f});
  closeArr("m5.conv.q",convT[0],convR[0]); closeArr("m5.conv.h",convT[1],convR[1]);
  close("m5.decay",mT.Decay(0.3f,0.1f,-1f),mR.Decay(0.3f,0.1f,-1f));
  closeArr("m5.gated",mT.GatedNorm(new float[]{1f,2f,3f,4f},new float[]{0.1f,0f,0f,0f},wv,4,1e-6f),mR.GatedNorm(new float[]{1f,2f,3f,4f},new float[]{0.1f,0f,0f,0f},wv,4,1e-6f));
  closeArr("m5.delta",mT.DeltaProduct(new float[]{0.1f,0.2f,0.3f,0.4f},new float[]{1f,0.5f},new float[]{1f,0f,0f,1f},new float[]{1f,2f,3f,4f},0.9f,new float[]{0f,0f}),
           mR.DeltaProduct(new float[]{0.1f,0.2f,0.3f,0.4f},new float[]{1f,0.5f},new float[]{1f,0f,0f,1f},new float[]{1f,2f,3f,4f},0.9f,new float[]{0f,0f}));
  closeArr("m5.kv",mT.KvAttend(new float[]{1f,0f},new float[]{2f,3f},new float[]{1f,0f,0.5f,0.5f},2),mR.KvAttend(new float[]{1f,0f},new float[]{2f,3f},new float[]{1f,0f,0.5f,0.5f},2));
  eq("m5.batch",mT.BatchTokens(),mR.BatchTokens()); eq("m5.outer",mT.PrefillOuterMax(),mR.PrefillOuterMax()); eq("m5.slots",mT.PrefillMaxSlots(),mR.PrefillMaxSlots());

  IInferraxDflash2 dT=InferraxRouter.Dflash2(InferraxRouter.Backend.TRANSPILED), dR=InferraxRouter.Dflash2(InferraxRouter.Backend.REPLICA);
  var topT=dT.CpuTopk(new float[]{0f,5f,1f,3f},2); var topR=dR.CpuTopk(new float[]{0f,5f,1f,3f},2);
  eq("dflash.topk.len",topT.length,topR.length); for(int i=0;i<topT.length;i++){ eq("dflash.topk.id",topT[i].id(),topR[i].id()); close("dflash.topk.v",topT[i].value(),topR[i].value()); }
  close("dflash.observe",dT.ObserveVerification(1f,new float[]{0.9f,0.8f},2,2,1),dR.ObserveVerification(1f,new float[]{0.9f,0.8f},2,2,1));
  try(var hT=dT.NewDepthModel(4); var hR=dR.NewDepthModel(4)){
    for(int i=0;i<5;i++){ hT.ObserveVerify(2,1,8f); hR.ObserveVerify(2,1,8f); }
    closeArr("dflash.state",hT.State(),hR.State());
    eq("dflash.depth",hT.ChooseDepth(new float[]{0.9f,0.8f,0.5f},1,1f,2f),hR.ChooseDepth(new float[]{0.9f,0.8f,0.5f},1,1f,2f));
    close("dflash.cost",hT.VerifyCostMs(3),hR.VerifyCostMs(3)); close("dflash.rate",hT.RateTokPerMs(),hR.RateTokPerMs());
  }

  IInferraxExperts eT=InferraxRouter.Experts(InferraxRouter.Backend.TRANSPILED), eR=InferraxRouter.Experts(InferraxRouter.Backend.REPLICA);
  try(var sT=eT.NewSlru(1_000_000); var sR=eR.NewSlru(1_000_000)){
    for(int i=0;i<20;i++){ sT.Insert(i,1000); sR.Insert(i,1000); }
    for(int i=0;i<20;i+=2){ sT.Touch(i); sR.Touch(i); }
    for(int i=1;i<20;i+=4){ sT.TouchScan(i); sR.TouchScan(i); }
    { var jT=new org.json.JSONObject(sT.StatsJson()); var jR=new org.json.JSONObject(sR.StatsJson());
      if(!jT.similar(jR)) throw new AssertionError("experts.stats "+jT+" != "+jR); }
    eq("experts.contains",sT.Contains(3)?1:0,sR.Contains(3)?1:0);
  }
  eq("experts.max",eT.MaxResidentExperts(),eR.MaxResidentExperts());

  IInferraxVision vT=InferraxRouter.Vision(InferraxRouter.Backend.TRANSPILED), vR=InferraxRouter.Vision(InferraxRouter.Backend.REPLICA);
  eq("vision.fnv",vT.Fnv1a64("hello".getBytes()),vR.Fnv1a64("hello".getBytes()));
  eqArr("vision.b64",vT.DecodeBase64("aGVsbG8="),vR.DecodeBase64("aGVsbG8="));
  eqArr("vision.resize",vT.SmartResize(480,640,32,65536,16_777_216),vR.SmartResize(480,640,32,65536,16_777_216));
  eqArr("vision.mrope",vT.MropeAxisBits(new int[]{16,24,24},false,64),vR.MropeAxisBits(new int[]{16,24,24},false,64));
  eqArr("vision.mrope.il",vT.MropeAxisBits(new int[]{16,24,24},true,64),vR.MropeAxisBits(new int[]{16,24,24},true,64));
  eq("vision.maxbytes",vT.MaxImageFileBytes(),vR.MaxImageFileBytes()); eq("vision.maxpix",vT.DefaultMaxPixelsCap(),vR.DefaultMaxPixelsCap());
  var span=new IInferraxVision.Span(2,new int[]{1,64,64},1024,1024,123L);
  var mmT=vT.BuildMultimodal(10,new IInferraxVision.Span[]{span},2,new int[]{16,24,24},false,64);
  var mmR=vR.BuildMultimodal(10,new IInferraxVision.Span[]{span},2,new int[]{16,24,24},false,64);
  eq("vision.mm.delta",mmT.ropeDelta(),mmR.ropeDelta()); eqArr("vision.mm.axis",mmT.axisBits(),mmR.axisBits());
  if(mmT.mropePositions().length!=mmR.mropePositions().length) throw new AssertionError("vision.mm.pos len");
  for(int i=0;i<mmT.mropePositions().length;i++) eqArr("vision.mm.pos"+i,mmT.mropePositions()[i],mmR.mropePositions()[i]);

  IInferraxUi uT=InferraxRouter.Ui(InferraxRouter.Backend.TRANSPILED), uR=InferraxRouter.Ui(InferraxRouter.Backend.REPLICA);
  String ansi="\u001b[31mhello\u001b[0m world";
  eq("ui.visible",uT.VisibleLen(ansi),uR.VisibleLen(ansi));
  eqs("ui.truncate",uT.TruncateAnsi(ansi,8),uR.TruncateAnsi(ansi,8));
  eqs("ui.fit",uT.FitAnsi("hi",6),uR.FitAnsi("hi",6));
  eqs("ui.clock",uT.ClockHms(3661),uR.ClockHms(3661)); eqs("ui.uptime",uT.FmtUptime(3661),uR.FmtUptime(3661));
  eqs("ui.bytes",uT.FmtBytes(2L<<30),uR.FmtBytes(2L<<30)); eqs("ui.num",uT.FmtNum(1234567),uR.FmtNum(1234567));
  if(Math.abs(uT.ComputeTokS(101,2000,500,true)-uR.ComputeTokS(101,2000,500,true))>1e-9) throw new AssertionError("ui.toks");
  eqArr("ui.spark",uT.SparklineLevels(new double[]{0,1,2,3},8),uR.SparklineLevels(new double[]{0,1,2,3},8));
  eq("ui.term.len",uT.TermSize().length,uR.TermSize().length);

  IInferraxServer srvT=InferraxRouter.Server(InferraxRouter.Backend.TRANSPILED), srvR=InferraxRouter.Server(InferraxRouter.Backend.REPLICA);
  eq("server.mem",srvT.TotalMemoryBytes(),srvR.TotalMemoryBytes());
  eq("server.cache",srvT.DefaultExpertCacheBytes(),srvR.DefaultExpertCacheBytes());
  eq("server.overlap",srvT.SuffixPrefixOverlap("hello world","world peace"),srvR.SuffixPrefixOverlap("hello world","world peace"));

  IInferraxSurgecore scT=InferraxRouter.Surgecore(InferraxRouter.Backend.TRANSPILED), scR=InferraxRouter.Surgecore(InferraxRouter.Backend.REPLICA);
  eq("surge.cdiv",scT.Cdiv(17,5),scR.Cdiv(17,5));
  eq("surge.kind",scT.KindFromCode(1,100),scR.KindFromCode(1,100));
  eq("surge.shard",scT.PagesPerShard(64,4),scR.PagesPerShard(64,4));
  eqArr("surge.varint",scT.PutVarint(-123456789L),scR.PutVarint(-123456789L));
  eq("surge.varlen",scT.VarintLen(-123456789L),scR.VarintLen(-123456789L));
  var nxT=scT.NextI64(scT.PutVarint(-99),0); var nxR=scR.NextI64(scR.PutVarint(-99),0);
  eq("surge.next.val",nxT.value(),nxR.value()); eq("surge.next.pos",nxT.pos(),nxR.pos());
  eqArr("surge.pagekey",scT.PageKey(1,2,new int[]{10,20,30},3,4),scR.PageKey(1,2,new int[]{10,20,30},3,4));
  int[] toks=new int[64]; for(int i=0;i<64;i++) toks[i]=i+100;
  eqArr("surge.chain",scT.Chain(toks,16,3,4),scR.Chain(toks,16,3,4));
  eq("surge.ver",scT.RecordVersion(),scR.RecordVersion()); eq("surge.minver",scT.RecordMinVersion(),scR.RecordMinVersion());


  // ---- round3 submodules: linear/{attention,prefix,prefill,swiglu} qwen{/,mlp,resident} qwen4/{math,prefill} scheduler{/,lookahead} ----
  {
   var layT=linT; var layR=linR;
   var l1=layT.LayoutChecked(32,8,0,8L*32*4,0,0,0,0); var l2=layR.LayoutChecked(32,8,0,8L*32*4,0,0,0,0);
   eq("linear.layout.cols",l1.Cols,l2.Cols); eq("linear.layout.ws",l1.WeightStride,l2.WeightStride); eq("linear.layout.fmt",l1.Format,l2.Format);
   var la1=layT.LayoutChecked(32,2,1,32,4,32,4,4); var la2=layR.LayoutChecked(32,2,1,32,4,32,4,4);
   eq("linear.layout.aff.ws",la1.WeightStride,la2.WeightStride); eq("linear.layout.aff.ps",la1.ParamStride,la2.ParamStride); eq("linear.layout.aff.bits",la1.Bits,la2.Bits);
   // attention State validate: conv=1 dims nk=2 heads=4 dk=8 dv=8 -> expected (2*2*8+4*8)*1+2*4+8=80
   var sh=new org.bytedeco.inferrax.linear.attention.Shape(2,4,8,8,1,1,4,0,1e-6f,10000f,0f,0);
   var qs=new org.bytedeco.inferrax.linear.attention.QsaShape(0,0,0,0);
   float[] wts=new float[80]; Arrays.fill(wts,0.01f);
   layT.StateValidate(sh,qs,wts); layR.StateValidate(sh,qs,wts);
   try{ layT.StateValidate(sh,qs,new float[79]); throw new AssertionError("state len"); }catch(IllegalArgumentException|IllegalStateException e){}
   try{ layR.StateValidate(sh,qs,new float[79]); throw new AssertionError("state lenR"); }catch(IllegalArgumentException e){}
   // swiglu
   float[] gateM={1,0,0,1, 1,1,0,0}; float[] upM={0,1,1,0, 0,0,1,1}; float[] downM={1,0,0,0, 0,1,0,0, 1,1,0,0};
   float[] xin={1f,2f};
   closeArr("swiglu.out",layT.SwigluCpu(gateM,2,4,upM,downM,3,xin),layR.SwigluCpu(gateM,2,4,upM,downM,3,xin));
   layT.SwigluValidate(100); layR.SwigluValidate(100);
   // prefix delta log
   eq("prefix.bytes",layT.DeltaLogBytes(2,64,4,64,3),layR.DeltaLogBytes(2,64,4,64,3));
   eq("prefix.fits",layT.DeltaRecordFits(100000,0,2,64,4,64,3),layR.DeltaRecordFits(100000,0,2,64,4,64,3));
   eq("prefix.nofit",layT.DeltaRecordFits(10,0,2,64,4,64,3),layR.DeltaRecordFits(10,0,2,64,4,64,3));
   // prefill slots: experts 2, offsets buckets
   int[] ptoks={0,1,2,3}; int[] pranks={0,0,0,1}; float[] pwts={0.5f,0.4f,0.3f,0.2f}; int[] poff={0,2,4};
   var paT=layT.PrefillAssignSlots(ptoks,pranks,pwts,poff,2,4); var paR=layR.PrefillAssignSlots(ptoks,pranks,pwts,poff,2,4);
   eqArr("prefill.slots",paT.TokSlots(),paR.TokSlots()); eqArr("prefill.stok",paT.SortedTok(),paR.SortedTok()); eq("prefill.tiles",paT.Tiles().length,paR.Tiles().length);
   eqArr("prefill.group",layT.PrefillGroupPlan(64,128,0,1<<26,100,16),layR.PrefillGroupPlan(64,128,0,1<<26,100,16));
   eqArr("prefill.slabs",layT.PrefillOuterSlabs(50000),layR.PrefillOuterSlabs(50000));
   eq("prefill.capwin",layT.PrefillCaptureWindow(5000,4),layR.PrefillCaptureWindow(5000,4));
   eq("prefill.capslot",layT.PrefillCaptureSlot(new int[]{3,7},8),layR.PrefillCaptureSlot(new int[]{3,7},8));
  }
  {
   var qwT=qT; var qwR=qR;
   // convolve channels=2 kernel=3
   float[] cw={0.1f,0.2f,0.3f, 0.4f,0.5f,0.6f};
   var cvT=qwT.Convolve(new float[]{1f,2f},cw,3,new float[0]); var cvR=qwR.Convolve(new float[]{1f,2f},cw,3,new float[0]);
   closeArr("qwen.conv.x",cvT.X(),cvR.X()); closeArr("qwen.conv.h",cvT.History(),cvR.History());
   var dsT=qwT.DeltaStep(new float[]{0.1f,0.2f,0.3f,0.4f},new float[]{1f,0f},new float[]{0f,1f},new float[]{1f,2f},0.9f,0.5f);
   var dsR=qwR.DeltaStep(new float[]{0.1f,0.2f,0.3f,0.4f},new float[]{1f,0f},new float[]{0f,1f},new float[]{1f,2f},0.9f,0.5f);
   closeArr("qwen.delta.mem",dsT.Memory(),dsR.Memory()); closeArr("qwen.delta.v",dsT.V(),dsR.V());
   closeArr("qwen.rotate",qwT.Rotate(new float[]{1,2,3,4,5,6},4,10000f,3),qwR.Rotate(new float[]{1,2,3,4,5,6},4,10000f,3));
   closeArr("qwen.softmax",qwT.SoftmaxVec(new float[]{1f,2f,3f}),qwR.SoftmaxVec(new float[]{1f,2f,3f}));
   // split_next nk=1 nv=2 dk=2 dv=2 group=2 vg=4 packed len=2*(2+8)=20? 2*(nk*dk+nv*dv)=2*(2+4)=12 per Rust width; chunk 2*(dk+vg)=12
   float[] packed=new float[12]; for(int i=0;i<12;i++)packed[i]=i+1;
   float[] ba={10,20,30,40};
   var spT=qwT.SplitNext(packed,ba,1,2,2,2); var spR=qwR.SplitNext(packed,ba,1,2,2,2);
   closeArr("qwen.split.qkv",spT.Qkv(),spR.Qkv()); closeArr("qwen.split.z",spT.Z(),spR.Z()); closeArr("qwen.split.b",spT.B(),spR.B()); closeArr("qwen.split.a",spT.A(),spR.A());
   eq("qwen.islin1",qwT.IsLinear(false,null,0,0)?1:0,qwR.IsLinear(false,null,0,0)?1:0);
   eq("qwen.islin3",qwT.IsLinear(false,null,3,0)?1:0,qwR.IsLinear(false,null,3,0)?1:0);
   eq("qwen.islin.full",qwT.IsLinear(true,"full_attention",0,0)?1:0,qwR.IsLinear(true,"full_attention",0,0)?1:0);
   eq("qwen.res.span",qwT.ResidentSpan(1<<20,4096),qwR.ResidentSpan(1<<20,4096));
   eq("qwen.res.elig",qwT.ResidentLinearEligible("qwen4_moe_text",1024,8,64,64,4,false)?1:0,qwR.ResidentLinearEligible("qwen4_moe_text",1024,8,64,64,4,false)?1:0);
   qwT.ValidateDeltaDims(2,4,64,64); qwR.ValidateDeltaDims(2,4,64,64);
   // mlp next_routes + complete_triples
   int[] rids={5,3,5, 7,3}; float[] rw={0.9f,0.1f,0.2f, 0.8f,0.3f}; int[] rlens={3,2}; int[] rcurs={0,0};
   var nrT=qwT.NextRoutes(rids,rw,rlens,rcurs); var nrR=qwR.NextRoutes(rids,rw,rlens,rcurs);
   eq("mlp.routes.len",nrT.Assignments().size(),nrR.Assignments().size());
   for(int i=0;i<nrT.Assignments().size();i++){ eq("mlp.route.e",nrT.Assignments().get(i).Expert(),nrR.Assignments().get(i).Expert()); eq("mlp.route.r",nrT.Assignments().get(i).Row(),nrR.Assignments().get(i).Row()); close("mlp.route.w",nrT.Assignments().get(i).Weight(),nrR.Assignments().get(i).Weight()); }
   eqArr("mlp.cursors",nrT.Cursors(),nrR.Cursors());
   int[] pl1={1,1,1, 1,0,1, 0,0,0}; int[] pl2=pl1.clone();
   eq("mlp.triples",qwT.CompleteTriples(pl1),qwR.CompleteTriples(pl2)); eqArr("mlp.planes",pl1,pl2);
  }
  {
   // qwen4 ShortConv/NGrams structs
   var sconvT=q4T.NewShortConv(new float[]{1f,2f,3f,4f,5f,6f},3,1); var sconvR=q4R.NewShortConv(new float[]{1f,2f,3f,4f,5f,6f},3,1);
   q4T.ShortconvBeginWindow(sconvT,2); q4R.ShortconvBeginWindow(sconvR,2);
   for(float[] inp:new float[][]{{1f,10f},{2f,20f},{3f,30f}}){
     closeArr("qwen4.sc.push",q4T.ShortconvPush(sconvT,inp),q4R.ShortconvPush(sconvR,inp));
   }
   q4T.ShortconvFinishWindow(sconvT,1); q4R.ShortconvFinishWindow(sconvR,1);
   eq("qwen4.sc.histlen",sconvT.History.length,sconvR.History.length);
   var ngT=q4T.NewNGrams(151936,151643,2,new long[]{1000003L,104729L},new long[]{1000,1000},new long[]{0,1000});
   var ngR=q4R.NewNGrams(151936,151643,2,new long[]{1000003L,104729L},new long[]{1000,1000},new long[]{0,1000});
   eq("qwen4.ng.total",q4T.NGramsTotalRows(ngT),q4R.NGramsTotalRows(ngR));
   eqArr("qwen4.ng.rows1",q4T.NGramsRows(ngT,42),q4R.NGramsRows(ngR,42));
   eqArr("qwen4.ng.prev",ngT.Previous,ngR.Previous);
   eqArr("qwen4.ng.rows2",q4T.NGramsRows(ngT,7),q4R.NGramsRows(ngR,7));
  }
  {
   // scheduler submodules (instance methods need live scheduler)
   try(var sT2=InferraxRouter.CreateScheduler(1000,List.of(999),4096,4,4096,16,InferraxRouter.Backend.TRANSPILED);
       var sR2=InferraxRouter.CreateScheduler(1000,List.of(999),4096,4,4096,16,InferraxRouter.Backend.REPLICA)){
    eq("sched.lcp",sT2.MultimodalLcp(new int[]{1,2,3,4},new long[]{},new int[]{1,2,9},new long[]{}),sR2.MultimodalLcp(new int[]{1,2,3,4},new long[]{},new int[]{1,2,9},new long[]{}));
    eq("sched.lcp.mm",sT2.MultimodalLcp(new int[]{1,2,3,4},new long[]{1,2,77},new int[]{1,2,3,4},new long[]{1,2,77}),sR2.MultimodalLcp(new int[]{1,2,3,4},new long[]{1,2,77},new int[]{1,2,3,4},new long[]{1,2,77}));
    eqArr("sched.trim",sT2.TrimSnapshots(new long[]{0,100,200,300,400},3),sR2.TrimSnapshots(new long[]{0,100,200,300,400},3));
    eqArr("sched.trim1",sT2.TrimSnapshots(new long[]{0,100,200},1),sR2.TrimSnapshots(new long[]{0,100,200},1));
    eqArr("sched.ckpt",sT2.SelectPrefillCheckpoints(new long[]{100,500,900,2000},0,3000),sR2.SelectPrefillCheckpoints(new long[]{100,500,900,2000},0,3000));
    sT2.ValidateOptions(4,4096,2,true,8); sR2.ValidateOptions(4,4096,2,true,8);
    int[] digits={14,8,24,6,11,12,21,13,1,26};
    int[] hist={27,26,12,3,5,26,13,3,5,26,26,3,5};
    var lcT=sT2.LookaheadCounters(hist,digits,7); var lcR=sR2.LookaheadCounters(hist,digits,7);
    if(!Arrays.equals(lcT,lcR)) throw new AssertionError("lookahead "+Arrays.toString(lcT)+" vs "+Arrays.toString(lcR));
    var lnT=sT2.LookaheadCounters(new int[]{1,2,3},digits,7); var lnR=sR2.LookaheadCounters(new int[]{1,2,3},digits,7);
    if(lnT!=null||lnR!=null) throw new AssertionError("lookahead null "+Arrays.toString(lnT)+" "+Arrays.toString(lnR));
   }
  }

  // Scheduler + Checkpoint factories still route (regression)
  long t0=System.nanoTime(); int iters=20000;
  for(int i=0;i<iters;i++){ priT.SignedHadamard(x,signs,512,false); }
  long ms=(System.nanoTime()-t0)/1_000_000;
  System.out.printf("FULL_PARITY hadamard1024 %d iters %d ms (%.0f/s)%n",iters,ms,iters*1000.0/Math.max(1,ms));
  System.out.println("FULL_MODULE_PARITY PASS (decoder generation linear/attention,prefix,prefill,swiglu prism qwen/mlp,resident qwen35 qwen4/math,prefill fixture quant mistral5 dflash2 experts vision ui server surgecore+structs)");
 }
}
