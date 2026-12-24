package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct PrefixCacheStats (full field-for-field transpilation). */
public final class PrefixCacheStats {
 /** Rust field type: `usize`. */ public long Capacity;
 /** Rust field type: `usize`. */ public long Entries;
 /** Rust field type: `usize`. */ public long Hits;
 /** Rust field type: `usize`. */ public long Misses;
 /** Rust field type: `usize`. */ public long CachedTokensRead;
 public PrefixCacheStats(){}
 public PrefixCacheStats(long p0, long p1, long p2, long p3, long p4){
  this.Capacity=p0;
  this.Entries=p1;
  this.Hits=p2;
  this.Misses=p3;
  this.CachedTokensRead=p4;
 }
 public long GetCapacity(){return Capacity;} public void SetCapacity(long v){this.Capacity=v;}
 public long GetEntries(){return Entries;} public void SetEntries(long v){this.Entries=v;}
 public long GetHits(){return Hits;} public void SetHits(long v){this.Hits=v;}
 public long GetMisses(){return Misses;} public void SetMisses(long v){this.Misses=v;}
 public long GetCachedTokensRead(){return CachedTokensRead;} public void SetCachedTokensRead(long v){this.CachedTokensRead=v;}
}
