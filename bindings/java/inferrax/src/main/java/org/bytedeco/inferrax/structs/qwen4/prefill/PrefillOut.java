package org.bytedeco.inferrax.structs.qwen4.prefill;
/** Transpiled from Rust `src/qwen4/prefill.rs` struct PrefillOut (full field-for-field transpilation). */
public final class PrefillOut {
 /** Rust field type: `Vec<f32>`. */ public float[] Hidden;
 /** Rust field type: `Vec<Vec<f32>>`. */ public float[][] Captured;
 public PrefillOut(){}
 public PrefillOut(float[] p0, float[][] p1){
  this.Hidden=p0;
  this.Captured=p1;
 }
 public float[] GetHidden(){return Hidden;} public void SetHidden(float[] v){this.Hidden=v;}
 public float[][] GetCaptured(){return Captured;} public void SetCaptured(float[][] v){this.Captured=v;}
}
