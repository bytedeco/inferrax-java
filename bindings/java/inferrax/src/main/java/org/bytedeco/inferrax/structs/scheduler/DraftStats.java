package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct DraftStats (full field-for-field transpilation). */
public final class DraftStats {
 /** Rust field type: `usize`. */ public long Verified;
 /** Rust field type: `usize`. */ public long Accepted;
 /** Rust field type: `usize`. */ public long Replayed;
 public DraftStats(){}
 public DraftStats(long p0, long p1, long p2){
  this.Verified=p0;
  this.Accepted=p1;
  this.Replayed=p2;
 }
 public long GetVerified(){return Verified;} public void SetVerified(long v){this.Verified=v;}
 public long GetAccepted(){return Accepted;} public void SetAccepted(long v){this.Accepted=v;}
 public long GetReplayed(){return Replayed;} public void SetReplayed(long v){this.Replayed=v;}
}
