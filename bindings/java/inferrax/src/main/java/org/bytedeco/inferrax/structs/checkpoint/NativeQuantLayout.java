package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct NativeQuantLayout (full field-for-field transpilation). */
public final class NativeQuantLayout {
 /** Rust field type: `QuantFormat`. */ public Object Format;
 /** Rust field type: `usize`. */ public long Cols;
 /** Rust field type: `(usize, Range<usize>)`. */ public Object Scales;
 /** Rust field type: `f32`. */ public float TensorScale;
 public NativeQuantLayout(){}
 public NativeQuantLayout(Object p0, long p1, Object p2, float p3){
  this.Format=p0;
  this.Cols=p1;
  this.Scales=p2;
  this.TensorScale=p3;
 }
 public Object GetFormat(){return Format;} public void SetFormat(Object v){this.Format=v;}
 public long GetCols(){return Cols;} public void SetCols(long v){this.Cols=v;}
 public Object GetScales(){return Scales;} public void SetScales(Object v){this.Scales=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
}
