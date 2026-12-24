package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct MropeChunk (full field-for-field transpilation). */
public final class MropeChunk {
 /** Rust field type: `&'a [u32]`. */ public Object Pos;
 /** Rust field type: `Option<&'a [u32]>`. */ public Object QsaBlkPos;
 /** Rust field type: `[u64; 2]`. */ public long[] AxisBits;
 public MropeChunk(){}
 public MropeChunk(Object p0, Object p1, long[] p2){
  this.Pos=p0;
  this.QsaBlkPos=p1;
  this.AxisBits=p2;
 }
 public Object GetPos(){return Pos;} public void SetPos(Object v){this.Pos=v;}
 public Object GetQsaBlkPos(){return QsaBlkPos;} public void SetQsaBlkPos(Object v){this.QsaBlkPos=v;}
 public long[] GetAxisBits(){return AxisBits;} public void SetAxisBits(long[] v){this.AxisBits=v;}
}
