package org.bytedeco.inferrax.structs.dflash2;
/** Transpiled from Rust `src/dflash2.rs` struct NativeLayerOffsets (full field-for-field transpilation). */
public final class NativeLayerOffsets {
 /** Rust field type: `usize`. */ public long InputNorm;
 /** Rust field type: `usize`. */ public long PostNorm;
 /** Rust field type: `usize`. */ public long AttnBase;
 /** Rust field type: `usize`. */ public long AttnKproj;
 /** Rust field type: `usize`. */ public long MlpBase;
 /** Rust field type: `usize`. */ public long MlpKproj;
 /** Rust field type: `usize`. */ public long QProj;
 /** Rust field type: `usize`. */ public long KProj;
 /** Rust field type: `usize`. */ public long VProj;
 /** Rust field type: `usize`. */ public long OProj;
 /** Rust field type: `usize`. */ public long QNorm;
 /** Rust field type: `usize`. */ public long KNorm;
 /** Rust field type: `usize`. */ public long GateProj;
 /** Rust field type: `usize`. */ public long UpProj;
 /** Rust field type: `usize`. */ public long DownProj;
 /** Rust field type: `f32`. */ public float TsAttnKproj;
 /** Rust field type: `f32`. */ public float TsMlpKproj;
 /** Rust field type: `f32`. */ public float TsQProj;
 /** Rust field type: `f32`. */ public float TsKProj;
 /** Rust field type: `f32`. */ public float TsVProj;
 /** Rust field type: `f32`. */ public float TsOProj;
 /** Rust field type: `f32`. */ public float TsGateProj;
 /** Rust field type: `f32`. */ public float TsUpProj;
 /** Rust field type: `f32`. */ public float TsDownProj;
 public NativeLayerOffsets(){}
 public NativeLayerOffsets(long p0, long p1, long p2, long p3, long p4, long p5, long p6, long p7, long p8, long p9, long p10, long p11, long p12, long p13, long p14, float p15, float p16, float p17, float p18, float p19, float p20, float p21, float p22, float p23){
  this.InputNorm=p0;
  this.PostNorm=p1;
  this.AttnBase=p2;
  this.AttnKproj=p3;
  this.MlpBase=p4;
  this.MlpKproj=p5;
  this.QProj=p6;
  this.KProj=p7;
  this.VProj=p8;
  this.OProj=p9;
  this.QNorm=p10;
  this.KNorm=p11;
  this.GateProj=p12;
  this.UpProj=p13;
  this.DownProj=p14;
  this.TsAttnKproj=p15;
  this.TsMlpKproj=p16;
  this.TsQProj=p17;
  this.TsKProj=p18;
  this.TsVProj=p19;
  this.TsOProj=p20;
  this.TsGateProj=p21;
  this.TsUpProj=p22;
  this.TsDownProj=p23;
 }
 public long GetInputNorm(){return InputNorm;} public void SetInputNorm(long v){this.InputNorm=v;}
 public long GetPostNorm(){return PostNorm;} public void SetPostNorm(long v){this.PostNorm=v;}
 public long GetAttnBase(){return AttnBase;} public void SetAttnBase(long v){this.AttnBase=v;}
 public long GetAttnKproj(){return AttnKproj;} public void SetAttnKproj(long v){this.AttnKproj=v;}
 public long GetMlpBase(){return MlpBase;} public void SetMlpBase(long v){this.MlpBase=v;}
 public long GetMlpKproj(){return MlpKproj;} public void SetMlpKproj(long v){this.MlpKproj=v;}
 public long GetQProj(){return QProj;} public void SetQProj(long v){this.QProj=v;}
 public long GetKProj(){return KProj;} public void SetKProj(long v){this.KProj=v;}
 public long GetVProj(){return VProj;} public void SetVProj(long v){this.VProj=v;}
 public long GetOProj(){return OProj;} public void SetOProj(long v){this.OProj=v;}
 public long GetQNorm(){return QNorm;} public void SetQNorm(long v){this.QNorm=v;}
 public long GetKNorm(){return KNorm;} public void SetKNorm(long v){this.KNorm=v;}
 public long GetGateProj(){return GateProj;} public void SetGateProj(long v){this.GateProj=v;}
 public long GetUpProj(){return UpProj;} public void SetUpProj(long v){this.UpProj=v;}
 public long GetDownProj(){return DownProj;} public void SetDownProj(long v){this.DownProj=v;}
 public float GetTsAttnKproj(){return TsAttnKproj;} public void SetTsAttnKproj(float v){this.TsAttnKproj=v;}
 public float GetTsMlpKproj(){return TsMlpKproj;} public void SetTsMlpKproj(float v){this.TsMlpKproj=v;}
 public float GetTsQProj(){return TsQProj;} public void SetTsQProj(float v){this.TsQProj=v;}
 public float GetTsKProj(){return TsKProj;} public void SetTsKProj(float v){this.TsKProj=v;}
 public float GetTsVProj(){return TsVProj;} public void SetTsVProj(float v){this.TsVProj=v;}
 public float GetTsOProj(){return TsOProj;} public void SetTsOProj(float v){this.TsOProj=v;}
 public float GetTsGateProj(){return TsGateProj;} public void SetTsGateProj(float v){this.TsGateProj=v;}
 public float GetTsUpProj(){return TsUpProj;} public void SetTsUpProj(float v){this.TsUpProj=v;}
 public float GetTsDownProj(){return TsDownProj;} public void SetTsDownProj(float v){this.TsDownProj=v;}
}
