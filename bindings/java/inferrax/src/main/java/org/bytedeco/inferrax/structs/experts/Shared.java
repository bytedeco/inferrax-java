package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` struct Shared (full field-for-field transpilation). */
public final class Shared {
 /** Rust field type: `AtomicBool`. */ public Object Stopping;
 /** Rust field type: `AtomicUsize`. */ public Object BytesRead;
 /** Rust field type: `AtomicUsize`. */ public Object Resident;
 public Shared(){}
 public Shared(Object p0, Object p1, Object p2){
  this.Stopping=p0;
  this.BytesRead=p1;
  this.Resident=p2;
 }
 public Object GetStopping(){return Stopping;} public void SetStopping(Object v){this.Stopping=v;}
 public Object GetBytesRead(){return BytesRead;} public void SetBytesRead(Object v){this.BytesRead=v;}
 public Object GetResident(){return Resident;} public void SetResident(Object v){this.Resident=v;}
}
