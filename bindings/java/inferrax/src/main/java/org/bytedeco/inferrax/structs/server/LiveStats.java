package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct LiveStats (full field-for-field transpilation). */
public final class LiveStats {
 /** Rust field type: `PrefixCacheStats`. */ public Object Prefix;
 /** Rust field type: `DraftStats`. */ public Object Draft;
 /** Rust field type: `usize`. */ public long ExpertResidentBytes;
 /** Rust field type: `usize`. */ public long ExpertHits;
 /** Rust field type: `usize`. */ public long ExpertMisses;
 /** Rust field type: `usize`. */ public long SharedCacheBytes;
 /** Rust field type: `crate::MemoryStats`. */ public Object Memory;
 /** Rust field type: `usize`. */ public long ActiveRequests;
 /** Rust field type: `u64`. */ public long TotalRequests;
 /** Rust field type: `Vec<InFlightTrack>`. */ public Object[] InFlight;
 /** Rust field type: `VecDeque<CompletedReqView>`. */ public Object[] Recent;
 public LiveStats(){}
 public LiveStats(Object p0, Object p1, long p2, long p3, long p4, long p5, Object p6, long p7, long p8, Object[] p9, Object[] p10){
  this.Prefix=p0;
  this.Draft=p1;
  this.ExpertResidentBytes=p2;
  this.ExpertHits=p3;
  this.ExpertMisses=p4;
  this.SharedCacheBytes=p5;
  this.Memory=p6;
  this.ActiveRequests=p7;
  this.TotalRequests=p8;
  this.InFlight=p9;
  this.Recent=p10;
 }
 public Object GetPrefix(){return Prefix;} public void SetPrefix(Object v){this.Prefix=v;}
 public Object GetDraft(){return Draft;} public void SetDraft(Object v){this.Draft=v;}
 public long GetExpertResidentBytes(){return ExpertResidentBytes;} public void SetExpertResidentBytes(long v){this.ExpertResidentBytes=v;}
 public long GetExpertHits(){return ExpertHits;} public void SetExpertHits(long v){this.ExpertHits=v;}
 public long GetExpertMisses(){return ExpertMisses;} public void SetExpertMisses(long v){this.ExpertMisses=v;}
 public long GetSharedCacheBytes(){return SharedCacheBytes;} public void SetSharedCacheBytes(long v){this.SharedCacheBytes=v;}
 public Object GetMemory(){return Memory;} public void SetMemory(Object v){this.Memory=v;}
 public long GetActiveRequests(){return ActiveRequests;} public void SetActiveRequests(long v){this.ActiveRequests=v;}
 public long GetTotalRequests(){return TotalRequests;} public void SetTotalRequests(long v){this.TotalRequests=v;}
 public Object[] GetInFlight(){return InFlight;} public void SetInFlight(Object[] v){this.InFlight=v;}
 public Object[] GetRecent(){return Recent;} public void SetRecent(Object[] v){this.Recent=v;}
}
