
import org.bytedeco.inferrax.transpiled.*;
import org.bytedeco.inferrax.replica.*;
import org.bytedeco.inferrax.router.InferraxRouter;
import java.nio.file.*;
import java.util.*;
public class Ex2MoeSlruCheckpoint {
 public static void main(String[] a)throws Exception{
  // MoE reference parity on synthetic fixture
  int width=64, hidden=64, experts=8, topK=2;
  float[] router=Common.mat(experts*width,0.5f);
  byte[] packed=new byte[experts*3*width*hidden/2];
  float[] scales=new float[experts*3*(width*hidden/32)];
  float[] input=Common.mat(width,0.4f);
  Common.R.nextBytes(packed);
  for(int i=0;i<scales.length;i++) scales[i]=0.01f+Math.abs(Common.gauss())*0.05f;
  float[] tOut=TranspiledCodecs.MoeReference(width,hidden,experts,topK,router,packed,scales,input);
  float[] rOut=ReplicaCodecs.MoeReference(width,hidden,experts,topK,router,packed,scales,input);
  float md=Common.maxAbsDiff(tOut,rOut);
  System.out.printf("EX2 moe maxdiff=%.3g y0=%.6f%n", md, tOut[0]);
  if(md>1e-4f) throw new AssertionError("moe diff "+md);
  if(!Arrays.equals(tOut,rOut)) System.out.println("  note: not bit-identical (exp implementation diff), within tol");
  // Checkpoint (dense BF16 Qwen) parity via router both backends
  Path dir=Path.of(a.length>0?a[0]:"/home/muller/models/Qwen3-0.6B");
  if(Files.exists(dir.resolve("config.json"))){
    for(InferraxRouterBackend be: new InferraxRouterBackend[]{InferraxRouterBackend.TRANSPILED, InferraxRouterBackend.REPLICA}){
      try(var ck=InferraxRouter.OpenCheckpoint(dir,be==InferraxRouterBackend.TRANSPILED?InferraxRouter.Backend.TRANSPILED:InferraxRouter.Backend.REPLICA)){
        System.out.println("EX2 ckpt["+be+"] "+ck.Summary());
        System.out.println("EX2 eos "+ck.EosJson());
        long[] dims=ck.MatrixDims("model.embed_tokens",-1);
        System.out.println("EX2 embed dims "+Arrays.toString(dims));
        ck.SetExpertCacheBytes(64*1024*1024);
        // SLRU exercise on a real projection (shared path): linear twice, stats stable
        float[] x=new float[(int)dims[1]]; Arrays.fill(x,0.01f);
        float[] y1=ck.Linear("model.layers.0.self_attn.q_proj", x);
        float[] y2=ck.Linear("model.layers.0.self_attn.q_proj", x);
        System.out.println("EX2 linear y0="+y1[0]+" repeatDiff="+Common.maxAbsDiff(y1,y2)+" sharedBytes="+ck.SharedCacheBytes()+" stats="+ck.ExpertStatsJson());
        if(Math.abs(y1[0]-y2[0])>1e-6) throw new AssertionError("linear not deterministic");
      }
    }
    // direct row parity
    try(TranspiledCheckpoint tc=TranspiledCheckpoint.Open(dir); ReplicaCheckpoint rc=ReplicaCheckpoint.Open(dir)){
      float[] tr=tc.Row("model.embed_tokens",0), rr=rc.Row("model.embed_tokens",0);
      float d=Common.maxAbsDiff(tr,rr); System.out.printf("EX2 embed row0 maxdiff=%.3g len=%d%n", d, tr.length);
      if(d>1e-5f) throw new AssertionError("embed row diff "+d);
      System.out.println("EX2 tc summary="+tc.Summary());
      System.out.println("EX2 rc summary="+rc.Summary());
    }
  } else System.out.println("EX2 skip checkpoint (no dir)");
  System.out.println("EX2 PASS");
 }
 enum InferraxRouterBackend{TRANSPILED,REPLICA}
}
