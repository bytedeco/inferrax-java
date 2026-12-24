package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/hash.rs` struct KeyHasher (full field-for-field transpilation). */
public final class KeyHasher {
 /** Rust field type: `RandomState`. */ public Object A;
 /** Rust field type: `RandomState`. */ public Object B;
 public KeyHasher(){}
 public KeyHasher(Object p0, Object p1){
  this.A=p0;
  this.B=p1;
 }
 public Object GetA(){return A;} public void SetA(Object v){this.A=v;}
 public Object GetB(){return B;} public void SetB(Object v){this.B=v;}
}
