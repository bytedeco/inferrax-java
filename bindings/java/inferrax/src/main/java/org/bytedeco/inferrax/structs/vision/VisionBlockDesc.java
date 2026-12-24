package org.bytedeco.inferrax.structs.vision;
/** Transpiled from Rust `src/vision.rs` struct VisionBlockDesc (full field-for-field transpilation). */
public final class VisionBlockDesc {
 /** Rust field type: `VisionTensor`. */ public Object Norm1W;
 /** Rust field type: `VisionTensor`. */ public Object Norm1B;
 /** Rust field type: `VisionTensor`. */ public Object QkvW;
 /** Rust field type: `VisionTensor`. */ public Object QkvB;
 /** Rust field type: `VisionTensor`. */ public Object ProjW;
 /** Rust field type: `VisionTensor`. */ public Object ProjB;
 /** Rust field type: `VisionTensor`. */ public Object Norm2W;
 /** Rust field type: `VisionTensor`. */ public Object Norm2B;
 /** Rust field type: `VisionTensor`. */ public Object Fc1W;
 /** Rust field type: `VisionTensor`. */ public Object Fc1B;
 /** Rust field type: `VisionTensor`. */ public Object Fc2W;
 /** Rust field type: `VisionTensor`. */ public Object Fc2B;
 public VisionBlockDesc(){}
 public VisionBlockDesc(Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11){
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
 public Object GetNorm1W(){return Norm1W;} public void SetNorm1W(Object v){this.Norm1W=v;}
 public Object GetNorm1B(){return Norm1B;} public void SetNorm1B(Object v){this.Norm1B=v;}
 public Object GetQkvW(){return QkvW;} public void SetQkvW(Object v){this.QkvW=v;}
 public Object GetQkvB(){return QkvB;} public void SetQkvB(Object v){this.QkvB=v;}
 public Object GetProjW(){return ProjW;} public void SetProjW(Object v){this.ProjW=v;}
 public Object GetProjB(){return ProjB;} public void SetProjB(Object v){this.ProjB=v;}
 public Object GetNorm2W(){return Norm2W;} public void SetNorm2W(Object v){this.Norm2W=v;}
 public Object GetNorm2B(){return Norm2B;} public void SetNorm2B(Object v){this.Norm2B=v;}
 public Object GetFc1W(){return Fc1W;} public void SetFc1W(Object v){this.Fc1W=v;}
 public Object GetFc1B(){return Fc1B;} public void SetFc1B(Object v){this.Fc1B=v;}
 public Object GetFc2W(){return Fc2W;} public void SetFc2W(Object v){this.Fc2W=v;}
 public Object GetFc2B(){return Fc2B;} public void SetFc2B(Object v){this.Fc2B=v;}
}
