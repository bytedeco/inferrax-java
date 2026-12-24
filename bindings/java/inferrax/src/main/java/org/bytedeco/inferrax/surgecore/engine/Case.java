package org.bytedeco.inferrax.surgecore.engine;
import org.bytedeco.inferrax.surgecore.engine.sched.Policy;
import org.bytedeco.inferrax.surgecore.kv.Group;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct Case (full field-for-field transpilation). */
public final class Case {
 /** Rust field type: `i64`. */ public long K;
 /** Rust field type: `Vec<Group>`. */ public Group[] Groups;
 /** Rust field type: `i64`. */ public long PageSize;
 /** Rust field type: `usize`. */ public long NumPages;
 /** Rust field type: `usize`. */ public long Dp;
 /** Rust field type: `i64`. */ public long Budget;
 /** Rust field type: `i64`. */ public long MaxModelLen;
 /** Rust field type: `bool`. */ public boolean Caching;
 /** Rust field type: `Policy`. */ public Policy Policy;
 /** Rust field type: `Vec<Spec>`. */ public Spec[] Reqs;
 /** Rust field type: `u64`. */ public long Seed;
 public Case(){}
 public Case(long p0, Group[] p1, long p2, long p3, long p4, long p5, long p6, boolean p7, Policy p8, Spec[] p9, long p10){
  this.K=p0;
  this.Groups=p1;
  this.PageSize=p2;
  this.NumPages=p3;
  this.Dp=p4;
  this.Budget=p5;
  this.MaxModelLen=p6;
  this.Caching=p7;
  this.Policy=p8;
  this.Reqs=p9;
  this.Seed=p10;
 }
 public long GetK(){return K;} public void SetK(long v){this.K=v;}
 public Group[] GetGroups(){return Groups;} public void SetGroups(Group[] v){this.Groups=v;}
 public long GetPageSize(){return PageSize;} public void SetPageSize(long v){this.PageSize=v;}
 public long GetNumPages(){return NumPages;} public void SetNumPages(long v){this.NumPages=v;}
 public long GetDp(){return Dp;} public void SetDp(long v){this.Dp=v;}
 public long GetBudget(){return Budget;} public void SetBudget(long v){this.Budget=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public boolean GetCaching(){return Caching;} public void SetCaching(boolean v){this.Caching=v;}
 public Policy GetPolicy(){return Policy;} public void SetPolicy(Policy v){this.Policy=v;}
 public Spec[] GetReqs(){return Reqs;} public void SetReqs(Spec[] v){this.Reqs=v;}
 public long GetSeed(){return Seed;} public void SetSeed(long v){this.Seed=v;}
}
