package org.bytedeco.inferrax.structs.dflash2;
/** Transpiled from Rust `src/dflash2.rs` struct NativeWeightsLayout (full field-for-field transpilation). */
public final class NativeWeightsLayout {
 /** Rust field type: `usize`. */ public long Fc;
 /** Rust field type: `usize`. */ public long HiddenNorm;
 /** Rust field type: `usize`. */ public long FinalNorm;
 /** Rust field type: `usize`. */ public long SelectorProj;
 /** Rust field type: `f32`. */ public float TsFc;
 /** Rust field type: `f32`. */ public float TsSelectorProj;
 /** Rust field type: `*const NativeLayerOffsets`. */ public long Layers;
 public NativeWeightsLayout(){}
 public NativeWeightsLayout(long p0, long p1, long p2, long p3, float p4, float p5, long p6){
  this.Fc=p0;
  this.HiddenNorm=p1;
  this.FinalNorm=p2;
  this.SelectorProj=p3;
  this.TsFc=p4;
  this.TsSelectorProj=p5;
  this.Layers=p6;
 }
 public long GetFc(){return Fc;} public void SetFc(long v){this.Fc=v;}
 public long GetHiddenNorm(){return HiddenNorm;} public void SetHiddenNorm(long v){this.HiddenNorm=v;}
 public long GetFinalNorm(){return FinalNorm;} public void SetFinalNorm(long v){this.FinalNorm=v;}
 public long GetSelectorProj(){return SelectorProj;} public void SetSelectorProj(long v){this.SelectorProj=v;}
 public float GetTsFc(){return TsFc;} public void SetTsFc(float v){this.TsFc=v;}
 public float GetTsSelectorProj(){return TsSelectorProj;} public void SetTsSelectorProj(float v){this.TsSelectorProj=v;}
 public long GetLayers(){return Layers;} public void SetLayers(long v){this.Layers=v;}
}
