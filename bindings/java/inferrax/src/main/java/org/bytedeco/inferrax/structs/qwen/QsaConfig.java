package org.bytedeco.inferrax.structs.qwen;
/** Transpiled from Rust `src/qwen.rs` struct QsaConfig (full field-for-field transpilation). */
public final class QsaConfig {
 /** Rust field type: `usize`. */ public long NHeads;
 /** Rust field type: `usize`. */ public long HeadDim;
 /** Rust field type: `usize`. */ public long CompressRatio;
 /** Rust field type: `usize`. */ public long BlockTopk;
 public QsaConfig(){}
 public QsaConfig(long p0, long p1, long p2, long p3){
  this.NHeads=p0;
  this.HeadDim=p1;
  this.CompressRatio=p2;
  this.BlockTopk=p3;
 }
 public long GetNHeads(){return NHeads;} public void SetNHeads(long v){this.NHeads=v;}
 public long GetHeadDim(){return HeadDim;} public void SetHeadDim(long v){this.HeadDim=v;}
 public long GetCompressRatio(){return CompressRatio;} public void SetCompressRatio(long v){this.CompressRatio=v;}
 public long GetBlockTopk(){return BlockTopk;} public void SetBlockTopk(long v){this.BlockTopk=v;}
}
