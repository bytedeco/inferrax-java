package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct CachedPleBindings (full field-for-field transpilation). */
public final class CachedPleBindings {
 /** Rust field type: `NativeProjection`. */ public Object KeyProj;
 /** Rust field type: `NativeProjection`. */ public Object ValueProj;
 /** Rust field type: `*mut c_void`. */ public long NormKeyBuf;
 /** Rust field type: `*mut c_void`. */ public long NormQueryBuf;
 /** Rust field type: `*mut c_void`. */ public long NormConvBuf;
 /** Rust field type: `*mut c_void`. */ public long ConvWBuf;
 public CachedPleBindings(){}
 public CachedPleBindings(Object p0, Object p1, long p2, long p3, long p4, long p5){
  this.KeyProj=p0;
  this.ValueProj=p1;
  this.NormKeyBuf=p2;
  this.NormQueryBuf=p3;
  this.NormConvBuf=p4;
  this.ConvWBuf=p5;
 }
 public Object GetKeyProj(){return KeyProj;} public void SetKeyProj(Object v){this.KeyProj=v;}
 public Object GetValueProj(){return ValueProj;} public void SetValueProj(Object v){this.ValueProj=v;}
 public long GetNormKeyBuf(){return NormKeyBuf;} public void SetNormKeyBuf(long v){this.NormKeyBuf=v;}
 public long GetNormQueryBuf(){return NormQueryBuf;} public void SetNormQueryBuf(long v){this.NormQueryBuf=v;}
 public long GetNormConvBuf(){return NormConvBuf;} public void SetNormConvBuf(long v){this.NormConvBuf=v;}
 public long GetConvWBuf(){return ConvWBuf;} public void SetConvWBuf(long v){this.ConvWBuf=v;}
}
