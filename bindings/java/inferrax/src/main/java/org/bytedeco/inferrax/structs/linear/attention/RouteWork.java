package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct RouteWork (full field-for-field transpilation). */
public final class RouteWork {
 /** Rust field type: `*const NativeProjection`. */ public long AttentionPtr;
 /** Rust field type: `*const NativeProjection`. */ public long MixersPtr;
 /** Rust field type: `Option<Box<([NativeProjection; 5], [NativeProjection; 8])>>`. */ public Object Dynamic;
 /** Rust field type: `Option<CachedExperts>`. */ public Object Cache;
 /** Rust field type: `RouteChain`. */ public Object Chain;
 /** Rust field type: `Option<NativeProjection>`. */ public Object PleKey;
 /** Rust field type: `Option<NativeProjection>`. */ public Object PleValue;
 /** Rust field type: `Option<PleLayer>`. */ public Object Ple;
 public RouteWork(){}
 public RouteWork(long p0, long p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7){
  this.AttentionPtr=p0;
  this.MixersPtr=p1;
  this.Dynamic=p2;
  this.Cache=p3;
  this.Chain=p4;
  this.PleKey=p5;
  this.PleValue=p6;
  this.Ple=p7;
 }
 public long GetAttentionPtr(){return AttentionPtr;} public void SetAttentionPtr(long v){this.AttentionPtr=v;}
 public long GetMixersPtr(){return MixersPtr;} public void SetMixersPtr(long v){this.MixersPtr=v;}
 public Object GetDynamic(){return Dynamic;} public void SetDynamic(Object v){this.Dynamic=v;}
 public Object GetCache(){return Cache;} public void SetCache(Object v){this.Cache=v;}
 public Object GetChain(){return Chain;} public void SetChain(Object v){this.Chain=v;}
 public Object GetPleKey(){return PleKey;} public void SetPleKey(Object v){this.PleKey=v;}
 public Object GetPleValue(){return PleValue;} public void SetPleValue(Object v){this.PleValue=v;}
 public Object GetPle(){return Ple;} public void SetPle(Object v){this.Ple=v;}
}
