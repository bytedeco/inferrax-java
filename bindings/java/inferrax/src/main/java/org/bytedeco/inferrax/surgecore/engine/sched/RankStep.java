package org.bytedeco.inferrax.surgecore.engine.sched;
import org.bytedeco.inferrax.checkpoint.Entry;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/schedule.rs` struct RankStep (full field-for-field transpilation). */
public final class RankStep {
 /** Rust field type: `Vec<Entry>`. */ public Entry[] Entries;
 /** Rust field type: `Vec<Handle>`. */ public long[] Preempted;
 /** Rust field type: `Vec<(Handle, i64)>`. */ public Pair<Long, Long>[] Restores;
 /** Rust field type: `Vec<(Handle, i64)>`. */ public Pair<Long, Long>[] Saves;
 /** Rust field type: `i64`. */ public long BudgetInitial;
 /** Rust field type: `i64`. */ public long BudgetRemaining;
 /** Rust field type: `Vec<i64>`. */ public long[] CommonPrefix;
 public RankStep(){}
 public RankStep(Entry[] p0, long[] p1, Pair<Long, Long>[] p2, Pair<Long, Long>[] p3, long p4, long p5, long[] p6){
  this.Entries=p0;
  this.Preempted=p1;
  this.Restores=p2;
  this.Saves=p3;
  this.BudgetInitial=p4;
  this.BudgetRemaining=p5;
  this.CommonPrefix=p6;
 }
 public Entry[] GetEntries(){return Entries;} public void SetEntries(Entry[] v){this.Entries=v;}
 public long[] GetPreempted(){return Preempted;} public void SetPreempted(long[] v){this.Preempted=v;}
 public Pair<Long, Long>[] GetRestores(){return Restores;} public void SetRestores(Pair<Long, Long>[] v){this.Restores=v;}
 public Pair<Long, Long>[] GetSaves(){return Saves;} public void SetSaves(Pair<Long, Long>[] v){this.Saves=v;}
 public long GetBudgetInitial(){return BudgetInitial;} public void SetBudgetInitial(long v){this.BudgetInitial=v;}
 public long GetBudgetRemaining(){return BudgetRemaining;} public void SetBudgetRemaining(long v){this.BudgetRemaining=v;}
 public long[] GetCommonPrefix(){return CommonPrefix;} public void SetCommonPrefix(long[] v){this.CommonPrefix=v;}
}
