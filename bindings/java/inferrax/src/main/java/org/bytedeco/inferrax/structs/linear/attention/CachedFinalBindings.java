package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct CachedFinalBindings (full field-for-field transpilation). */
public final class CachedFinalBindings {
 /** Rust field type: `NativeProjection`. */ public Object Down;
 /** Rust field type: `NativeProjection`. */ public Object Up;
 /** Rust field type: `*mut c_void`. */ public long NormBuf;
 /** Rust field type: `Option<NativeProjection>`. */ public Object LmHead;
 /** Rust field type: `usize`. */ public long Channels;
 /** Rust field type: `usize`. */ public long Width;
 public CachedFinalBindings(){}
 public CachedFinalBindings(Object p0, Object p1, long p2, Object p3, long p4, long p5){
  this.Down=p0;
  this.Up=p1;
  this.NormBuf=p2;
  this.LmHead=p3;
  this.Channels=p4;
  this.Width=p5;
 }
 public Object GetDown(){return Down;} public void SetDown(Object v){this.Down=v;}
 public Object GetUp(){return Up;} public void SetUp(Object v){this.Up=v;}
 public long GetNormBuf(){return NormBuf;} public void SetNormBuf(long v){this.NormBuf=v;}
 public Object GetLmHead(){return LmHead;} public void SetLmHead(Object v){this.LmHead=v;}
 public long GetChannels(){return Channels;} public void SetChannels(long v){this.Channels=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
}
