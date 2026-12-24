package org.bytedeco.inferrax.experts;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
/** Transpiled from Rust `src/experts.rs` struct Shared (full field-for-field transpilation). */
public final class Shared {
 /** Rust field type: `AtomicBool`. */ public AtomicBoolean Stopping;
 /** Rust field type: `AtomicUsize`. */ public AtomicLong BytesRead;
 /** Rust field type: `AtomicUsize`. */ public AtomicLong Resident;
 public Shared(){}
 public Shared(AtomicBoolean p0, AtomicLong p1, AtomicLong p2){
  this.Stopping=p0;
  this.BytesRead=p1;
  this.Resident=p2;
 }
 public AtomicBoolean GetStopping(){return Stopping;} public void SetStopping(AtomicBoolean v){this.Stopping=v;}
 public AtomicLong GetBytesRead(){return BytesRead;} public void SetBytesRead(AtomicLong v){this.BytesRead=v;}
 public AtomicLong GetResident(){return Resident;} public void SetResident(AtomicLong v){this.Resident=v;}
}
