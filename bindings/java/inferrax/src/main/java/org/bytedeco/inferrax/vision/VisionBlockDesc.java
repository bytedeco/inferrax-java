package org.bytedeco.inferrax.vision;
/** Transpiled from Rust `src/vision.rs` struct VisionBlockDesc (full field-for-field transpilation). */
public final class VisionBlockDesc {
 /** Rust field type: `VisionTensor`. */ public VisionTensor Norm1W;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Norm1B;
 /** Rust field type: `VisionTensor`. */ public VisionTensor QkvW;
 /** Rust field type: `VisionTensor`. */ public VisionTensor QkvB;
 /** Rust field type: `VisionTensor`. */ public VisionTensor ProjW;
 /** Rust field type: `VisionTensor`. */ public VisionTensor ProjB;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Norm2W;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Norm2B;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Fc1W;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Fc1B;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Fc2W;
 /** Rust field type: `VisionTensor`. */ public VisionTensor Fc2B;
 public VisionBlockDesc(){}
 public VisionBlockDesc(VisionTensor p0, VisionTensor p1, VisionTensor p2, VisionTensor p3, VisionTensor p4, VisionTensor p5, VisionTensor p6, VisionTensor p7, VisionTensor p8, VisionTensor p9, VisionTensor p10, VisionTensor p11){
  this.Norm1W=p0;
  this.Norm1B=p1;
  this.QkvW=p2;
  this.QkvB=p3;
  this.ProjW=p4;
  this.ProjB=p5;
  this.Norm2W=p6;
  this.Norm2B=p7;
  this.Fc1W=p8;
  this.Fc1B=p9;
  this.Fc2W=p10;
  this.Fc2B=p11;
 }
 public VisionTensor GetNorm1W(){return Norm1W;} public void SetNorm1W(VisionTensor v){this.Norm1W=v;}
 public VisionTensor GetNorm1B(){return Norm1B;} public void SetNorm1B(VisionTensor v){this.Norm1B=v;}
 public VisionTensor GetQkvW(){return QkvW;} public void SetQkvW(VisionTensor v){this.QkvW=v;}
 public VisionTensor GetQkvB(){return QkvB;} public void SetQkvB(VisionTensor v){this.QkvB=v;}
 public VisionTensor GetProjW(){return ProjW;} public void SetProjW(VisionTensor v){this.ProjW=v;}
 public VisionTensor GetProjB(){return ProjB;} public void SetProjB(VisionTensor v){this.ProjB=v;}
 public VisionTensor GetNorm2W(){return Norm2W;} public void SetNorm2W(VisionTensor v){this.Norm2W=v;}
 public VisionTensor GetNorm2B(){return Norm2B;} public void SetNorm2B(VisionTensor v){this.Norm2B=v;}
 public VisionTensor GetFc1W(){return Fc1W;} public void SetFc1W(VisionTensor v){this.Fc1W=v;}
 public VisionTensor GetFc1B(){return Fc1B;} public void SetFc1B(VisionTensor v){this.Fc1B=v;}
 public VisionTensor GetFc2W(){return Fc2W;} public void SetFc2W(VisionTensor v){this.Fc2W=v;}
 public VisionTensor GetFc2B(){return Fc2B;} public void SetFc2B(VisionTensor v){this.Fc2B=v;}
}
