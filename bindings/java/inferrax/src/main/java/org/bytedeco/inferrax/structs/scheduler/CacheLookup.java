package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct CacheLookup (full field-for-field transpilation). */
public final class CacheLookup {
 /** Rust field type: `usize`. */ public long CachedTokens;
 /** Rust field type: `usize`. */ public long MissLcp;
 /** Rust field type: `usize`. */ public long MissCachedLen;
 public CacheLookup(){}
 public CacheLookup(long p0, long p1, long p2){
  this.CachedTokens=p0;
  this.MissLcp=p1;
  this.MissCachedLen=p2;
 }
 public long GetCachedTokens(){return CachedTokens;} public void SetCachedTokens(long v){this.CachedTokens=v;}
 public long GetMissLcp(){return MissLcp;} public void SetMissLcp(long v){this.MissLcp=v;}
 public long GetMissCachedLen(){return MissCachedLen;} public void SetMissCachedLen(long v){this.MissCachedLen=v;}
}
