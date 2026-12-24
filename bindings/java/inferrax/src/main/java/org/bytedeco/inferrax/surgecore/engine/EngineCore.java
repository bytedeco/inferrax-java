package org.bytedeco.inferrax.surgecore.engine;
import java.time.Instant;
import org.bytedeco.inferrax.Triple;
import org.bytedeco.inferrax.surgecore.engine.sched.SchedParams;
import org.bytedeco.inferrax.surgecore.engine.sched.StepCost;
/** Transpiled from Rust `vendor/surgecore/src/engine/mod.rs` struct EngineCore (full field-for-field transpilation). */
public final class EngineCore {
 /** Rust field type: `SchedParams`. */ public SchedParams Params;
 /** Rust field type: `usize`. */ public long NumGroups;
 /** Rust field type: `usize`. */ public long PagesPerRank;
 /** Rust field type: `RequestTable`. */ public RequestTable Reqs;
 /** Rust field type: `Vec<RankState>`. */ public RankState[] Ranks;
 /** Rust field type: `VecDeque<u64>`. */ public long[] Inflight;
 /** Rust field type: `u64`. */ public long NextPlan;
 /** Rust field type: `Option<VerifyBudget>`. */ public VerifyBudget Verify;
 /** Rust field type: `Option<(u64, i64, Instant)>`. */ public Triple<Long, Long, Instant> Timing;
 /** Rust field type: `i64`. */ public long AdmissionHold;
 /** Rust field type: `i64`. */ public long AdmissionHeld;
 /** Rust field type: `Option<StepCost>`. */ public StepCost StepCost;
 public EngineCore(){}
 public EngineCore(SchedParams p0, long p1, long p2, RequestTable p3, RankState[] p4, long[] p5, long p6, VerifyBudget p7, Triple<Long, Long, Instant> p8, long p9, long p10, StepCost p11){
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
 public SchedParams GetParams(){return Params;} public void SetParams(SchedParams v){this.Params=v;}
 public long GetNumGroups(){return NumGroups;} public void SetNumGroups(long v){this.NumGroups=v;}
 public long GetPagesPerRank(){return PagesPerRank;} public void SetPagesPerRank(long v){this.PagesPerRank=v;}
 public RequestTable GetReqs(){return Reqs;} public void SetReqs(RequestTable v){this.Reqs=v;}
 public RankState[] GetRanks(){return Ranks;} public void SetRanks(RankState[] v){this.Ranks=v;}
 public long[] GetInflight(){return Inflight;} public void SetInflight(long[] v){this.Inflight=v;}
 public long GetNextPlan(){return NextPlan;} public void SetNextPlan(long v){this.NextPlan=v;}
 public VerifyBudget GetVerify(){return Verify;} public void SetVerify(VerifyBudget v){this.Verify=v;}
 public Triple<Long, Long, Instant> GetTiming(){return Timing;} public void SetTiming(Triple<Long, Long, Instant> v){this.Timing=v;}
 public long GetAdmissionHold(){return AdmissionHold;} public void SetAdmissionHold(long v){this.AdmissionHold=v;}
 public long GetAdmissionHeld(){return AdmissionHeld;} public void SetAdmissionHeld(long v){this.AdmissionHeld=v;}
 public StepCost GetStepCost(){return StepCost;} public void SetStepCost(StepCost v){this.StepCost=v;}
}
