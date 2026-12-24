package org.bytedeco.inferrax.quant;
import org.bytedeco.inferrax.linear.Layout;
import org.bytedeco.inferrax.QuantFormat;
/** Transpiled from Rust `src/quant.rs` struct QuantMatrix (full field-for-field transpilation). */
public final class QuantMatrix {
 /** Rust field type: `QuantFormat`. */ public QuantFormat Format;
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `usize`. */ public long Cols;
 /** Rust field type: `QuantLayout`. */ public QuantLayout Layout;
 /** Rust field type: `f32`. */ public float TensorScale;
 /** Rust field type: `Vec<u8>`. */ public int[] Bytes;
 public QuantMatrix(){}
 public QuantMatrix(QuantFormat p0, long p1, long p2, QuantLayout p3, float p4, int[] p5){
  this.Format=p0;
  this.Rows=p1;
  this.Cols=p2;
  this.Layout=p3;
  this.TensorScale=p4;
  this.Bytes=p5;
 }
 public QuantFormat GetFormat(){return Format;} public void SetFormat(QuantFormat v){this.Format=v;}
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public long GetCols(){return Cols;} public void SetCols(long v){this.Cols=v;}
 public QuantLayout GetLayout(){return Layout;} public void SetLayout(QuantLayout v){this.Layout=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
 public int[] GetBytes(){return Bytes;} public void SetBytes(int[] v){this.Bytes=v;}
}
