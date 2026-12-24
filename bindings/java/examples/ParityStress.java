
import org.bytedeco.inferrax.transpiled.*;
import org.bytedeco.inferrax.replica.*;
import org.bytedeco.inferrax.router.InferraxRouter;
import java.util.concurrent.*;
public class ParityStress {
 public static void main(String[] a)throws Exception{
  int iters=a.length>0?Integer.parseInt(a[0]):20000;
  long t0=System.nanoTime();
  // codec hammer x both backends
  for(int i=0;i<iters;i++){ float v=(i%997-498)*0.037f;
    if(TranspiledCodecs.F32ToF16(v)!=ReplicaCodecs.F32ToF16(v)) throw new AssertionError("f16 "+v);
    if(TranspiledCodecs.F32ToFp8E4m3(v)!=ReplicaCodecs.F32ToFp8E4m3(v)) throw new AssertionError("fp8 "+v);
    if(TranspiledCodecs.F32ToBf16(v)!=ReplicaCodecs.F32ToBf16(v)) throw new AssertionError("bf16 "+v);
  }
  long ms=(System.nanoTime()-t0)/1000000;
  System.out.printf("STRESS codecs %d iters %d ms (%.0f ops/s)%n", iters, ms, iters*1000.0/Math.max(1,ms));
  // quant matrix create/destroy hammer (native handle churn/leak check)
  float[] w=Common.mat(4*64,0.3f);
  t0=System.nanoTime();
  for(int i=0;i<2000;i++){ try(var m=TranspiledQuantMatrix.FromF32(QuantFormat.INT4_AFFINE,4,64,w)){ m.Matmul(new float[64]); } }
  ms=(System.nanoTime()-t0)/1000000; System.out.println("STRESS native quant churn 2000 in "+ms+" ms");
  // parallel greedy
  ExecutorService es=Executors.newFixedThreadPool(8);
  float[] logits=new float[151936]; for(int i=0;i<logits.length;i++) logits[i]=-i*0.001f; logits[12345]=10f;
  var futs=new java.util.ArrayList<Future<Integer>>();
  for(int i=0;i<64;i++) futs.add(es.submit(()->TranspiledCodecs.GreedyToken(logits)));
  for(var f:futs) if(f.get()!=12345) throw new AssertionError("parallel greedy");
  es.shutdown();
  System.out.println("STRESS parallel greedy 8 threads PASS");
  // NOTE: native handles are NOT thread-safe per instance; router docs must say one scheduler/matrix per thread.
  System.out.println("PARITY_STRESS PASS");
 }
}
