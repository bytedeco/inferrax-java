package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.prefill.PrefillMoeTile;
/** Transpiled from Rust `src/mistral5.rs` struct WaveBuf (full field-for-field transpilation). */
public final class WaveBuf {
 /** Rust field type: `Vec<PrefillMoeTile>`. */ public PrefillMoeTile[] Tiles;
 /** Rust field type: `Vec<u32>`. */ public int[] SortedTok;
 /** Rust field type: `Vec<f32>`. */ public float[] SortedWt;
 /** Rust field type: `u32`. */ public int MaxLen;
 public WaveBuf(){}
 public WaveBuf(PrefillMoeTile[] p0, int[] p1, float[] p2, int p3){
  this.Tiles=p0;
  this.SortedTok=p1;
  this.SortedWt=p2;
  this.MaxLen=p3;
 }
 public PrefillMoeTile[] GetTiles(){return Tiles;} public void SetTiles(PrefillMoeTile[] v){this.Tiles=v;}
 public int[] GetSortedTok(){return SortedTok;} public void SetSortedTok(int[] v){this.SortedTok=v;}
 public float[] GetSortedWt(){return SortedWt;} public void SetSortedWt(float[] v){this.SortedWt=v;}
 public int GetMaxLen(){return MaxLen;} public void SetMaxLen(int v){this.MaxLen=v;}
}
