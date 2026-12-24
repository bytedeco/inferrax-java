package org.bytedeco.inferrax.surgecore.engine;
import org.bytedeco.inferrax.surgecore.engine.sched.TokenBudget;
import org.bytedeco.inferrax.surgecore.engine.sched.Policy;
import org.bytedeco.inferrax.surgecore.kv.Group;
/** Transpiled from Rust `vendor/surgecore/src/engine/mod.rs` struct EngineConfig (full field-for-field transpilation). */
public final class EngineConfig {
 /** Rust field type: `usize`. */ public long MaxRows;
 /** Rust field type: `i64`. */ public long MaxModelLen;
 /** Rust field type: `usize`. */ public long NumPages;
 /** Rust field type: `usize`. */ public long DpSize;
 /** Rust field type: `Vec<Group>`. */ public Group[] Groups;
 /** Rust field type: `i64`. */ public long TokenBudget;
 /** Rust field type: `i64`. */ public long LongPrefillThreshold;
 /** Rust field type: `bool`. */ public boolean ChunkedPrefill;
 /** Rust field type: `Option<i64>`. */ public Long TokenSafetyMargin;
 /** Rust field type: `Policy`. */ public Policy Policy;
 /** Rust field type: `bool`. */ public boolean PrefixCaching;
 /** Rust field type: `i64`. */ public long SnapshotSlots;
 /** Rust field type: `bool`. */ public boolean AsyncScheduling;
 /** Rust field type: `Vec<i64>`. */ public long[] ReqBuckets;
 /** Rust field type: `i64`. */ public long NumSpecTokens;
 /** Rust field type: `bool`. */ public boolean UseEagle;
 /** Rust field type: `bool`. */ public boolean IncludeFinishedSet;
 /** Rust field type: `i64`. */ public long DpAdmissionHold;
 /** Rust field type: `bool`. */ public boolean DecodeSnapshots;
 /** Rust field type: `bool`. */ public boolean SnapshotRouting;
 public EngineConfig(){}
 public EngineConfig(long p0, long p1, long p2, long p3, Group[] p4, long p5, long p6, boolean p7, Long p8, Policy p9, boolean p10, long p11, boolean p12, long[] p13, long p14, boolean p15, boolean p16, long p17, boolean p18, boolean p19){
  this.MaxRows=p0;
  this.MaxModelLen=p1;
  this.NumPages=p2;
  this.DpSize=p3;
  this.Groups=p4;
  this.TokenBudget=p5;
  this.LongPrefillThreshold=p6;
  this.ChunkedPrefill=p7;
  this.TokenSafetyMargin=p8;
  this.Policy=p9;
  this.PrefixCaching=p10;
  this.SnapshotSlots=p11;
  this.AsyncScheduling=p12;
  this.ReqBuckets=p13;
  this.NumSpecTokens=p14;
  this.UseEagle=p15;
  this.IncludeFinishedSet=p16;
  this.DpAdmissionHold=p17;
  this.DecodeSnapshots=p18;
  this.SnapshotRouting=p19;
 }
 public long GetMaxRows(){return MaxRows;} public void SetMaxRows(long v){this.MaxRows=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public long GetNumPages(){return NumPages;} public void SetNumPages(long v){this.NumPages=v;}
 public long GetDpSize(){return DpSize;} public void SetDpSize(long v){this.DpSize=v;}
 public Group[] GetGroups(){return Groups;} public void SetGroups(Group[] v){this.Groups=v;}
 public long GetTokenBudget(){return TokenBudget;} public void SetTokenBudget(long v){this.TokenBudget=v;}
 public long GetLongPrefillThreshold(){return LongPrefillThreshold;} public void SetLongPrefillThreshold(long v){this.LongPrefillThreshold=v;}
 public boolean GetChunkedPrefill(){return ChunkedPrefill;} public void SetChunkedPrefill(boolean v){this.ChunkedPrefill=v;}
 public Long GetTokenSafetyMargin(){return TokenSafetyMargin;} public void SetTokenSafetyMargin(Long v){this.TokenSafetyMargin=v;}
 public Policy GetPolicy(){return Policy;} public void SetPolicy(Policy v){this.Policy=v;}
 public boolean GetPrefixCaching(){return PrefixCaching;} public void SetPrefixCaching(boolean v){this.PrefixCaching=v;}
 public long GetSnapshotSlots(){return SnapshotSlots;} public void SetSnapshotSlots(long v){this.SnapshotSlots=v;}
 public boolean GetAsyncScheduling(){return AsyncScheduling;} public void SetAsyncScheduling(boolean v){this.AsyncScheduling=v;}
 public long[] GetReqBuckets(){return ReqBuckets;} public void SetReqBuckets(long[] v){this.ReqBuckets=v;}
 public long GetNumSpecTokens(){return NumSpecTokens;} public void SetNumSpecTokens(long v){this.NumSpecTokens=v;}
 public boolean GetUseEagle(){return UseEagle;} public void SetUseEagle(boolean v){this.UseEagle=v;}
 public boolean GetIncludeFinishedSet(){return IncludeFinishedSet;} public void SetIncludeFinishedSet(boolean v){this.IncludeFinishedSet=v;}
 public long GetDpAdmissionHold(){return DpAdmissionHold;} public void SetDpAdmissionHold(long v){this.DpAdmissionHold=v;}
 public boolean GetDecodeSnapshots(){return DecodeSnapshots;} public void SetDecodeSnapshots(boolean v){this.DecodeSnapshots=v;}
 public boolean GetSnapshotRouting(){return SnapshotRouting;} public void SetSnapshotRouting(boolean v){this.SnapshotRouting=v;}
}
