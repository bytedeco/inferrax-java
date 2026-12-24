package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct PleState (full field-for-field transpilation). */
public final class PleState {
 /** Rust field type: `*mut c_void`. */ public long Ring;
 /** Rust field type: `*mut c_void`. */ public long Pool;
 public PleState(){}
 public PleState(long p0, long p1){
  this.Ring=p0;
  this.Pool=p1;
 }
 public long GetRing(){return Ring;} public void SetRing(long v){this.Ring=v;}
 public long GetPool(){return Pool;} public void SetPool(long v){this.Pool=v;}
}
