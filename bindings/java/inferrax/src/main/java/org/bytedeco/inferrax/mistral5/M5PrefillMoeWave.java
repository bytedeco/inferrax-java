package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.prefill.PrefillMoeTile;
/** Transpiled from Rust `src/mistral5.rs` struct M5PrefillMoeWave (full field-for-field transpilation). */
public final class M5PrefillMoeWave {
 /** Rust field type: `*const PrefillMoeTile`. */ public long Tiles;
 /** Rust field type: `u32`. */ public int NumTiles;
 /** Rust field type: `u32`. */ public int TotalSlots;
 /** Rust field type: `u32`. */ public int MaxLen;
 /** Rust field type: `u32`. */ public int Pad;
 /** Rust field type: `*const u32`. */ public long SortedTok;
 /** Rust field type: `*const f32`. */ public long SortedWt;
 public M5PrefillMoeWave(){}
 public M5PrefillMoeWave(long p0, int p1, int p2, int p3, int p4, long p5, long p6){
  this.Tiles=p0;
  this.NumTiles=p1;
  this.TotalSlots=p2;
  this.MaxLen=p3;
  this.Pad=p4;
  this.SortedTok=p5;
  this.SortedWt=p6;
 }
 public long GetTiles(){return Tiles;} public void SetTiles(long v){this.Tiles=v;}
 public int GetNumTiles(){return NumTiles;} public void SetNumTiles(int v){this.NumTiles=v;}
 public int GetTotalSlots(){return TotalSlots;} public void SetTotalSlots(int v){this.TotalSlots=v;}
 public int GetMaxLen(){return MaxLen;} public void SetMaxLen(int v){this.MaxLen=v;}
 public int GetPad(){return Pad;} public void SetPad(int v){this.Pad=v;}
 public long GetSortedTok(){return SortedTok;} public void SetSortedTok(long v){this.SortedTok=v;}
 public long GetSortedWt(){return SortedWt;} public void SetSortedWt(long v){this.SortedWt=v;}
}
