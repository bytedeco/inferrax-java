package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/plan.rs` struct Plan (full field-for-field transpilation). */
public final class Plan {
 /** Rust field type: `u64`. */ public long Id;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `Vec<Handle>`. */ public Object[] Handles;
 /** Rust field type: `Vec<i32>`. */ public int[] Scheduled;
 /** Rust field type: `Vec<i32>`. */ public int[] Computed;
 /** Rust field type: `Vec<u8>`. */ public int[] Kinds;
 /** Rust field type: `Vec<u8>`. */ public int[] Emits;
 /** Rust field type: `Vec<i32>`. */ public int[] SpecSlots;
 /** Rust field type: `Vec<i64>`. */ public long[] InflightDrafts;
 /** Rust field type: `Vec<i32>`. */ public int[] NewPages;
 /** Rust field type: `Vec<i32>`. */ public int[] NewPageOffsets;
 /** Rust field type: `Vec<i32>`. */ public int[] RankOffsets;
 /** Rust field type: `Vec<i32>`. */ public int[] DraftTokens;
 /** Rust field type: `Vec<i32>`. */ public int[] DraftOffsets;
 /** Rust field type: `Vec<i32>`. */ public int[] NewTokens;
 /** Rust field type: `Vec<i32>`. */ public int[] NewTokenOffsets;
 /** Rust field type: `Vec<i32>`. */ public int[] CommonPrefixPages;
 /** Rust field type: `i64`. */ public long ReqBucket;
 /** Rust field type: `i64`. */ public long NumDraftTokensNext;
 /** Rust field type: `Vec<Handle>`. */ public Object[] Preempted;
 /** Rust field type: `Vec<Handle>`. */ public Object[] Finished;
 /** Rust field type: `Vec<[i32; 2]>`. */ public int[][] SnapshotRestores;
 /** Rust field type: `Vec<[i32; 2]>`. */ public int[][] SnapshotSaves;
 /** Rust field type: `Vec<i64>`. */ public long[] Stats;
 public Plan(){}
 public Plan(long p0, int p1, Object[] p2, int[] p3, int[] p4, int[] p5, int[] p6, int[] p7, long[] p8, int[] p9, int[] p10, int[] p11, int[] p12, int[] p13, int[] p14, int[] p15, int[] p16, long p17, long p18, Object[] p19, Object[] p20, int[][] p21, int[][] p22, long[] p23){
  this.Id=p0;
  this.Flags=p1;
  this.Handles=p2;
  this.Scheduled=p3;
  this.Computed=p4;
  this.Kinds=p5;
  this.Emits=p6;
  this.SpecSlots=p7;
  this.InflightDrafts=p8;
  this.NewPages=p9;
  this.NewPageOffsets=p10;
  this.RankOffsets=p11;
  this.DraftTokens=p12;
  this.DraftOffsets=p13;
  this.NewTokens=p14;
  this.NewTokenOffsets=p15;
  this.CommonPrefixPages=p16;
  this.ReqBucket=p17;
  this.NumDraftTokensNext=p18;
  this.Preempted=p19;
  this.Finished=p20;
  this.SnapshotRestores=p21;
  this.SnapshotSaves=p22;
  this.Stats=p23;
 }
 public long GetId(){return Id;} public void SetId(long v){this.Id=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public Object[] GetHandles(){return Handles;} public void SetHandles(Object[] v){this.Handles=v;}
 public int[] GetScheduled(){return Scheduled;} public void SetScheduled(int[] v){this.Scheduled=v;}
 public int[] GetComputed(){return Computed;} public void SetComputed(int[] v){this.Computed=v;}
 public int[] GetKinds(){return Kinds;} public void SetKinds(int[] v){this.Kinds=v;}
 public int[] GetEmits(){return Emits;} public void SetEmits(int[] v){this.Emits=v;}
 public int[] GetSpecSlots(){return SpecSlots;} public void SetSpecSlots(int[] v){this.SpecSlots=v;}
 public long[] GetInflightDrafts(){return InflightDrafts;} public void SetInflightDrafts(long[] v){this.InflightDrafts=v;}
 public int[] GetNewPages(){return NewPages;} public void SetNewPages(int[] v){this.NewPages=v;}
 public int[] GetNewPageOffsets(){return NewPageOffsets;} public void SetNewPageOffsets(int[] v){this.NewPageOffsets=v;}
 public int[] GetRankOffsets(){return RankOffsets;} public void SetRankOffsets(int[] v){this.RankOffsets=v;}
 public int[] GetDraftTokens(){return DraftTokens;} public void SetDraftTokens(int[] v){this.DraftTokens=v;}
 public int[] GetDraftOffsets(){return DraftOffsets;} public void SetDraftOffsets(int[] v){this.DraftOffsets=v;}
 public int[] GetNewTokens(){return NewTokens;} public void SetNewTokens(int[] v){this.NewTokens=v;}
 public int[] GetNewTokenOffsets(){return NewTokenOffsets;} public void SetNewTokenOffsets(int[] v){this.NewTokenOffsets=v;}
 public int[] GetCommonPrefixPages(){return CommonPrefixPages;} public void SetCommonPrefixPages(int[] v){this.CommonPrefixPages=v;}
 public long GetReqBucket(){return ReqBucket;} public void SetReqBucket(long v){this.ReqBucket=v;}
 public long GetNumDraftTokensNext(){return NumDraftTokensNext;} public void SetNumDraftTokensNext(long v){this.NumDraftTokensNext=v;}
 public Object[] GetPreempted(){return Preempted;} public void SetPreempted(Object[] v){this.Preempted=v;}
 public Object[] GetFinished(){return Finished;} public void SetFinished(Object[] v){this.Finished=v;}
 public int[][] GetSnapshotRestores(){return SnapshotRestores;} public void SetSnapshotRestores(int[][] v){this.SnapshotRestores=v;}
 public int[][] GetSnapshotSaves(){return SnapshotSaves;} public void SetSnapshotSaves(int[][] v){this.SnapshotSaves=v;}
 public long[] GetStats(){return Stats;} public void SetStats(long[] v){this.Stats=v;}
}
