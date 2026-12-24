package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct Tokens (full field-for-field transpilation). */
public final class Tokens {
 /** Rust field type: `&'a [i32]`. */ public Object Tokens;
 /** Rust field type: `usize`. */ public long Offset;
 public Tokens(){}
 public Tokens(Object p0, long p1){
  this.Tokens=p0;
  this.Offset=p1;
 }
 public Object GetTokens(){return Tokens;} public void SetTokens(Object v){this.Tokens=v;}
 public long GetOffset(){return Offset;} public void SetOffset(long v){this.Offset=v;}
}
