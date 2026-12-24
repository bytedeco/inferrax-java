package org.bytedeco.inferrax.structs.qwen;
/** Transpiled from Rust `src/qwen.rs` struct DeltaState (full field-for-field transpilation). */
public final class DeltaState {
 /** Rust field type: `Vec<f32>`. */ public float[] History;
 /** Rust field type: `Vec<f32>`. */ public float[] Memory;
 public DeltaState(){}
 public DeltaState(float[] p0, float[] p1){
  this.History=p0;
  this.Memory=p1;
 }
 public float[] GetHistory(){return History;} public void SetHistory(float[] v){this.History=v;}
 public float[] GetMemory(){return Memory;} public void SetMemory(float[] v){this.Memory=v;}
}
