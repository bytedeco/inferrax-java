package org.bytedeco.inferrax.server;
import org.bytedeco.inferrax.linear.MemoryStats;
import org.bytedeco.inferrax.scheduler.DraftStats;
import org.bytedeco.inferrax.scheduler.PrefixCacheStats;
import org.bytedeco.inferrax.ui.CompletedReqView;
/** Transpiled from Rust `src/server.rs` struct LiveStats (full field-for-field transpilation). */
public final class LiveStats {
 /** Rust field type: `PrefixCacheStats`. */ public PrefixCacheStats Prefix;
 /** Rust field type: `DraftStats`. */ public DraftStats Draft;
 /** Rust field type: `usize`. */ public long ExpertResidentBytes;
 /** Rust field type: `usize`. */ public long ExpertHits;
 /** Rust field type: `usize`. */ public long ExpertMisses;
 /** Rust field type: `usize`. */ public long SharedCacheBytes;
 /** Rust field type: `crate::MemoryStats`. */ public MemoryStats Memory;
 /** Rust field type: `usize`. */ public long ActiveRequests;
 /** Rust field type: `u64`. */ public long TotalRequests;
 /** Rust field type: `Vec<InFlightTrack>`. */ public InFlightTrack[] InFlight;
 /** Rust field type: `VecDeque<CompletedReqView>`. */ public CompletedReqView[] Recent;
 public LiveStats(){}
 public LiveStats(PrefixCacheStats p0, DraftStats p1, long p2, long p3, long p4, long p5, MemoryStats p6, long p7, long p8, InFlightTrack[] p9, CompletedReqView[] p10){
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
 public PrefixCacheStats GetPrefix(){return Prefix;} public void SetPrefix(PrefixCacheStats v){this.Prefix=v;}
 public DraftStats GetDraft(){return Draft;} public void SetDraft(DraftStats v){this.Draft=v;}
 public long GetExpertResidentBytes(){return ExpertResidentBytes;} public void SetExpertResidentBytes(long v){this.ExpertResidentBytes=v;}
 public long GetExpertHits(){return ExpertHits;} public void SetExpertHits(long v){this.ExpertHits=v;}
 public long GetExpertMisses(){return ExpertMisses;} public void SetExpertMisses(long v){this.ExpertMisses=v;}
 public long GetSharedCacheBytes(){return SharedCacheBytes;} public void SetSharedCacheBytes(long v){this.SharedCacheBytes=v;}
 public MemoryStats GetMemory(){return Memory;} public void SetMemory(MemoryStats v){this.Memory=v;}
 public long GetActiveRequests(){return ActiveRequests;} public void SetActiveRequests(long v){this.ActiveRequests=v;}
 public long GetTotalRequests(){return TotalRequests;} public void SetTotalRequests(long v){this.TotalRequests=v;}
 public InFlightTrack[] GetInFlight(){return InFlight;} public void SetInFlight(InFlightTrack[] v){this.InFlight=v;}
 public CompletedReqView[] GetRecent(){return Recent;} public void SetRecent(CompletedReqView[] v){this.Recent=v;}
}
