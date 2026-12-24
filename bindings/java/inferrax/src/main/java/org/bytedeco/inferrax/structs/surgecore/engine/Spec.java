package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct Spec (full field-for-field transpilation). */
public final class Spec {
 /** Rust field type: `Vec<i32>`. */ public int[] Prompt;
 /** Rust field type: `i64`. */ public long MaxTokens;
 /** Rust field type: `Option<i64>`. */ public Long EosAt;
 /** Rust field type: `usize`. */ public long Arrive;
 /** Rust field type: `i64`. */ public long Priority;
 public Spec(){}
 public Spec(int[] p0, long p1, Long p2, long p3, long p4){
  this.Prompt=p0;
  this.MaxTokens=p1;
  this.EosAt=p2;
  this.Arrive=p3;
  this.Priority=p4;
 }
 public int[] GetPrompt(){return Prompt;} public void SetPrompt(int[] v){this.Prompt=v;}
 public long GetMaxTokens(){return MaxTokens;} public void SetMaxTokens(long v){this.MaxTokens=v;}
 public Long GetEosAt(){return EosAt;} public void SetEosAt(Long v){this.EosAt=v;}
 public long GetArrive(){return Arrive;} public void SetArrive(long v){this.Arrive=v;}
 public long GetPriority(){return Priority;} public void SetPriority(long v){this.Priority=v;}
}
