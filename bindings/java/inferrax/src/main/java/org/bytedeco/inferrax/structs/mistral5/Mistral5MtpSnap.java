package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Mistral5MtpSnap (full field-for-field transpilation). */
public final class Mistral5MtpSnap {
 /** Rust field type: `usize`. */ public long CommittedPos;
 /** Rust field type: `Option<Vec<f32>>`. */ public float[] LastTargetH;
 /** Rust field type: `Vec<u32>`. */ public int[] PendingTokens;
 /** Rust field type: `Vec<f32>`. */ public float[] PendingHiddens;
 public Mistral5MtpSnap(){}
 public Mistral5MtpSnap(long p0, float[] p1, int[] p2, float[] p3){
  this.CommittedPos=p0;
  this.LastTargetH=p1;
  this.PendingTokens=p2;
  this.PendingHiddens=p3;
 }
 public long GetCommittedPos(){return CommittedPos;} public void SetCommittedPos(long v){this.CommittedPos=v;}
 public float[] GetLastTargetH(){return LastTargetH;} public void SetLastTargetH(float[] v){this.LastTargetH=v;}
 public int[] GetPendingTokens(){return PendingTokens;} public void SetPendingTokens(int[] v){this.PendingTokens=v;}
 public float[] GetPendingHiddens(){return PendingHiddens;} public void SetPendingHiddens(float[] v){this.PendingHiddens=v;}
}
