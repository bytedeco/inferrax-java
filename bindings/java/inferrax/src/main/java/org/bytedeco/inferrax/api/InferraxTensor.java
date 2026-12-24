package org.bytedeco.inferrax.api;
import org.bytedeco.pytorch.*;
import org.bytedeco.pytorch.global.torch;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import java.util.Arrays;

/**
 * Official inferrax 0.1.0 has no standalone Tensor type: portable cores use
 * plain slices ({@code &[f32]}, {@code &[u8]}) and safetensors {@code Dtype} /
 * {@code SafeTensors} views. This bridge makes the Java {@code float[]}/{@code byte[]}
 * data flow interoperable with {@code org.bytedeco.pytorch.Tensor} in both directions.
 * Tensor inputs are detached (CPU, contiguous, Float); ownership of returned
 * tensors transfers to the caller.
 */
public final class InferraxTensor {
  private InferraxTensor() {}
  public static final String UpstreamVersion() { return "0.1.0"; }
  public static final long[] ShapeOf(Tensor t) {
    long[] s = new long[(int) t.dim()];
    for (int i = 0; i < s.length; i++) s[i] = t.size(i);
    return s;
  }
  public static Tensor FromFloatArray(float[] data, long... shape) {
    long n = 1; for (long d : shape) n *= d;
    if (n != data.length) throw new IllegalArgumentException("shape numel " + n + " != data.length " + data.length);
    Tensor t = torch.tensor(data);
    return shape.length == 0 ? t : t.reshape(shape);
  }
  public static Tensor FromFloatArray(float[] data, torch.ScalarType dtype, Device device, long... shape) {
    Tensor t = FromFloatArray(data, shape);
    Tensor r = t.to(device, dtype);
    if (r.address() != t.address()) { try { t.close(); } catch (Throwable ignored) {} }
    return r;
  }
  public static Tensor FromFloatArrayCpu(float[] data, Device device, long... shape) {
    return FromFloatArray(data, torch.ScalarType.Float, device, shape);
  }
  public static Tensor FromBytes(byte[] data, long... shape) {
    Tensor t = torch.tensor(data);
    return shape.length == 0 ? t : t.reshape(shape);
  }
  public static float[] ToFloatArray(Tensor t) {
    Tensor f = t.detach().to(torch.ScalarType.Float).cpu().contiguous();
    try {
      long n = f.numel();
      float[] out = new float[(int) n];
      FloatPointer ptr = f.data_ptr_float();
      if (ptr != null) ptr.get(out);
      return out;
    } finally { try { f.close(); } catch (Throwable ignored) {} }
  }
  public static double[] ToDoubleArray(Tensor t) {
    Tensor f = t.detach().to(torch.ScalarType.Double).cpu().contiguous();
    try {
      long n = f.numel();
      double[] out = new double[(int) n];
      DoublePointer ptr = f.data_ptr_double();
      if (ptr != null) ptr.get(out);
      return out;
    } finally { try { f.close(); } catch (Throwable ignored) {} }
  }
  public static long[] ToLongArray(Tensor t) {
    Tensor f = t.detach().to(torch.ScalarType.Long).cpu().contiguous();
    try {
      long n = f.numel();
      long[] out = new long[(int) n];
      LongPointer ptr = f.data_ptr_long();
      if (ptr != null) ptr.get(out);
      return out;
    } finally { try { f.close(); } catch (Throwable ignored) {} }
  }
  public static int[] ToIntArray(Tensor t) {
    Tensor f = t.detach().to(torch.ScalarType.Int).cpu().contiguous();
    try {
      long n = f.numel();
      int[] out = new int[(int) n];
      IntPointer ptr = f.data_ptr_int();
      if (ptr != null) ptr.get(out);
      return out;
    } finally { try { f.close(); } catch (Throwable ignored) {} }
  }
  public static byte[] ToByteArray(Tensor t) {
    Tensor f = t.detach().to(torch.ScalarType.Byte).cpu().contiguous();
    try {
      long n = f.numel();
      byte[] out = new byte[(int) n];
      BytePointer ptr = f.data_ptr_byte();
      if (ptr != null) ptr.get(out);
      return out;
    } finally { try { f.close(); } catch (Throwable ignored) {} }
  }
  public static float[] Flatten(Tensor t) { return ToFloatArray(t); }
  public static Tensor Copy(Tensor t, Device device, torch.ScalarType dtype) {
    Tensor c = t.detach().clone();
    Tensor r = c.to(device, dtype);
    if (r.address() != c.address()) { try { c.close(); } catch (Throwable ignored) {} }
    return r;
  }
  public static boolean EqualFloat(Tensor a, Tensor b) {
    return Arrays.equals(ToFloatArray(a), ToFloatArray(b));
  }
}
