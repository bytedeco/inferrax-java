package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` struct ExpertStats (full field-for-field transpilation). */
public final class ExpertStats {
 /** Rust field type: `usize`. */ public long Hits;
 /** Rust field type: `usize`. */ public long Misses;
 /** Rust field type: `usize`. */ public long BytesRead;
 /** Rust field type: `usize`. */ public long Evictions;
 /** Rust field type: `usize`. */ public long ResidentBytes;
 public ExpertStats(){}
 public ExpertStats(long p0, long p1, long p2, long p3, long p4){
  this.Hits=p0;
  this.Misses=p1;
  this.BytesRead=p2;
  this.Evictions=p3;
  this.ResidentBytes=p4;
 }
 public long GetHits(){return Hits;} public void SetHits(long v){this.Hits=v;}
 public long GetMisses(){return Misses;} public void SetMisses(long v){this.Misses=v;}
 public long GetBytesRead(){return BytesRead;} public void SetBytesRead(long v){this.BytesRead=v;}
 public long GetEvictions(){return Evictions;} public void SetEvictions(long v){this.Evictions=v;}
 public long GetResidentBytes(){return ResidentBytes;} public void SetResidentBytes(long v){this.ResidentBytes=v;}
}
