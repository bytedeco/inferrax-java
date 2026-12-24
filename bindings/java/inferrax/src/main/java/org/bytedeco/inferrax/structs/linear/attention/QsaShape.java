package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct QsaShape (full field-for-field transpilation). */
public final class QsaShape {
 /** Rust field type: `u32`. */ public int NHeads;
 /** Rust field type: `u32`. */ public int HeadDim;
 /** Rust field type: `u32`. */ public int CompressRatio;
 /** Rust field type: `u32`. */ public int BlockTopk;
 public QsaShape(){}
 public QsaShape(int p0, int p1, int p2, int p3){
  this.NHeads=p0;
  this.HeadDim=p1;
  this.CompressRatio=p2;
  this.BlockTopk=p3;
 }
 public int GetNHeads(){return NHeads;} public void SetNHeads(int v){this.NHeads=v;}
 public int GetHeadDim(){return HeadDim;} public void SetHeadDim(int v){this.HeadDim=v;}
 public int GetCompressRatio(){return CompressRatio;} public void SetCompressRatio(int v){this.CompressRatio=v;}
 public int GetBlockTopk(){return BlockTopk;} public void SetBlockTopk(int v){this.BlockTopk=v;}
}
