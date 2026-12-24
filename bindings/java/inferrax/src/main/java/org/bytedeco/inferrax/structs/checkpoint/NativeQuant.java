package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct NativeQuant (full field-for-field transpilation). */
public final class NativeQuant {
 /** Rust field type: `QuantFormat`. */ public Object Format;
 /** Rust field type: `&'a [u8]`. */ public Object Scales;
 /** Rust field type: `f32`. */ public float TensorScale;
 public NativeQuant(){}
 public NativeQuant(Object p0, Object p1, float p2){
  this.Format=p0;
  this.Scales=p1;
  this.TensorScale=p2;
 }
 public Object GetFormat(){return Format;} public void SetFormat(Object v){this.Format=v;}
 public Object GetScales(){return Scales;} public void SetScales(Object v){this.Scales=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
}
