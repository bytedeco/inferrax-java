package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct M5PrefillMoeDesc (full field-for-field transpilation). */
public final class M5PrefillMoeDesc {
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `u32`. */ public int Pad;
 /** Rust field type: `*const u32`. */ public long TokSlots;
 /** Rust field type: `*const u64`. */ public long ExpertAddrs;
 /** Rust field type: `*const *mut c_void`. */ public long Slabs;
 /** Rust field type: `usize`. */ public long SlabCount;
 /** Rust field type: `*const M5PrefillMoeWave`. */ public long Waves;
 /** Rust field type: `usize`. */ public long NumWaves;
 public M5PrefillMoeDesc(){}
 public M5PrefillMoeDesc(int p0, int p1, long p2, long p3, long p4, long p5, long p6, long p7){
  this.Flags=p0;
  this.Pad=p1;
  this.TokSlots=p2;
  this.ExpertAddrs=p3;
  this.Slabs=p4;
  this.SlabCount=p5;
  this.Waves=p6;
  this.NumWaves=p7;
 }
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public int GetPad(){return Pad;} public void SetPad(int v){this.Pad=v;}
 public long GetTokSlots(){return TokSlots;} public void SetTokSlots(long v){this.TokSlots=v;}
 public long GetExpertAddrs(){return ExpertAddrs;} public void SetExpertAddrs(long v){this.ExpertAddrs=v;}
 public long GetSlabs(){return Slabs;} public void SetSlabs(long v){this.Slabs=v;}
 public long GetSlabCount(){return SlabCount;} public void SetSlabCount(long v){this.SlabCount=v;}
 public long GetWaves(){return Waves;} public void SetWaves(long v){this.Waves=v;}
 public long GetNumWaves(){return NumWaves;} public void SetNumWaves(long v){this.NumWaves=v;}
}
