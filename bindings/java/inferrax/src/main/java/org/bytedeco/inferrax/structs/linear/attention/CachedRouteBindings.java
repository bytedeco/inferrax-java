package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct CachedRouteBindings (full field-for-field transpilation). */
public final class CachedRouteBindings {
 /** Rust field type: `[NativeProjection; 5]`. */ public Object[] Attention;
 /** Rust field type: `[NativeProjection; 8]`. */ public Object[] Mixers;
 /** Rust field type: `[*mut c_void; 2]`. */ public long[] NormBufs;
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `usize`. */ public long Channels;
 /** Rust field type: `usize`. */ public long Experts;
 /** Rust field type: `Option<(usize, bool)>`. */ public Object Selector;
 public CachedRouteBindings(){}
 public CachedRouteBindings(Object[] p0, Object[] p1, long[] p2, long p3, long p4, long p5, Object p6){
  this.Attention=p0;
  this.Mixers=p1;
  this.NormBufs=p2;
  this.Width=p3;
  this.Channels=p4;
  this.Experts=p5;
  this.Selector=p6;
 }
 public Object[] GetAttention(){return Attention;} public void SetAttention(Object[] v){this.Attention=v;}
 public Object[] GetMixers(){return Mixers;} public void SetMixers(Object[] v){this.Mixers=v;}
 public long[] GetNormBufs(){return NormBufs;} public void SetNormBufs(long[] v){this.NormBufs=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public long GetChannels(){return Channels;} public void SetChannels(long v){this.Channels=v;}
 public long GetExperts(){return Experts;} public void SetExperts(long v){this.Experts=v;}
 public Object GetSelector(){return Selector;} public void SetSelector(Object v){this.Selector=v;}
}
