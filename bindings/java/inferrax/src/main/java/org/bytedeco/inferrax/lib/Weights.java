package org.bytedeco.inferrax.lib;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/lib.rs` struct Weights (full field-for-field transpilation). */
public final class Weights {
 /** Rust field type: `Vec<f32>`. */ public float[] Router;
 /** Rust field type: `Vec<u8>`. */ public int[] Packed;
 /** Rust field type: `Vec<f32>`. */ public float[] Scales;
 public Weights(){}
 public Weights(float[] p0, int[] p1, float[] p2){
  this.Router=p0;
  this.Packed=p1;
  this.Scales=p2;
 }
 public float[] GetRouter(){return Router;} public void SetRouter(float[] v){this.Router=v;}
 public int[] GetPacked(){return Packed;} public void SetPacked(int[] v){this.Packed=v;}
 public float[] GetScales(){return Scales;} public void SetScales(float[] v){this.Scales=v;}
}
