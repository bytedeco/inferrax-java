package org.bytedeco.inferrax.structs.surgecore.engine.sched;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/schedule.rs` struct RankStep (full field-for-field transpilation). */
public final class RankStep {
 /** Rust field type: `Vec<Entry>`. */ public Object[] Entries;
 /** Rust field type: `Vec<Handle>`. */ public Object[] Preempted;
 /** Rust field type: `Vec<(Handle, i64)>`. */ public Object[] Restores;
 /** Rust field type: `Vec<(Handle, i64)>`. */ public Object[] Saves;
 /** Rust field type: `i64`. */ public long BudgetInitial;
 /** Rust field type: `i64`. */ public long BudgetRemaining;
 /** Rust field type: `Vec<i64>`. */ public long[] CommonPrefix;
 public RankStep(){}
 public RankStep(Object[] p0, Object[] p1, Object[] p2, Object[] p3, long p4, long p5, long[] p6){
  this.Entries=p0;
  this.Preempted=p1;
  this.Restores=p2;
  this.Saves=p3;
  this.BudgetInitial=p4;
  this.BudgetRemaining=p5;
  this.CommonPrefix=p6;
 }
 public Object[] GetEntries(){return Entries;} public void SetEntries(Object[] v){this.Entries=v;}
 public Object[] GetPreempted(){return Preempted;} public void SetPreempted(Object[] v){this.Preempted=v;}
 public Object[] GetRestores(){return Restores;} public void SetRestores(Object[] v){this.Restores=v;}
 public Object[] GetSaves(){return Saves;} public void SetSaves(Object[] v){this.Saves=v;}
 public long GetBudgetInitial(){return BudgetInitial;} public void SetBudgetInitial(long v){this.BudgetInitial=v;}
 public long GetBudgetRemaining(){return BudgetRemaining;} public void SetBudgetRemaining(long v){this.BudgetRemaining=v;}
 public long[] GetCommonPrefix(){return CommonPrefix;} public void SetCommonPrefix(long[] v){this.CommonPrefix=v;}
}
