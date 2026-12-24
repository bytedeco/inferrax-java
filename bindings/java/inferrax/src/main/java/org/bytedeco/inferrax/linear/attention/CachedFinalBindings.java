package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/linear/attention.rs` struct CachedFinalBindings (full field-for-field transpilation). */
public final class CachedFinalBindings {
 /** Rust field type: `NativeProjection`. */ public NativeProjection Down;
 /** Rust field type: `NativeProjection`. */ public NativeProjection Up;
 /** Rust field type: `*mut c_void`. */ public long NormBuf;
 /** Rust field type: `Option<NativeProjection>`. */ public NativeProjection LmHead;
 /** Rust field type: `usize`. */ public long Channels;
 /** Rust field type: `usize`. */ public long Width;
 public CachedFinalBindings(){}
 public CachedFinalBindings(NativeProjection p0, NativeProjection p1, long p2, NativeProjection p3, long p4, long p5){
  this.Down=p0;
  this.Up=p1;
  this.NormBuf=p2;
  this.LmHead=p3;
  this.Channels=p4;
  this.Width=p5;
 }
 public NativeProjection GetDown(){return Down;} public void SetDown(NativeProjection v){this.Down=v;}
 public NativeProjection GetUp(){return Up;} public void SetUp(NativeProjection v){this.Up=v;}
 public long GetNormBuf(){return NormBuf;} public void SetNormBuf(long v){this.NormBuf=v;}
 public NativeProjection GetLmHead(){return LmHead;} public void SetLmHead(NativeProjection v){this.LmHead=v;}
 public long GetChannels(){return Channels;} public void SetChannels(long v){this.Channels=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
}
