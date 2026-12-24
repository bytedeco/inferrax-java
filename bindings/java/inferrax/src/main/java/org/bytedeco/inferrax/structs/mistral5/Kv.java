package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Kv (full field-for-field transpilation). */
public final class Kv {
 /** Rust field type: `Vec<f32>`. */ public float[] Keys;
 /** Rust field type: `Vec<f32>`. */ public float[] Values;
 public Kv(){}
 public Kv(float[] p0, float[] p1){
  this.Keys=p0;
  this.Values=p1;
 }
 public float[] GetKeys(){return Keys;} public void SetKeys(float[] v){this.Keys=v;}
 public float[] GetValues(){return Values;} public void SetValues(float[] v){this.Values=v;}
}
