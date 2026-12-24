package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/mod.rs` struct StepTimeTable (full field-for-field transpilation). */
public final class StepTimeTable {
 /** Rust field type: `Vec<i64>`. */ public long[] Buckets;
 /** Rust field type: `Vec<f64>`. */ public double[] Ms;
 public StepTimeTable(){}
 public StepTimeTable(long[] p0, double[] p1){
  this.Buckets=p0;
  this.Ms=p1;
 }
 public long[] GetBuckets(){return Buckets;} public void SetBuckets(long[] v){this.Buckets=v;}
 public double[] GetMs(){return Ms;} public void SetMs(double[] v){this.Ms=v;}
}
