package org.bytedeco.inferrax.quant;
import org.bytedeco.inferrax.QuantFormat;
/** Transpiled from Rust `src/quant.rs` struct GpuQuantMatrix (full field-for-field transpilation). */
public final class GpuQuantMatrix {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `QuantFormat`. */ public QuantFormat Format;
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `usize`. */ public long Cols;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `f32`. */ public float TensorScale;
 public GpuQuantMatrix(){}
 public GpuQuantMatrix(long p0, QuantFormat p1, long p2, long p3, long p4, float p5){
  this.Handle=p0;
  this.Format=p1;
  this.Rows=p2;
  this.Cols=p3;
  this.Bytes=p4;
  this.TensorScale=p5;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public QuantFormat GetFormat(){return Format;} public void SetFormat(QuantFormat v){this.Format=v;}
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public long GetCols(){return Cols;} public void SetCols(long v){this.Cols=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
}
