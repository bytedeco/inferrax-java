package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/mod.rs` struct EngineCore (full field-for-field transpilation). */
public final class EngineCore {
 /** Rust field type: `SchedParams`. */ public Object Params;
 /** Rust field type: `usize`. */ public long NumGroups;
 /** Rust field type: `usize`. */ public long PagesPerRank;
 /** Rust field type: `RequestTable`. */ public Object Reqs;
 /** Rust field type: `Vec<RankState>`. */ public Object[] Ranks;
 /** Rust field type: `VecDeque<u64>`. */ public long[] Inflight;
 /** Rust field type: `u64`. */ public long NextPlan;
 /** Rust field type: `Option<VerifyBudget>`. */ public Object Verify;
 /** Rust field type: `Option<(u64, i64, Instant)>`. */ public Object Timing;
 /** Rust field type: `i64`. */ public long AdmissionHold;
 /** Rust field type: `i64`. */ public long AdmissionHeld;
 /** Rust field type: `Option<StepCost>`. */ public Object StepCost;
 public EngineCore(){}
 public EngineCore(Object p0, long p1, long p2, Object p3, Object[] p4, long[] p5, long p6, Object p7, Object p8, long p9, long p10, Object p11){
  this.Params=p0;
  this.NumGroups=p1;
  this.PagesPerRank=p2;
  this.Reqs=p3;
  this.Ranks=p4;
  this.Inflight=p5;
  this.NextPlan=p6;
  this.Verify=p7;
  this.Timing=p8;
  this.AdmissionHold=p9;
  this.AdmissionHeld=p10;
  this.StepCost=p11;
 }
 public Object GetParams(){return Params;} public void SetParams(Object v){this.Params=v;}
 public long GetNumGroups(){return NumGroups;} public void SetNumGroups(long v){this.NumGroups=v;}
 public long GetPagesPerRank(){return PagesPerRank;} public void SetPagesPerRank(long v){this.PagesPerRank=v;}
 public Object GetReqs(){return Reqs;} public void SetReqs(Object v){this.Reqs=v;}
 public Object[] GetRanks(){return Ranks;} public void SetRanks(Object[] v){this.Ranks=v;}
 public long[] GetInflight(){return Inflight;} public void SetInflight(long[] v){this.Inflight=v;}
 public long GetNextPlan(){return NextPlan;} public void SetNextPlan(long v){this.NextPlan=v;}
 public Object GetVerify(){return Verify;} public void SetVerify(Object v){this.Verify=v;}
 public Object GetTiming(){return Timing;} public void SetTiming(Object v){this.Timing=v;}
 public long GetAdmissionHold(){return AdmissionHold;} public void SetAdmissionHold(long v){this.AdmissionHold=v;}
 public long GetAdmissionHeld(){return AdmissionHeld;} public void SetAdmissionHeld(long v){this.AdmissionHeld=v;}
 public Object GetStepCost(){return StepCost;} public void SetStepCost(Object v){this.StepCost=v;}
}
