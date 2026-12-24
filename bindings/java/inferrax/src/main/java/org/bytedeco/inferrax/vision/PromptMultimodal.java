package org.bytedeco.inferrax.vision;
/** Transpiled from Rust `src/vision.rs` struct PromptMultimodal (full field-for-field transpilation). */
public final class PromptMultimodal {
 /** Rust field type: `Vec<ImageSpan>`. */ public ImageSpan[] Spans;
 /** Rust field type: `Vec<[u32; 3]>`. */ public int[][] MropePositions;
 /** Rust field type: `i32`. */ public int RopeDelta;
 /** Rust field type: `[u64; 2]`. */ public long[] AxisBits;
 public PromptMultimodal(){}
 public PromptMultimodal(ImageSpan[] p0, int[][] p1, int p2, long[] p3){
  this.Spans=p0;
  this.MropePositions=p1;
  this.RopeDelta=p2;
  this.AxisBits=p3;
 }
 public ImageSpan[] GetSpans(){return Spans;} public void SetSpans(ImageSpan[] v){this.Spans=v;}
 public int[][] GetMropePositions(){return MropePositions;} public void SetMropePositions(int[][] v){this.MropePositions=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
 public long[] GetAxisBits(){return AxisBits;} public void SetAxisBits(long[] v){this.AxisBits=v;}
}
