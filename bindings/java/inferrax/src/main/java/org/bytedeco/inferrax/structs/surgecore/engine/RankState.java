package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/dp.rs` struct RankState (full field-for-field transpilation). */
public final class RankState {
 /** Rust field type: `usize`. */ public long Index;
 /** Rust field type: `Queue`. */ public Object Waiting;
 /** Rust field type: `Vec<Handle>`. */ public Object[] Running;
 /** Rust field type: `KvCore`. */ public Object Kv;
 /** Rust field type: `Option<SnapshotIndex>`. */ public Object Snapshots;
 /** Rust field type: `Option<TokenBudget>`. */ public Object Budget;
 /** Rust field type: `Vec<Handle>`. */ public Object[] Finished;
 /** Rust field type: `usize`. */ public long MaxRunning;
 /** Rust field type: `Vec<usize>`. */ public long[] Buckets;
 /** Rust field type: `usize`. */ public long CurrentBucket;
 /** Rust field type: `u32`. */ public int PageOffset;
 /** Rust field type: `Option<Vec<Handle>>`. */ public Object[] FinishedSet;
 /** Rust field type: `Vec<(i64, u64)>`. */ public Object[] Retiring;
 /** Rust field type: `u64`. */ public long LostHits;
 /** Rust field type: `u64`. */ public long LostHitTokens;
 public RankState(){}
 public RankState(long p0, Object p1, Object[] p2, Object p3, Object p4, Object p5, Object[] p6, long p7, long[] p8, long p9, int p10, Object[] p11, Object[] p12, long p13, long p14){
  this.Index=p0;
  this.Waiting=p1;
  this.Running=p2;
  this.Kv=p3;
  this.Snapshots=p4;
  this.Budget=p5;
  this.Finished=p6;
  this.MaxRunning=p7;
  this.Buckets=p8;
  this.CurrentBucket=p9;
  this.PageOffset=p10;
  this.FinishedSet=p11;
  this.Retiring=p12;
  this.LostHits=p13;
  this.LostHitTokens=p14;
 }
 public long GetIndex(){return Index;} public void SetIndex(long v){this.Index=v;}
 public Object GetWaiting(){return Waiting;} public void SetWaiting(Object v){this.Waiting=v;}
 public Object[] GetRunning(){return Running;} public void SetRunning(Object[] v){this.Running=v;}
 public Object GetKv(){return Kv;} public void SetKv(Object v){this.Kv=v;}
 public Object GetSnapshots(){return Snapshots;} public void SetSnapshots(Object v){this.Snapshots=v;}
 public Object GetBudget(){return Budget;} public void SetBudget(Object v){this.Budget=v;}
 public Object[] GetFinished(){return Finished;} public void SetFinished(Object[] v){this.Finished=v;}
 public long GetMaxRunning(){return MaxRunning;} public void SetMaxRunning(long v){this.MaxRunning=v;}
 public long[] GetBuckets(){return Buckets;} public void SetBuckets(long[] v){this.Buckets=v;}
 public long GetCurrentBucket(){return CurrentBucket;} public void SetCurrentBucket(long v){this.CurrentBucket=v;}
 public int GetPageOffset(){return PageOffset;} public void SetPageOffset(int v){this.PageOffset=v;}
 public Object[] GetFinishedSet(){return FinishedSet;} public void SetFinishedSet(Object[] v){this.FinishedSet=v;}
 public Object[] GetRetiring(){return Retiring;} public void SetRetiring(Object[] v){this.Retiring=v;}
 public long GetLostHits(){return LostHits;} public void SetLostHits(long v){this.LostHits=v;}
 public long GetLostHitTokens(){return LostHitTokens;} public void SetLostHitTokens(long v){this.LostHitTokens=v;}
}
