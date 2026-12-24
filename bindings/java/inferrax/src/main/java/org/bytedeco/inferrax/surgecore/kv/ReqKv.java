package org.bytedeco.inferrax.surgecore.kv;
import java.math.BigInteger;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct ReqKv (full field-for-field transpilation). */
public final class ReqKv {
 /** Rust field type: `Vec<Vec<u32>>`. */ public int[][] Pages;
 /** Rust field type: `Vec<Option<i64>>`. */ public Long[] Cached;
 /** Rust field type: `Vec<PageKey>`. */ public java.math.BigInteger[] Keys;
 /** Rust field type: `u128`. */ public java.math.BigInteger Extra;
 public ReqKv(){}
 public ReqKv(int[][] p0, Long[] p1, java.math.BigInteger[] p2, java.math.BigInteger p3){
  this.Pages=p0;
  this.Cached=p1;
  this.Keys=p2;
  this.Extra=p3;
 }
 public int[][] GetPages(){return Pages;} public void SetPages(int[][] v){this.Pages=v;}
 public Long[] GetCached(){return Cached;} public void SetCached(Long[] v){this.Cached=v;}
 public java.math.BigInteger[] GetKeys(){return Keys;} public void SetKeys(java.math.BigInteger[] v){this.Keys=v;}
 public java.math.BigInteger GetExtra(){return Extra;} public void SetExtra(java.math.BigInteger v){this.Extra=v;}
}
