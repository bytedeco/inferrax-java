package org.bytedeco.inferrax.structs.qwen;
/** Transpiled from Rust `src/qwen.rs` struct KvState (full field-for-field transpilation). */
public final class KvState {
 /** Rust field type: `Vec<f32>`. */ public float[] Keys;
 /** Rust field type: `Vec<f32>`. */ public float[] Values;
 /** Rust field type: `Vec<f32>`. */ public float[] QsaRawK;
 /** Rust field type: `Vec<f32>`. */ public float[] QsaBlockK;
 public KvState(){}
 public KvState(float[] p0, float[] p1, float[] p2, float[] p3){
  this.Keys=p0;
  this.Values=p1;
  this.QsaRawK=p2;
  this.QsaBlockK=p3;
 }
 public float[] GetKeys(){return Keys;} public void SetKeys(float[] v){this.Keys=v;}
 public float[] GetValues(){return Values;} public void SetValues(float[] v){this.Values=v;}
 public float[] GetQsaRawK(){return QsaRawK;} public void SetQsaRawK(float[] v){this.QsaRawK=v;}
 public float[] GetQsaBlockK(){return QsaBlockK;} public void SetQsaBlockK(float[] v){this.QsaBlockK=v;}
}
