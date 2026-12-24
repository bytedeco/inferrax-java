package org.bytedeco.inferrax.structs.dflash2;
/** Transpiled from Rust `src/dflash2.rs` struct DepthModel (full field-for-field transpilation). */
public final class DepthModel {
 /** Rust field type: `f32`. */ public float V0Ms;
 /** Rust field type: `f32`. */ public float V1Ms;
 /** Rust field type: `f32`. */ public float SW;
 /** Rust field type: `f32`. */ public float SJ;
 /** Rust field type: `f32`. */ public float SJ2;
 /** Rust field type: `f32`. */ public float SY;
 /** Rust field type: `f32`. */ public float SJy;
 /** Rust field type: `[f32; 8]`. */ public float[] EmaV;
 /** Rust field type: `[f32; 8]`. */ public float[] SeenV;
 /** Rust field type: `f32`. */ public float EmaToks;
 /** Rust field type: `f32`. */ public float EmaMs;
 /** Rust field type: `f32`. */ public float LastDraftMs;
 public DepthModel(){}
 public DepthModel(float p0, float p1, float p2, float p3, float p4, float p5, float p6, float[] p7, float[] p8, float p9, float p10, float p11){
  this.V0Ms=p0;
  this.V1Ms=p1;
  this.SW=p2;
  this.SJ=p3;
  this.SJ2=p4;
  this.SY=p5;
  this.SJy=p6;
  this.EmaV=p7;
  this.SeenV=p8;
  this.EmaToks=p9;
  this.EmaMs=p10;
  this.LastDraftMs=p11;
 }
 public float GetV0Ms(){return V0Ms;} public void SetV0Ms(float v){this.V0Ms=v;}
 public float GetV1Ms(){return V1Ms;} public void SetV1Ms(float v){this.V1Ms=v;}
 public float GetSW(){return SW;} public void SetSW(float v){this.SW=v;}
 public float GetSJ(){return SJ;} public void SetSJ(float v){this.SJ=v;}
 public float GetSJ2(){return SJ2;} public void SetSJ2(float v){this.SJ2=v;}
 public float GetSY(){return SY;} public void SetSY(float v){this.SY=v;}
 public float GetSJy(){return SJy;} public void SetSJy(float v){this.SJy=v;}
 public float[] GetEmaV(){return EmaV;} public void SetEmaV(float[] v){this.EmaV=v;}
 public float[] GetSeenV(){return SeenV;} public void SetSeenV(float[] v){this.SeenV=v;}
 public float GetEmaToks(){return EmaToks;} public void SetEmaToks(float v){this.EmaToks=v;}
 public float GetEmaMs(){return EmaMs;} public void SetEmaMs(float v){this.EmaMs=v;}
 public float GetLastDraftMs(){return LastDraftMs;} public void SetLastDraftMs(float v){this.LastDraftMs=v;}
}
