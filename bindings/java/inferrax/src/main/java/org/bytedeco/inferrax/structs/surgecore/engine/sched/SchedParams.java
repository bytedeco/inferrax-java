package org.bytedeco.inferrax.structs.surgecore.engine.sched;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/mod.rs` struct SchedParams (full field-for-field transpilation). */
public final class SchedParams {
 /** Rust field type: `i64`. */ public long MaxModelLen;
 /** Rust field type: `i64`. */ public long TokenBudget;
 /** Rust field type: `i64`. */ public long LongPrefillThreshold;
 /** Rust field type: `bool`. */ public boolean ChunkedPrefill;
 /** Rust field type: `Policy`. */ public Object Policy;
 /** Rust field type: `bool`. */ public boolean AsyncScheduling;
 /** Rust field type: `i64`. */ public long PageSize;
 /** Rust field type: `i64`. */ public long MaxChunk;
 /** Rust field type: `i64`. */ public long Lookahead;
 /** Rust field type: `i64`. */ public long NumSpecTokens;
 /** Rust field type: `bool`. */ public boolean DecodeSnapshots;
 /** Rust field type: `bool`. */ public boolean SnapshotRouting;
 public SchedParams(){}
 public SchedParams(long p0, long p1, long p2, boolean p3, Object p4, boolean p5, long p6, long p7, long p8, long p9, boolean p10, boolean p11){
  this.MaxModelLen=p0;
  this.TokenBudget=p1;
  this.LongPrefillThreshold=p2;
  this.ChunkedPrefill=p3;
  this.Policy=p4;
  this.AsyncScheduling=p5;
  this.PageSize=p6;
  this.MaxChunk=p7;
  this.Lookahead=p8;
  this.NumSpecTokens=p9;
  this.DecodeSnapshots=p10;
  this.SnapshotRouting=p11;
 }
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public long GetTokenBudget(){return TokenBudget;} public void SetTokenBudget(long v){this.TokenBudget=v;}
 public long GetLongPrefillThreshold(){return LongPrefillThreshold;} public void SetLongPrefillThreshold(long v){this.LongPrefillThreshold=v;}
 public boolean GetChunkedPrefill(){return ChunkedPrefill;} public void SetChunkedPrefill(boolean v){this.ChunkedPrefill=v;}
 public Object GetPolicy(){return Policy;} public void SetPolicy(Object v){this.Policy=v;}
 public boolean GetAsyncScheduling(){return AsyncScheduling;} public void SetAsyncScheduling(boolean v){this.AsyncScheduling=v;}
 public long GetPageSize(){return PageSize;} public void SetPageSize(long v){this.PageSize=v;}
 public long GetMaxChunk(){return MaxChunk;} public void SetMaxChunk(long v){this.MaxChunk=v;}
 public long GetLookahead(){return Lookahead;} public void SetLookahead(long v){this.Lookahead=v;}
 public long GetNumSpecTokens(){return NumSpecTokens;} public void SetNumSpecTokens(long v){this.NumSpecTokens=v;}
 public boolean GetDecodeSnapshots(){return DecodeSnapshots;} public void SetDecodeSnapshots(boolean v){this.DecodeSnapshots=v;}
 public boolean GetSnapshotRouting(){return SnapshotRouting;} public void SetSnapshotRouting(boolean v){this.SnapshotRouting=v;}
}
