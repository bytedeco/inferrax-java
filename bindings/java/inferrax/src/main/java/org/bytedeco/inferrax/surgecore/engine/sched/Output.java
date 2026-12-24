package org.bytedeco.inferrax.surgecore.engine.sched;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/commit.rs` struct Output (full field-for-field transpilation). */
public final class Output {
 /** Rust field type: `&'a [i32]`. */ public int[] Sampled;
 /** Rust field type: `&'a [i32]`. */ public int[] SampledOffsets;
 /** Rust field type: `Option<&'a [u8]>`. */ public byte[] Present;
 /** Rust field type: `Option<&'a [i32]>`. */ public int[] Accepted;
 /** Rust field type: `Option<(&'a [i32], &'a [i32])>`. */ public Pair<int[], int[]> Drafts;
 public Output(){}
 public Output(int[] p0, int[] p1, byte[] p2, int[] p3, Pair<int[], int[]> p4){
  this.Sampled=p0;
  this.SampledOffsets=p1;
  this.Present=p2;
  this.Accepted=p3;
  this.Drafts=p4;
 }
 public int[] GetSampled(){return Sampled;} public void SetSampled(int[] v){this.Sampled=v;}
 public int[] GetSampledOffsets(){return SampledOffsets;} public void SetSampledOffsets(int[] v){this.SampledOffsets=v;}
 public byte[] GetPresent(){return Present;} public void SetPresent(byte[] v){this.Present=v;}
 public int[] GetAccepted(){return Accepted;} public void SetAccepted(int[] v){this.Accepted=v;}
 public Pair<int[], int[]> GetDrafts(){return Drafts;} public void SetDrafts(Pair<int[], int[]> v){this.Drafts=v;}
}
