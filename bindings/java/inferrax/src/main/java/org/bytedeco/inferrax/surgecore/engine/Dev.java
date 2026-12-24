package org.bytedeco.inferrax.surgecore.engine;
import org.bytedeco.inferrax.surgecore.kv.Tokens;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct Dev (full field-for-field transpilation). */
public final class Dev {
 /** Rust field type: `Vec<i32>`. */ public int[] Tokens;
 /** Rust field type: `Vec<i32>`. */ public int[] Drafts;
 /** Rust field type: `i64`. */ public long LastRej;
 public Dev(){}
 public Dev(int[] p0, int[] p1, long p2){
  this.Tokens=p0;
  this.Drafts=p1;
  this.LastRej=p2;
 }
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
 public int[] GetDrafts(){return Drafts;} public void SetDrafts(int[] v){this.Drafts=v;}
 public long GetLastRej(){return LastRej;} public void SetLastRej(long v){this.LastRej=v;}
}
