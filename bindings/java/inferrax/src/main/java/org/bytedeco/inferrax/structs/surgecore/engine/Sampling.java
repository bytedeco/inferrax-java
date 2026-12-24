package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/request.rs` struct Sampling (full field-for-field transpilation). */
public final class Sampling {
 /** Rust field type: `f32`. */ public float Temperature;
 /** Rust field type: `f32`. */ public float TopP;
 /** Rust field type: `i32`. */ public int TopK;
 /** Rust field type: `f32`. */ public float MinP;
 /** Rust field type: `f32`. */ public float FrequencyPenalty;
 /** Rust field type: `f32`. */ public float PresencePenalty;
 /** Rust field type: `f32`. */ public float RepetitionPenalty;
 /** Rust field type: `i64`. */ public long Seed;
 public Sampling(){}
 public Sampling(float p0, float p1, int p2, float p3, float p4, float p5, float p6, long p7){
  this.Temperature=p0;
  this.TopP=p1;
  this.TopK=p2;
  this.MinP=p3;
  this.FrequencyPenalty=p4;
  this.PresencePenalty=p5;
  this.RepetitionPenalty=p6;
  this.Seed=p7;
 }
 public float GetTemperature(){return Temperature;} public void SetTemperature(float v){this.Temperature=v;}
 public float GetTopP(){return TopP;} public void SetTopP(float v){this.TopP=v;}
 public int GetTopK(){return TopK;} public void SetTopK(int v){this.TopK=v;}
 public float GetMinP(){return MinP;} public void SetMinP(float v){this.MinP=v;}
 public float GetFrequencyPenalty(){return FrequencyPenalty;} public void SetFrequencyPenalty(float v){this.FrequencyPenalty=v;}
 public float GetPresencePenalty(){return PresencePenalty;} public void SetPresencePenalty(float v){this.PresencePenalty=v;}
 public float GetRepetitionPenalty(){return RepetitionPenalty;} public void SetRepetitionPenalty(float v){this.RepetitionPenalty=v;}
 public long GetSeed(){return Seed;} public void SetSeed(long v){this.Seed=v;}
}
