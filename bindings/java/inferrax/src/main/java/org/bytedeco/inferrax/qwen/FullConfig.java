package org.bytedeco.inferrax.qwen;
/** Transpiled from Rust `src/qwen.rs` struct FullConfig (full field-for-field transpilation). */
public final class FullConfig {
 /** Rust field type: `usize`. */ public long Nq;
 /** Rust field type: `usize`. */ public long Nk;
 /** Rust field type: `usize`. */ public long D;
 /** Rust field type: `usize`. */ public long Stride;
 /** Rust field type: `usize`. */ public long QWidth;
 /** Rust field type: `usize`. */ public long KvWidth;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float Theta;
 /** Rust field type: `usize`. */ public long Rotary;
 /** Rust field type: `bool`. */ public boolean AttentionBias;
 /** Rust field type: `Option<QsaConfig>`. */ public QsaConfig Qsa;
 public FullConfig(){}
 public FullConfig(long p0, long p1, long p2, long p3, long p4, long p5, float p6, float p7, long p8, boolean p9, QsaConfig p10){
  this.Nq=p0;
  this.Nk=p1;
  this.D=p2;
  this.Stride=p3;
  this.QWidth=p4;
  this.KvWidth=p5;
  this.Eps=p6;
  this.Theta=p7;
  this.Rotary=p8;
  this.AttentionBias=p9;
  this.Qsa=p10;
 }
 public long GetNq(){return Nq;} public void SetNq(long v){this.Nq=v;}
 public long GetNk(){return Nk;} public void SetNk(long v){this.Nk=v;}
 public long GetD(){return D;} public void SetD(long v){this.D=v;}
 public long GetStride(){return Stride;} public void SetStride(long v){this.Stride=v;}
 public long GetQWidth(){return QWidth;} public void SetQWidth(long v){this.QWidth=v;}
 public long GetKvWidth(){return KvWidth;} public void SetKvWidth(long v){this.KvWidth=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetTheta(){return Theta;} public void SetTheta(float v){this.Theta=v;}
 public long GetRotary(){return Rotary;} public void SetRotary(long v){this.Rotary=v;}
 public boolean GetAttentionBias(){return AttentionBias;} public void SetAttentionBias(boolean v){this.AttentionBias=v;}
 public QsaConfig GetQsa(){return Qsa;} public void SetQsa(QsaConfig v){this.Qsa=v;}
}
