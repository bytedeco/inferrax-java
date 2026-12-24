package org.bytedeco.inferrax.surgecore.engine;
import org.bytedeco.inferrax.mistral5.Kv;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.surgecore.engine.sched.Queue;
import org.bytedeco.inferrax.surgecore.engine.sched.TokenBudget;
import org.bytedeco.inferrax.surgecore.kv.KvCore;
import org.bytedeco.inferrax.surgecore.kv.SnapshotIndex;
/** Transpiled from Rust `vendor/surgecore/src/engine/dp.rs` struct RankState (full field-for-field transpilation). */
public final class RankState {
 /** Rust field type: `usize`. */ public long Index;
 /** Rust field type: `Queue`. */ public Queue Waiting;
 /** Rust field type: `Vec<Handle>`. */ public long[] Running;
 /** Rust field type: `KvCore`. */ public KvCore Kv;
 /** Rust field type: `Option<SnapshotIndex>`. */ public SnapshotIndex Snapshots;
 /** Rust field type: `Option<TokenBudget>`. */ public TokenBudget Budget;
 /** Rust field type: `Vec<Handle>`. */ public long[] Finished;
 /** Rust field type: `usize`. */ public long MaxRunning;
 /** Rust field type: `Vec<usize>`. */ public long[] Buckets;
 /** Rust field type: `usize`. */ public long CurrentBucket;
 /** Rust field type: `u32`. */ public int PageOffset;
 /** Rust field type: `Option<Vec<Handle>>`. */ public long[] FinishedSet;
 /** Rust field type: `Vec<(i64, u64)>`. */ public Pair<Long, Long>[] Retiring;
 /** Rust field type: `u64`. */ public long LostHits;
 /** Rust field type: `u64`. */ public long LostHitTokens;
 public RankState(){}
 public RankState(long p0, Queue p1, long[] p2, KvCore p3, SnapshotIndex p4, TokenBudget p5, long[] p6, long p7, long[] p8, long p9, int p10, long[] p11, Pair<Long, Long>[] p12, long p13, long p14){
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
 public Queue GetWaiting(){return Waiting;} public void SetWaiting(Queue v){this.Waiting=v;}
 public long[] GetRunning(){return Running;} public void SetRunning(long[] v){this.Running=v;}
 public KvCore GetKv(){return Kv;} public void SetKv(KvCore v){this.Kv=v;}
 public SnapshotIndex GetSnapshots(){return Snapshots;} public void SetSnapshots(SnapshotIndex v){this.Snapshots=v;}
 public TokenBudget GetBudget(){return Budget;} public void SetBudget(TokenBudget v){this.Budget=v;}
 public long[] GetFinished(){return Finished;} public void SetFinished(long[] v){this.Finished=v;}
 public long GetMaxRunning(){return MaxRunning;} public void SetMaxRunning(long v){this.MaxRunning=v;}
 public long[] GetBuckets(){return Buckets;} public void SetBuckets(long[] v){this.Buckets=v;}
 public long GetCurrentBucket(){return CurrentBucket;} public void SetCurrentBucket(long v){this.CurrentBucket=v;}
 public int GetPageOffset(){return PageOffset;} public void SetPageOffset(int v){this.PageOffset=v;}
 public long[] GetFinishedSet(){return FinishedSet;} public void SetFinishedSet(long[] v){this.FinishedSet=v;}
 public Pair<Long, Long>[] GetRetiring(){return Retiring;} public void SetRetiring(Pair<Long, Long>[] v){this.Retiring=v;}
 public long GetLostHits(){return LostHits;} public void SetLostHits(long v){this.LostHits=v;}
 public long GetLostHitTokens(){return LostHitTokens;} public void SetLostHitTokens(long v){this.LostHitTokens=v;}
}
