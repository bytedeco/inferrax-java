package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct ReqKv (full field-for-field transpilation). */
public final class ReqKv {
 /** Rust field type: `Vec<Vec<u32>>`. */ public int[][] Pages;
 /** Rust field type: `Vec<Option<i64>>`. */ public Long[] Cached;
 /** Rust field type: `Vec<PageKey>`. */ public Object[] Keys;
 /** Rust field type: `u128`. */ public java.math.BigInteger Extra;
 public ReqKv(){}
 public ReqKv(int[][] p0, Long[] p1, Object[] p2, java.math.BigInteger p3){
  this.Pages=p0;
  this.Cached=p1;
  this.Keys=p2;
  this.Extra=p3;
 }
 public int[][] GetPages(){return Pages;} public void SetPages(int[][] v){this.Pages=v;}
 public Long[] GetCached(){return Cached;} public void SetCached(Long[] v){this.Cached=v;}
 public Object[] GetKeys(){return Keys;} public void SetKeys(Object[] v){this.Keys=v;}
 public java.math.BigInteger GetExtra(){return Extra;} public void SetExtra(java.math.BigInteger v){this.Extra=v;}
}
