package org.bytedeco.inferrax.checkpoint;
import org.bytedeco.inferrax.Range;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.QuantFormat;
/** Transpiled from Rust `src/checkpoint.rs` struct NativeQuantLayout (full field-for-field transpilation). */
public final class NativeQuantLayout {
 /** Rust field type: `QuantFormat`. */ public QuantFormat Format;
 /** Rust field type: `usize`. */ public long Cols;
 /** Rust field type: `(usize, Range<usize>)`. */ public Pair<Long, Range> Scales;
 /** Rust field type: `f32`. */ public float TensorScale;
 public NativeQuantLayout(){}
 public NativeQuantLayout(QuantFormat p0, long p1, Pair<Long, Range> p2, float p3){
  this.Format=p0;
  this.Cols=p1;
  this.Scales=p2;
  this.TensorScale=p3;
 }
 public QuantFormat GetFormat(){return Format;} public void SetFormat(QuantFormat v){this.Format=v;}
 public long GetCols(){return Cols;} public void SetCols(long v){this.Cols=v;}
 public Pair<Long, Range> GetScales(){return Scales;} public void SetScales(Pair<Long, Range> v){this.Scales=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
}
