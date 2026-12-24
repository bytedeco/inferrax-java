
import org.bytedeco.inferrax.transpiled.*;
import org.bytedeco.inferrax.replica.*;
import java.util.*;
public class Ex1QuantOlympics {
 public static void main(String[] a){
  int rows=8, cols=128; float[] w=Common.mat(rows*cols,0.5f);
  float[] x=new float[cols]; for(int i=0;i<cols;i++) x[i]=Common.gauss()*0.3f;
  System.out.println("EX1 quant olympics "+rows+"x"+cols);
  for(QuantFormat f: QuantFormat.values()){
    if((cols%f.colsAlignment)!=0) continue;
    long[] lt=TranspiledCodecs.Layout(f,rows,cols);
    var lr=ReplicaQuantMatrix.LayoutOf(f,rows,cols);
    Common.assertEq(f+" layout data", lt[0], lr.dataBytes());
    Common.assertEq(f+" layout scalesOff", lt[1], lr.scalesOffset());
    Common.assertEq(f+" layout scalesBytes", lt[2], lr.scalesBytes());
    Common.assertEq(f+" layout biasesOff", lt[3], lr.biasesOffset());
    Common.assertEq(f+" layout biasesBytes", lt[4], lr.biasesBytes());
    Common.assertEq(f+" layout total", lt[5], lr.totalBytes());
    try(TranspiledQuantMatrix tm=TranspiledQuantMatrix.FromF32(f,rows,cols,w); ReplicaQuantMatrix rm=ReplicaQuantMatrix.FromF32(f,rows,cols,w)){
      byte[] tb=tm.Bytes(), rb=rm.Bytes();
      Common.assertEq(f+" bytesLen", tb.length, rb.length);
      if(!Arrays.equals(tb,rb)) throw new AssertionError(f+" bytes differ");
      float[] td=tm.Dequantize(), rd=rm.Dequantize();
      float d=Common.maxAbsDiff(td,rd); if(d!=0f) throw new AssertionError(f+" dequant diff "+d);
      float[] ty=tm.Matmul(x), ry=rm.Matmul(x);
      float md=Common.maxAbsDiff(ty,ry); if(md!=0f) throw new AssertionError(f+" matmul diff "+md+" "+Arrays.toString(ty)+" vs "+Arrays.toString(ry));
      double ts=tm.Sqnr(w), rs=rm.Sqnr(w);
      if(Math.abs(ts-rs)>1e-9) throw new AssertionError(f+" sqnr "+ts+" vs "+rs);
      System.out.printf("  %-10s sqnr=%8.3f dB  bytes=%d  y0=%.6f%n", f.wireName, ts, tb.length, ty[0]);
    }
  }
  // scalar goldens (hand-checkable)
  Common.assertBits("bf16 1.0", TranspiledCodecs.Bf16ToF32(0x3f80), 1.0f);
  Common.assertEq("f16 1.0", TranspiledCodecs.F32ToF16(1.0f), 0x3c00);
  Common.assertBits("f16->f32 1.0", TranspiledCodecs.F16ToF32(0x3c00), 1.0f);
  // roundtrip random scalars
  for(int i=0;i<10000;i++){ float v=(Common.R.nextFloat()*2-1)*8; 
    Common.assertEq("f16enc", TranspiledCodecs.F32ToF16(v), ReplicaCodecs.F32ToF16(v));
    Common.assertEq("bf16enc", TranspiledCodecs.F32ToBf16(v), ReplicaCodecs.F32ToBf16(v));
    Common.assertEq("fp8enc", TranspiledCodecs.F32ToFp8E4m3(v), ReplicaCodecs.F32ToFp8E4m3(v));
    Common.assertEq("fp4enc", TranspiledCodecs.F32ToFp4E2m1(v), ReplicaCodecs.F32ToFp4E2m1(v));
    Common.assertEq("ue8m0", TranspiledCodecs.F32ToUe8m0Ceil(Math.abs(v)+0.01f), ReplicaCodecs.F32ToUe8m0Ceil(Math.abs(v)+0.01f));
  }
  for(int c=0;c<256;c++){ Common.assertBits("fp8dec"+c, TranspiledCodecs.Fp8E4m3ToF32(c), ReplicaCodecs.Fp8E4m3ToF32(c)); }
  for(int c=0;c<16;c++) Common.assertBits("fp4dec"+c, TranspiledCodecs.Fp4E2m1ToF32(c), ReplicaCodecs.Fp4E2m1ToF32(c));
  // greedy tie-break lowest id
  float[] logits={1f,3f,3f,2f};
  int g1=TranspiledCodecs.GreedyToken(logits), g2=ReplicaCodecs.GreedyToken(logits);
  Common.assertEq("greedy", g1, g2); if(g1!=1) throw new AssertionError("greedy expected 1 got "+g1);
  System.out.println("EX1 PASS");
 }
}
