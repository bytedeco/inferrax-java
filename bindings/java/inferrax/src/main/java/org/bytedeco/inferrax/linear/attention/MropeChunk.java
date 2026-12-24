package org.bytedeco.inferrax.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct MropeChunk (full field-for-field transpilation). */
public final class MropeChunk {
 /** Rust field type: `&'a [u32]`. */ public int[] Pos;
 /** Rust field type: `Option<&'a [u32]>`. */ public int[] QsaBlkPos;
 /** Rust field type: `[u64; 2]`. */ public long[] AxisBits;
 public MropeChunk(){}
 public MropeChunk(int[] p0, int[] p1, long[] p2){
  this.Pos=p0;
  this.QsaBlkPos=p1;
  this.AxisBits=p2;
 }
 public int[] GetPos(){return Pos;} public void SetPos(int[] v){this.Pos=v;}
 public int[] GetQsaBlkPos(){return QsaBlkPos;} public void SetQsaBlkPos(int[] v){this.QsaBlkPos=v;}
 public long[] GetAxisBits(){return AxisBits;} public void SetAxisBits(long[] v){this.AxisBits=v;}
}
