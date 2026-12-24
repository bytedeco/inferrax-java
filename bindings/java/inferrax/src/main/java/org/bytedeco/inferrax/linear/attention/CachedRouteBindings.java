package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.mistral5.Attention;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/linear/attention.rs` struct CachedRouteBindings (full field-for-field transpilation). */
public final class CachedRouteBindings {
 /** Rust field type: `[NativeProjection; 5]`. */ public NativeProjection[] Attention;
 /** Rust field type: `[NativeProjection; 8]`. */ public NativeProjection[] Mixers;
 /** Rust field type: `[*mut c_void; 2]`. */ public long[] NormBufs;
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `usize`. */ public long Channels;
 /** Rust field type: `usize`. */ public long Experts;
 /** Rust field type: `Option<(usize, bool)>`. */ public Pair<Long, Boolean> Selector;
 public CachedRouteBindings(){}
 public CachedRouteBindings(NativeProjection[] p0, NativeProjection[] p1, long[] p2, long p3, long p4, long p5, Pair<Long, Boolean> p6){
  this.Attention=p0;
  this.Mixers=p1;
  this.NormBufs=p2;
  this.Width=p3;
  this.Channels=p4;
  this.Experts=p5;
  this.Selector=p6;
 }
 public NativeProjection[] GetAttention(){return Attention;} public void SetAttention(NativeProjection[] v){this.Attention=v;}
 public NativeProjection[] GetMixers(){return Mixers;} public void SetMixers(NativeProjection[] v){this.Mixers=v;}
 public long[] GetNormBufs(){return NormBufs;} public void SetNormBufs(long[] v){this.NormBufs=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public long GetChannels(){return Channels;} public void SetChannels(long v){this.Channels=v;}
 public long GetExperts(){return Experts;} public void SetExperts(long v){this.Experts=v;}
 public Pair<Long, Boolean> GetSelector(){return Selector;} public void SetSelector(Pair<Long, Boolean> v){this.Selector=v;}
}
