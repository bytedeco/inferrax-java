package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct StepOut (full field-for-field transpilation). */
public final class StepOut {
 /** Rust field type: `Vec<i32>`. */ public int[] Sampled;
 /** Rust field type: `Vec<i32>`. */ public int[] Offsets;
 /** Rust field type: `Vec<i32>`. */ public int[] Accepted;
 /** Rust field type: `Vec<i32>`. */ public int[] Drafts;
 /** Rust field type: `Vec<i32>`. */ public int[] DraftOffsets;
 /** Rust field type: `Vec<usize>`. */ public long[] SampledLen;
 public StepOut(){}
 public StepOut(int[] p0, int[] p1, int[] p2, int[] p3, int[] p4, long[] p5){
  this.Sampled=p0;
  this.Offsets=p1;
  this.Accepted=p2;
  this.Drafts=p3;
  this.DraftOffsets=p4;
  this.SampledLen=p5;
 }
 public int[] GetSampled(){return Sampled;} public void SetSampled(int[] v){this.Sampled=v;}
 public int[] GetOffsets(){return Offsets;} public void SetOffsets(int[] v){this.Offsets=v;}
 public int[] GetAccepted(){return Accepted;} public void SetAccepted(int[] v){this.Accepted=v;}
 public int[] GetDrafts(){return Drafts;} public void SetDrafts(int[] v){this.Drafts=v;}
 public int[] GetDraftOffsets(){return DraftOffsets;} public void SetDraftOffsets(int[] v){this.DraftOffsets=v;}
 public long[] GetSampledLen(){return SampledLen;} public void SetSampledLen(long[] v){this.SampledLen=v;}
}
