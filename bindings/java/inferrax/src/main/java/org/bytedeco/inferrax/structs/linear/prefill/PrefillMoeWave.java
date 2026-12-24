package org.bytedeco.inferrax.structs.linear.prefill;
/** Transpiled from Rust `src/linear/prefill.rs` struct PrefillMoeWave (full field-for-field transpilation). */
public final class PrefillMoeWave {
 /** Rust field type: `*const PrefillMoeTile`. */ public long Tiles;
 /** Rust field type: `u32`. */ public int NumTiles;
 /** Rust field type: `u32`. */ public int TotalSlots;
 /** Rust field type: `*const u32`. */ public long SortedTok;
 /** Rust field type: `*const f32`. */ public long SortedWt;
 /** Rust field type: `*const u32`. */ public long TokSlots;
 /** Rust field type: `*const u64`. */ public long ExpertAddrs;
 /** Rust field type: `*const *mut c_void`. */ public long Slabs;
 /** Rust field type: `usize`. */ public long SlabCount;
 public PrefillMoeWave(){}
 public PrefillMoeWave(long p0, int p1, int p2, long p3, long p4, long p5, long p6, long p7, long p8){
  this.Tiles=p0;
  this.NumTiles=p1;
  this.TotalSlots=p2;
  this.SortedTok=p3;
  this.SortedWt=p4;
  this.TokSlots=p5;
  this.ExpertAddrs=p6;
  this.Slabs=p7;
  this.SlabCount=p8;
 }
 public long GetTiles(){return Tiles;} public void SetTiles(long v){this.Tiles=v;}
 public int GetNumTiles(){return NumTiles;} public void SetNumTiles(int v){this.NumTiles=v;}
 public int GetTotalSlots(){return TotalSlots;} public void SetTotalSlots(int v){this.TotalSlots=v;}
 public long GetSortedTok(){return SortedTok;} public void SetSortedTok(long v){this.SortedTok=v;}
 public long GetSortedWt(){return SortedWt;} public void SetSortedWt(long v){this.SortedWt=v;}
 public long GetTokSlots(){return TokSlots;} public void SetTokSlots(long v){this.TokSlots=v;}
 public long GetExpertAddrs(){return ExpertAddrs;} public void SetExpertAddrs(long v){this.ExpertAddrs=v;}
 public long GetSlabs(){return Slabs;} public void SetSlabs(long v){this.Slabs=v;}
 public long GetSlabCount(){return SlabCount;} public void SetSlabCount(long v){this.SlabCount=v;}
}
