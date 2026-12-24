package org.bytedeco.inferrax.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/verify.rs` struct Candidate (full field-for-field transpilation). */
public final class Candidate {
 /** Rust field type: `usize`. */ public long Rank;
 /** Rust field type: `usize`. */ public long Drafts;
 /** Rust field type: `&'a [f64]`. */ public double[] Accept;
 public Candidate(){}
 public Candidate(long p0, long p1, double[] p2){
  this.Rank=p0;
  this.Drafts=p1;
  this.Accept=p2;
 }
 public long GetRank(){return Rank;} public void SetRank(long v){this.Rank=v;}
 public long GetDrafts(){return Drafts;} public void SetDrafts(long v){this.Drafts=v;}
 public double[] GetAccept(){return Accept;} public void SetAccept(double[] v){this.Accept=v;}
}
