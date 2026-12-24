package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.qwen4.Ple;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/linear/attention.rs` struct RouteWork (full field-for-field transpilation). */
public final class RouteWork {
 /** Rust field type: `*const NativeProjection`. */ public long AttentionPtr;
 /** Rust field type: `*const NativeProjection`. */ public long MixersPtr;
 /** Rust field type: `Option<Box<([NativeProjection; 5], [NativeProjection; 8])>>`. */ public Pair<NativeProjection[], NativeProjection[]> Dynamic;
 /** Rust field type: `Option<CachedExperts>`. */ public CachedExperts Cache;
 /** Rust field type: `RouteChain`. */ public RouteChain Chain;
 /** Rust field type: `Option<NativeProjection>`. */ public NativeProjection PleKey;
 /** Rust field type: `Option<NativeProjection>`. */ public NativeProjection PleValue;
 /** Rust field type: `Option<PleLayer>`. */ public PleLayer Ple;
 public RouteWork(){}
 public RouteWork(long p0, long p1, Pair<NativeProjection[], NativeProjection[]> p2, CachedExperts p3, RouteChain p4, NativeProjection p5, NativeProjection p6, PleLayer p7){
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
 public Pair<NativeProjection[], NativeProjection[]> GetDynamic(){return Dynamic;} public void SetDynamic(Pair<NativeProjection[], NativeProjection[]> v){this.Dynamic=v;}
 public CachedExperts GetCache(){return Cache;} public void SetCache(CachedExperts v){this.Cache=v;}
 public RouteChain GetChain(){return Chain;} public void SetChain(RouteChain v){this.Chain=v;}
 public NativeProjection GetPleKey(){return PleKey;} public void SetPleKey(NativeProjection v){this.PleKey=v;}
 public NativeProjection GetPleValue(){return PleValue;} public void SetPleValue(NativeProjection v){this.PleValue=v;}
 public PleLayer GetPle(){return Ple;} public void SetPle(PleLayer v){this.Ple=v;}
}
