package org.bytedeco.inferrax.qwen4.prefill;
import org.bytedeco.inferrax.linear.prefill.PrefillMoeTile;
/** Transpiled from Rust `src/qwen4/prefill.rs` struct WaveBuf (full field-for-field transpilation). */
public final class WaveBuf {
 /** Rust field type: `Vec<PrefillMoeTile>`. */ public PrefillMoeTile[] Tiles;
 /** Rust field type: `Vec<u32>`. */ public int[] SortedTok;
 /** Rust field type: `Vec<f32>`. */ public float[] SortedWt;
 public WaveBuf(){}
 public WaveBuf(PrefillMoeTile[] p0, int[] p1, float[] p2){
  this.Tiles=p0;
  this.SortedTok=p1;
  this.SortedWt=p2;
 }
 public PrefillMoeTile[] GetTiles(){return Tiles;} public void SetTiles(PrefillMoeTile[] v){this.Tiles=v;}
 public int[] GetSortedTok(){return SortedTok;} public void SetSortedTok(int[] v){this.SortedTok=v;}
 public float[] GetSortedWt(){return SortedWt;} public void SetSortedWt(float[] v){this.SortedWt=v;}
}
