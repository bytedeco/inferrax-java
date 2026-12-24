package org.bytedeco.inferrax.structs.surgecore.engine.sched;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/commit.rs` struct Output (full field-for-field transpilation). */
public final class Output {
 /** Rust field type: `&'a [i32]`. */ public Object Sampled;
 /** Rust field type: `&'a [i32]`. */ public Object SampledOffsets;
 /** Rust field type: `Option<&'a [u8]>`. */ public Object Present;
 /** Rust field type: `Option<&'a [i32]>`. */ public Object Accepted;
 /** Rust field type: `Option<(&'a [i32], &'a [i32])>`. */ public Object Drafts;
 public Output(){}
 public Output(Object p0, Object p1, Object p2, Object p3, Object p4){
  this.Sampled=p0;
  this.SampledOffsets=p1;
  this.Present=p2;
  this.Accepted=p3;
  this.Drafts=p4;
 }
 public Object GetSampled(){return Sampled;} public void SetSampled(Object v){this.Sampled=v;}
 public Object GetSampledOffsets(){return SampledOffsets;} public void SetSampledOffsets(Object v){this.SampledOffsets=v;}
 public Object GetPresent(){return Present;} public void SetPresent(Object v){this.Present=v;}
 public Object GetAccepted(){return Accepted;} public void SetAccepted(Object v){this.Accepted=v;}
 public Object GetDrafts(){return Drafts;} public void SetDrafts(Object v){this.Drafts=v;}
}
