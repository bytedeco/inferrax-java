package org.bytedeco.inferrax.structs.surgecore.engine.sched;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/budget.rs` struct TokenBudget (full field-for-field transpilation). */
public final class TokenBudget {
 /** Rust field type: `i64`. */ public long MaxBatch;
 /** Rust field type: `i64`. */ public long PageSize;
 /** Rust field type: `i64`. */ public long Margin;
 /** Rust field type: `i64`. */ public long Remaining;
 public TokenBudget(){}
 public TokenBudget(long p0, long p1, long p2, long p3){
  this.MaxBatch=p0;
  this.PageSize=p1;
  this.Margin=p2;
  this.Remaining=p3;
 }
 public long GetMaxBatch(){return MaxBatch;} public void SetMaxBatch(long v){this.MaxBatch=v;}
 public long GetPageSize(){return PageSize;} public void SetPageSize(long v){this.PageSize=v;}
 public long GetMargin(){return Margin;} public void SetMargin(long v){this.Margin=v;}
 public long GetRemaining(){return Remaining;} public void SetRemaining(long v){this.Remaining=v;}
}
