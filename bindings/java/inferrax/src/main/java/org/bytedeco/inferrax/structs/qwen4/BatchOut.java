package org.bytedeco.inferrax.structs.qwen4;
/** Transpiled from Rust `src/qwen4.rs` struct BatchOut (full field-for-field transpilation). */
public final class BatchOut {
 /** Rust field type: `Vec<Vec<f32>>`. */ public float[][] Hidden;
 /** Rust field type: `Vec<Vec<f32>>`. */ public float[][] Captured;
 /** Rust field type: `Option<Vec<u32>>`. */ public int[] Greedy;
 public BatchOut(){}
 public BatchOut(float[][] p0, float[][] p1, int[] p2){
  this.Hidden=p0;
  this.Captured=p1;
  this.Greedy=p2;
 }
 public float[][] GetHidden(){return Hidden;} public void SetHidden(float[][] v){this.Hidden=v;}
 public float[][] GetCaptured(){return Captured;} public void SetCaptured(float[][] v){this.Captured=v;}
 public int[] GetGreedy(){return Greedy;} public void SetGreedy(int[] v){this.Greedy=v;}
}
