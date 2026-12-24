package org.bytedeco.inferrax.ui;
/** Transpiled from Rust `src/ui.rs` struct DashboardSample (full field-for-field transpilation). */
public final class DashboardSample {
 /** Rust field type: `usize`. */ public long ActiveRequests;
 /** Rust field type: `u64`. */ public long TotalRequests;
 /** Rust field type: `u64`. */ public long TotalTokensGenerated;
 /** Rust field type: `usize`. */ public long PrefixCapacity;
 /** Rust field type: `usize`. */ public long PrefixEntries;
 /** Rust field type: `usize`. */ public long PrefixHits;
 /** Rust field type: `usize`. */ public long PrefixMisses;
 /** Rust field type: `usize`. */ public long PrefixCachedTokens;
 /** Rust field type: `usize`. */ public long DraftVerified;
 /** Rust field type: `usize`. */ public long DraftAccepted;
 /** Rust field type: `usize`. */ public long DraftReplayed;
 /** Rust field type: `usize`. */ public long ExpertResidentBytes;
 /** Rust field type: `usize`. */ public long ExpertHits;
 /** Rust field type: `usize`. */ public long ExpertMisses;
 /** Rust field type: `usize`. */ public long SharedCacheBytes;
 /** Rust field type: `u64`. */ public long PhysFootprintBytes;
 /** Rust field type: `u64`. */ public long PhysFootprintPeakBytes;
 /** Rust field type: `u64`. */ public long MetalAllocatedBytes;
 /** Rust field type: `Vec<LiveReqView>`. */ public LiveReqView[] InFlight;
 /** Rust field type: `Vec<CompletedReqView>`. */ public CompletedReqView[] Recent;
 public DashboardSample(){}
 public DashboardSample(long p0, long p1, long p2, long p3, long p4, long p5, long p6, long p7, long p8, long p9, long p10, long p11, long p12, long p13, long p14, long p15, long p16, long p17, LiveReqView[] p18, CompletedReqView[] p19){
  this.ActiveRequests=p0;
  this.TotalRequests=p1;
  this.TotalTokensGenerated=p2;
  this.PrefixCapacity=p3;
  this.PrefixEntries=p4;
  this.PrefixHits=p5;
  this.PrefixMisses=p6;
  this.PrefixCachedTokens=p7;
  this.DraftVerified=p8;
  this.DraftAccepted=p9;
  this.DraftReplayed=p10;
  this.ExpertResidentBytes=p11;
  this.ExpertHits=p12;
  this.ExpertMisses=p13;
  this.SharedCacheBytes=p14;
  this.PhysFootprintBytes=p15;
  this.PhysFootprintPeakBytes=p16;
  this.MetalAllocatedBytes=p17;
  this.InFlight=p18;
  this.Recent=p19;
 }
 public long GetActiveRequests(){return ActiveRequests;} public void SetActiveRequests(long v){this.ActiveRequests=v;}
 public long GetTotalRequests(){return TotalRequests;} public void SetTotalRequests(long v){this.TotalRequests=v;}
 public long GetTotalTokensGenerated(){return TotalTokensGenerated;} public void SetTotalTokensGenerated(long v){this.TotalTokensGenerated=v;}
 public long GetPrefixCapacity(){return PrefixCapacity;} public void SetPrefixCapacity(long v){this.PrefixCapacity=v;}
 public long GetPrefixEntries(){return PrefixEntries;} public void SetPrefixEntries(long v){this.PrefixEntries=v;}
 public long GetPrefixHits(){return PrefixHits;} public void SetPrefixHits(long v){this.PrefixHits=v;}
 public long GetPrefixMisses(){return PrefixMisses;} public void SetPrefixMisses(long v){this.PrefixMisses=v;}
 public long GetPrefixCachedTokens(){return PrefixCachedTokens;} public void SetPrefixCachedTokens(long v){this.PrefixCachedTokens=v;}
 public long GetDraftVerified(){return DraftVerified;} public void SetDraftVerified(long v){this.DraftVerified=v;}
 public long GetDraftAccepted(){return DraftAccepted;} public void SetDraftAccepted(long v){this.DraftAccepted=v;}
 public long GetDraftReplayed(){return DraftReplayed;} public void SetDraftReplayed(long v){this.DraftReplayed=v;}
 public long GetExpertResidentBytes(){return ExpertResidentBytes;} public void SetExpertResidentBytes(long v){this.ExpertResidentBytes=v;}
 public long GetExpertHits(){return ExpertHits;} public void SetExpertHits(long v){this.ExpertHits=v;}
 public long GetExpertMisses(){return ExpertMisses;} public void SetExpertMisses(long v){this.ExpertMisses=v;}
 public long GetSharedCacheBytes(){return SharedCacheBytes;} public void SetSharedCacheBytes(long v){this.SharedCacheBytes=v;}
 public long GetPhysFootprintBytes(){return PhysFootprintBytes;} public void SetPhysFootprintBytes(long v){this.PhysFootprintBytes=v;}
 public long GetPhysFootprintPeakBytes(){return PhysFootprintPeakBytes;} public void SetPhysFootprintPeakBytes(long v){this.PhysFootprintPeakBytes=v;}
 public long GetMetalAllocatedBytes(){return MetalAllocatedBytes;} public void SetMetalAllocatedBytes(long v){this.MetalAllocatedBytes=v;}
 public LiveReqView[] GetInFlight(){return InFlight;} public void SetInFlight(LiveReqView[] v){this.InFlight=v;}
 public CompletedReqView[] GetRecent(){return Recent;} public void SetRecent(CompletedReqView[] v){this.Recent=v;}
}
