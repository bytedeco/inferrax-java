package org.bytedeco.inferrax.qwen4.math;
import org.bytedeco.inferrax.lib.Weights;
/** Transpiled from Rust `src/qwen4/math.rs` struct ShortConv (full field-for-field transpilation). */
public final class ShortConv {
 /** Rust field type: `std::rc::Rc<[f32]>`. */ public float[] Weights;
 /** Rust field type: `usize`. */ public long Kernel;
 /** Rust field type: `usize`. */ public long Dilation;
 /** Rust field type: `VecDeque<Vec<f32>>`. */ public float[][] History;
 /** Rust field type: `usize`. */ public long Speculative;
 public ShortConv(){}
 public ShortConv(float[] p0, long p1, long p2, float[][] p3, long p4){
  this.Weights=p0;
  this.Kernel=p1;
  this.Dilation=p2;
  this.History=p3;
  this.Speculative=p4;
 }
 public float[] GetWeights(){return Weights;} public void SetWeights(float[] v){this.Weights=v;}
 public long GetKernel(){return Kernel;} public void SetKernel(long v){this.Kernel=v;}
 public long GetDilation(){return Dilation;} public void SetDilation(long v){this.Dilation=v;}
 public float[][] GetHistory(){return History;} public void SetHistory(float[][] v){this.History=v;}
 public long GetSpeculative(){return Speculative;} public void SetSpeculative(long v){this.Speculative=v;}
}
