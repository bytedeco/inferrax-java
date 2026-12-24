package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct Stats (full field-for-field transpilation). */
public final class Stats {
 /** Rust field type: `usize`. */ public long Preempted;
 /** Rust field type: `usize`. */ public long Stale;
 /** Rust field type: `usize`. */ public long SafePlans;
 /** Rust field type: `usize`. */ public long MidWindowStops;
 /** Rust field type: `Vec<usize>`. */ public long[] Accepted;
 public Stats(){}
 public Stats(long p0, long p1, long p2, long p3, long[] p4){
  this.Preempted=p0;
  this.Stale=p1;
  this.SafePlans=p2;
  this.MidWindowStops=p3;
  this.Accepted=p4;
 }
 public long GetPreempted(){return Preempted;} public void SetPreempted(long v){this.Preempted=v;}
 public long GetStale(){return Stale;} public void SetStale(long v){this.Stale=v;}
 public long GetSafePlans(){return SafePlans;} public void SetSafePlans(long v){this.SafePlans=v;}
 public long GetMidWindowStops(){return MidWindowStops;} public void SetMidWindowStops(long v){this.MidWindowStops=v;}
 public long[] GetAccepted(){return Accepted;} public void SetAccepted(long[] v){this.Accepted=v;}
}
