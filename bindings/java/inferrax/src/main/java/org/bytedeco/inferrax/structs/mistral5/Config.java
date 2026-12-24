package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Config (full field-for-field transpilation). */
public final class Config {
 /** Rust field type: `usize`. */ public long Hidden;
 /** Rust field type: `usize`. */ public long Streams;
 /** Rust field type: `f32`. */ public float MaxForget;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `usize`. */ public long IndexTopk;
 /** Rust field type: `usize`. */ public long Heads;
 /** Rust field type: `usize`. */ public long Dim;
 /** Rust field type: `usize`. */ public long LinearHeads;
 /** Rust field type: `usize`. */ public long Dk;
 /** Rust field type: `usize`. */ public long Dv;
 /** Rust field type: `usize`. */ public long Steps;
 /** Rust field type: `usize`. */ public long Kernel;
 /** Rust field type: `f32`. */ public float Clamp;
 /** Rust field type: `usize`. */ public long Experts;
 /** Rust field type: `usize`. */ public long TopK;
 /** Rust field type: `usize`. */ public long Latent;
 /** Rust field type: `f32`. */ public float Scale;
 /** Rust field type: `Option<usize>`. */ public Long DenseInter;
 /** Rust field type: `Option<usize>`. */ public Long MoeInter;
 /** Rust field type: `Option<usize>`. */ public Long IdxHeads;
 /** Rust field type: `Option<usize>`. */ public Long IdxDim;
 /** Rust field type: `f32`. */ public float IdxEps;
 public Config(){}
 public Config(long p0, long p1, float p2, float p3, long p4, long p5, long p6, long p7, long p8, long p9, long p10, long p11, float p12, long p13, long p14, long p15, float p16, Long p17, Long p18, Long p19, Long p20, float p21){
  this.Hidden=p0;
  this.Streams=p1;
  this.MaxForget=p2;
  this.Eps=p3;
  this.IndexTopk=p4;
  this.Heads=p5;
  this.Dim=p6;
  this.LinearHeads=p7;
  this.Dk=p8;
  this.Dv=p9;
  this.Steps=p10;
  this.Kernel=p11;
  this.Clamp=p12;
  this.Experts=p13;
  this.TopK=p14;
  this.Latent=p15;
  this.Scale=p16;
  this.DenseInter=p17;
  this.MoeInter=p18;
  this.IdxHeads=p19;
  this.IdxDim=p20;
  this.IdxEps=p21;
 }
 public long GetHidden(){return Hidden;} public void SetHidden(long v){this.Hidden=v;}
 public long GetStreams(){return Streams;} public void SetStreams(long v){this.Streams=v;}
 public float GetMaxForget(){return MaxForget;} public void SetMaxForget(float v){this.MaxForget=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public long GetIndexTopk(){return IndexTopk;} public void SetIndexTopk(long v){this.IndexTopk=v;}
 public long GetHeads(){return Heads;} public void SetHeads(long v){this.Heads=v;}
 public long GetDim(){return Dim;} public void SetDim(long v){this.Dim=v;}
 public long GetLinearHeads(){return LinearHeads;} public void SetLinearHeads(long v){this.LinearHeads=v;}
 public long GetDk(){return Dk;} public void SetDk(long v){this.Dk=v;}
 public long GetDv(){return Dv;} public void SetDv(long v){this.Dv=v;}
 public long GetSteps(){return Steps;} public void SetSteps(long v){this.Steps=v;}
 public long GetKernel(){return Kernel;} public void SetKernel(long v){this.Kernel=v;}
 public float GetClamp(){return Clamp;} public void SetClamp(float v){this.Clamp=v;}
 public long GetExperts(){return Experts;} public void SetExperts(long v){this.Experts=v;}
 public long GetTopK(){return TopK;} public void SetTopK(long v){this.TopK=v;}
 public long GetLatent(){return Latent;} public void SetLatent(long v){this.Latent=v;}
 public float GetScale(){return Scale;} public void SetScale(float v){this.Scale=v;}
 public Long GetDenseInter(){return DenseInter;} public void SetDenseInter(Long v){this.DenseInter=v;}
 public Long GetMoeInter(){return MoeInter;} public void SetMoeInter(Long v){this.MoeInter=v;}
 public Long GetIdxHeads(){return IdxHeads;} public void SetIdxHeads(Long v){this.IdxHeads=v;}
 public Long GetIdxDim(){return IdxDim;} public void SetIdxDim(Long v){this.IdxDim=v;}
 public float GetIdxEps(){return IdxEps;} public void SetIdxEps(float v){this.IdxEps=v;}
}
