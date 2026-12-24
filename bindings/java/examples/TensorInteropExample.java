import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.inferrax.InferraxRouter;
import org.bytedeco.inferrax.QuantFormat;
import org.bytedeco.pytorch.*;
import org.bytedeco.pytorch.global.torch;
import java.util.*;

/** inferrax float[]/byte[] <-> org.bytedeco.pytorch.Tensor interoperability (upstream 0.1.0 has no standalone Tensor type). */
public class TensorInteropExample {
  public static void main(String[] a) throws Exception {
    System.out.println("upstream inferrax version=" + InferraxVersion.UpstreamVersion + " artifact=" + InferraxVersion.ArtifactVersion);
    float[] w = Common.mat(4*64, 0.3f);
    // Java array -> pytorch.Tensor -> inferrax quant matrix (both backends)
    Tensor wt = InferraxTensor.FromFloatArray(w, 4, 64);
    try {
      float[] back = InferraxTensor.ToFloatArray(wt);
      if (!Arrays.equals(w, back)) throw new AssertionError("float roundtrip");
      long[] shape = InferraxTensor.ShapeOf(wt);
      if (!Arrays.equals(shape, new long[]{4,64})) throw new AssertionError("shape " + Arrays.toString(shape));
      System.out.println("TENSOR float[] <-> Tensor roundtrip shape=" + Arrays.toString(shape));
      for (InferraxRouter.Backend be : InferraxRouter.Backend.values()) {
        try (var m = InferraxRouter.QuantFromF32(QuantFormat.INT8_AFFINE, 4, 64, InferraxTensor.ToFloatArray(wt), be)) {
          Tensor x = InferraxTensor.FromFloatArray(Common.mat(64, 0.2f), 64);
          try {
            float[] y = m.Matmul(InferraxTensor.ToFloatArray(x));
            Tensor yt = InferraxTensor.FromFloatArray(y, 4);
            try { System.out.println("TENSOR backend=" + be + " matmul[0]=" + InferraxTensor.ToFloatArray(yt)[0]); }
            finally { yt.close(); }
          } finally { x.close(); }
          // quantized bytes -> pytorch.Tensor (uint8) and back
          Tensor bt = InferraxTensor.FromBytes(m.Bytes(), m.BytesLen());
          try {
            byte[] bb = InferraxTensor.ToByteArray(bt);
            if (!Arrays.equals(bb, m.Bytes())) throw new AssertionError("bytes roundtrip " + be);
            System.out.println("TENSOR backend=" + be + " byte[] <-> Tensor roundtrip len=" + bb.length);
          } finally { bt.close(); }
        }
      }
    } finally { wt.close(); }
    // device transfer (CPU->CUDA when available, else CPU->CPU copy)
    Device cpu = new Device(torch.kCPU());
    Tensor t = InferraxTensor.FromFloatArray(new float[]{1,2,3,4}, 2, 2);
    try {
      Tensor c = InferraxTensor.Copy(t, cpu, torch.ScalarType.Float);
      try { if (!InferraxTensor.EqualFloat(t, c)) throw new AssertionError("copy"); System.out.println("TENSOR Copy/EqualFloat OK"); }
      finally { c.close(); }
    } finally { t.close(); }
    System.out.println("TENSOR_INTEROP PASS");
  }
}
