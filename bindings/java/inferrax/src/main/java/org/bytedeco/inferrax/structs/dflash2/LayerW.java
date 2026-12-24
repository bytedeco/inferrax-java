package org.bytedeco.inferrax.structs.dflash2;
/** Transpiled from Rust `src/dflash2.rs` struct LayerW (full field-for-field transpilation). */
public final class LayerW {
 /** Rust field type: `Vec<f32>`. */ public float[] InNorm;
 /** Rust field type: `Vec<f32>`. */ public float[] PostNorm;
 /** Rust field type: `Vec<f32>`. */ public float[] ABase;
 /** Rust field type: `Vec<f32>`. */ public float[] AKp;
 /** Rust field type: `Vec<f32>`. */ public float[] MBase;
 /** Rust field type: `Vec<f32>`. */ public float[] MKp;
 /** Rust field type: `Vec<f32>`. */ public float[] Qp;
 /** Rust field type: `Vec<f32>`. */ public float[] Kp;
 /** Rust field type: `Vec<f32>`. */ public float[] Vp;
 /** Rust field type: `Vec<f32>`. */ public float[] Op;
 /** Rust field type: `Vec<f32>`. */ public float[] Qn;
 /** Rust field type: `Vec<f32>`. */ public float[] Kn;
 /** Rust field type: `Vec<f32>`. */ public float[] Gp;
 /** Rust field type: `Vec<f32>`. */ public float[] Up;
 /** Rust field type: `Vec<f32>`. */ public float[] Dp;
 public LayerW(){}
 public LayerW(float[] p0, float[] p1, float[] p2, float[] p3, float[] p4, float[] p5, float[] p6, float[] p7, float[] p8, float[] p9, float[] p10, float[] p11, float[] p12, float[] p13, float[] p14){
  this.InNorm=p0;
  this.PostNorm=p1;
  this.ABase=p2;
  this.AKp=p3;
  this.MBase=p4;
  this.MKp=p5;
  this.Qp=p6;
  this.Kp=p7;
  this.Vp=p8;
  this.Op=p9;
  this.Qn=p10;
  this.Kn=p11;
  this.Gp=p12;
  this.Up=p13;
  this.Dp=p14;
 }
 public float[] GetInNorm(){return InNorm;} public void SetInNorm(float[] v){this.InNorm=v;}
 public float[] GetPostNorm(){return PostNorm;} public void SetPostNorm(float[] v){this.PostNorm=v;}
 public float[] GetABase(){return ABase;} public void SetABase(float[] v){this.ABase=v;}
 public float[] GetAKp(){return AKp;} public void SetAKp(float[] v){this.AKp=v;}
 public float[] GetMBase(){return MBase;} public void SetMBase(float[] v){this.MBase=v;}
 public float[] GetMKp(){return MKp;} public void SetMKp(float[] v){this.MKp=v;}
 public float[] GetQp(){return Qp;} public void SetQp(float[] v){this.Qp=v;}
 public float[] GetKp(){return Kp;} public void SetKp(float[] v){this.Kp=v;}
 public float[] GetVp(){return Vp;} public void SetVp(float[] v){this.Vp=v;}
 public float[] GetOp(){return Op;} public void SetOp(float[] v){this.Op=v;}
 public float[] GetQn(){return Qn;} public void SetQn(float[] v){this.Qn=v;}
 public float[] GetKn(){return Kn;} public void SetKn(float[] v){this.Kn=v;}
 public float[] GetGp(){return Gp;} public void SetGp(float[] v){this.Gp=v;}
 public float[] GetUp(){return Up;} public void SetUp(float[] v){this.Up=v;}
 public float[] GetDp(){return Dp;} public void SetDp(float[] v){this.Dp=v;}
}
