package org.bytedeco.inferrax.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/hash.rs` struct KeyHasher (full field-for-field transpilation). */
public final class KeyHasher {
 /** Rust field type: `RandomState`. */ public long A;
 /** Rust field type: `RandomState`. */ public long B;
 public KeyHasher(){}
 public KeyHasher(long p0, long p1){
  this.A=p0;
  this.B=p1;
 }
 public long GetA(){return A;} public void SetA(long v){this.A=v;}
 public long GetB(){return B;} public void SetB(long v){this.B=v;}
}
