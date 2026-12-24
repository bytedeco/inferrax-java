package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct RouteChain (full field-for-field transpilation). */
public final class RouteChain {
 /** Rust field type: `*const NativeProjection`. */ public long Jobs;
 /** Rust field type: `[*const f32; 2]`. */ public long[] Norm;
 /** Rust field type: `[*mut c_void; 2]`. */ public long[] NormBuf;
 /** Rust field type: `*mut RoutedRow`. */ public long Rows;
 /** Rust field type: `f32`. */ public float Eps;
 public RouteChain(){}
 public RouteChain(long p0, long[] p1, long[] p2, long p3, float p4){
  this.Jobs=p0;
  this.Norm=p1;
  this.NormBuf=p2;
  this.Rows=p3;
  this.Eps=p4;
 }
 public long GetJobs(){return Jobs;} public void SetJobs(long v){this.Jobs=v;}
 public long[] GetNorm(){return Norm;} public void SetNorm(long[] v){this.Norm=v;}
 public long[] GetNormBuf(){return NormBuf;} public void SetNormBuf(long[] v){this.NormBuf=v;}
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
}
