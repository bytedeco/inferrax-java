package org.bytedeco.inferrax.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct Tokens (full field-for-field transpilation). */
public final class Tokens {
 /** Rust field type: `&'a [i32]`. */ public int[] Tokens;
 /** Rust field type: `usize`. */ public long Offset;
 public Tokens(){}
 public Tokens(int[] p0, long p1){
  this.Tokens=p0;
  this.Offset=p1;
 }
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
 public long GetOffset(){return Offset;} public void SetOffset(long v){this.Offset=v;}
}
