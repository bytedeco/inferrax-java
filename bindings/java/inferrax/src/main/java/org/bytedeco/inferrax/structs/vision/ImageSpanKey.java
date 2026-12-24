package org.bytedeco.inferrax.structs.vision;
/** Transpiled from Rust `src/vision.rs` struct ImageSpanKey (full field-for-field transpilation). */
public final class ImageSpanKey {
 /** Rust field type: `usize`. */ public long Start;
 /** Rust field type: `usize`. */ public long NTokens;
 /** Rust field type: `u64`. */ public long Hash;
 public ImageSpanKey(){}
 public ImageSpanKey(long p0, long p1, long p2){
  this.Start=p0;
  this.NTokens=p1;
  this.Hash=p2;
 }
 public long GetStart(){return Start;} public void SetStart(long v){this.Start=v;}
 public long GetNTokens(){return NTokens;} public void SetNTokens(long v){this.NTokens=v;}
 public long GetHash(){return Hash;} public void SetHash(long v){this.Hash=v;}
}
