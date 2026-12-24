package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct WaveBuf (full field-for-field transpilation). */
public final class WaveBuf {
 /** Rust field type: `Vec<PrefillMoeTile>`. */ public Object[] Tiles;
 /** Rust field type: `Vec<u32>`. */ public int[] SortedTok;
 /** Rust field type: `Vec<f32>`. */ public float[] SortedWt;
 /** Rust field type: `u32`. */ public int MaxLen;
 public WaveBuf(){}
 public WaveBuf(Object[] p0, int[] p1, float[] p2, int p3){
  this.Tiles=p0;
  this.SortedTok=p1;
  this.SortedWt=p2;
  this.MaxLen=p3;
 }
 public Object[] GetTiles(){return Tiles;} public void SetTiles(Object[] v){this.Tiles=v;}
 public int[] GetSortedTok(){return SortedTok;} public void SetSortedTok(int[] v){this.SortedTok=v;}
 public float[] GetSortedWt(){return SortedWt;} public void SetSortedWt(float[] v){this.SortedWt=v;}
 public int GetMaxLen(){return MaxLen;} public void SetMaxLen(int v){this.MaxLen=v;}
}
