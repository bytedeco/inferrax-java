package org.bytedeco.inferrax.scheduler;
import org.bytedeco.inferrax.surgecore.engine.sched.TokenBudget;
/** Transpiled from Rust `src/scheduler.rs` struct SchedulerOptions (full field-for-field transpilation). */
public final class SchedulerOptions {
 /** Rust field type: `usize`. */ public long MaxSequences;
 /** Rust field type: `usize`. */ public long TokenBudget;
 /** Rust field type: `usize`. */ public long Lookahead;
 /** Rust field type: `Option<usize>`. */ public Long MaxModelLen;
 /** Rust field type: `usize`. */ public long PrefixCacheEntries;
 public SchedulerOptions(){}
 public SchedulerOptions(long p0, long p1, long p2, Long p3, long p4){
  this.MaxSequences=p0;
  this.TokenBudget=p1;
  this.Lookahead=p2;
  this.MaxModelLen=p3;
  this.PrefixCacheEntries=p4;
 }
 public long GetMaxSequences(){return MaxSequences;} public void SetMaxSequences(long v){this.MaxSequences=v;}
 public long GetTokenBudget(){return TokenBudget;} public void SetTokenBudget(long v){this.TokenBudget=v;}
 public long GetLookahead(){return Lookahead;} public void SetLookahead(long v){this.Lookahead=v;}
 public Long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(Long v){this.MaxModelLen=v;}
 public long GetPrefixCacheEntries(){return PrefixCacheEntries;} public void SetPrefixCacheEntries(long v){this.PrefixCacheEntries=v;}
}
