package org.bytedeco.inferrax.checkpoint;
import org.bytedeco.inferrax.QuantFormat;
/** Transpiled from Rust `src/checkpoint.rs` struct NativeQuant (full field-for-field transpilation). */
public final class NativeQuant {
 /** Rust field type: `QuantFormat`. */ public QuantFormat Format;
 /** Rust field type: `&'a [u8]`. */ public byte[] Scales;
 /** Rust field type: `f32`. */ public float TensorScale;
 public NativeQuant(){}
 public NativeQuant(QuantFormat p0, byte[] p1, float p2){
  this.Format=p0;
  this.Scales=p1;
  this.TensorScale=p2;
 }
 public QuantFormat GetFormat(){return Format;} public void SetFormat(QuantFormat v){this.Format=v;}
 public byte[] GetScales(){return Scales;} public void SetScales(byte[] v){this.Scales=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
}
