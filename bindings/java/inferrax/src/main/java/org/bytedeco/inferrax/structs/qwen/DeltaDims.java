package org.bytedeco.inferrax.structs.qwen;
/** Transpiled from Rust `src/qwen.rs` struct DeltaDims (full field-for-field transpilation). */
public final class DeltaDims {
 /** Rust field type: `usize`. */ public long Nk;
 /** Rust field type: `usize`. */ public long Nv;
 /** Rust field type: `usize`. */ public long Dk;
 /** Rust field type: `usize`. */ public long Dv;
 public DeltaDims(){}
 public DeltaDims(long p0, long p1, long p2, long p3){
  this.Nk=p0;
  this.Nv=p1;
  this.Dk=p2;
  this.Dv=p3;
 }
 public long GetNk(){return Nk;} public void SetNk(long v){this.Nk=v;}
 public long GetNv(){return Nv;} public void SetNv(long v){this.Nv=v;}
 public long GetDk(){return Dk;} public void SetDk(long v){this.Dk=v;}
 public long GetDv(){return Dv;} public void SetDv(long v){this.Dv=v;}
}
