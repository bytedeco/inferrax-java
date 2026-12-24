package org.bytedeco.inferrax.structs.dflash2;
/** Transpiled from Rust `src/dflash2.rs` struct NativeConfig (full field-for-field transpilation). */
public final class NativeConfig {
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int Intermediate;
 /** Rust field type: `u32`. */ public int NumLayers;
 /** Rust field type: `u32`. */ public int Nq;
 /** Rust field type: `u32`. */ public int Nk;
 /** Rust field type: `u32`. */ public int Hd;
 /** Rust field type: `u32`. */ public int NumCaptures;
 /** Rust field type: `u32`. */ public int BlockSize;
 /** Rust field type: `u32`. */ public int Window;
 /** Rust field type: `u32`. */ public int RingCap;
 /** Rust field type: `u32`. */ public int ConvKs;
 /** Rust field type: `u32`. */ public int ConvGroup;
 /** Rust field type: `u32`. */ public int SelectorRank;
 /** Rust field type: `u32`. */ public int SelectorTopK;
 /** Rust field type: `u32`. */ public int Causal;
 /** Rust field type: `u32`. */ public int WeightBits;
 /** Rust field type: `u32`. */ public int WeightFormat;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float Theta;
 public NativeConfig(){}
 public NativeConfig(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, int p16, float p17, float p18){
  this.Hidden=p0;
  this.Intermediate=p1;
  this.NumLayers=p2;
  this.Nq=p3;
  this.Nk=p4;
  this.Hd=p5;
  this.NumCaptures=p6;
  this.BlockSize=p7;
  this.Window=p8;
  this.RingCap=p9;
  this.ConvKs=p10;
  this.ConvGroup=p11;
  this.SelectorRank=p12;
  this.SelectorTopK=p13;
  this.Causal=p14;
  this.WeightBits=p15;
  this.WeightFormat=p16;
  this.Eps=p17;
  this.Theta=p18;
 }
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetIntermediate(){return Intermediate;} public void SetIntermediate(int v){this.Intermediate=v;}
 public int GetNumLayers(){return NumLayers;} public void SetNumLayers(int v){this.NumLayers=v;}
 public int GetNq(){return Nq;} public void SetNq(int v){this.Nq=v;}
 public int GetNk(){return Nk;} public void SetNk(int v){this.Nk=v;}
 public int GetHd(){return Hd;} public void SetHd(int v){this.Hd=v;}
 public int GetNumCaptures(){return NumCaptures;} public void SetNumCaptures(int v){this.NumCaptures=v;}
 public int GetBlockSize(){return BlockSize;} public void SetBlockSize(int v){this.BlockSize=v;}
 public int GetWindow(){return Window;} public void SetWindow(int v){this.Window=v;}
 public int GetRingCap(){return RingCap;} public void SetRingCap(int v){this.RingCap=v;}
 public int GetConvKs(){return ConvKs;} public void SetConvKs(int v){this.ConvKs=v;}
 public int GetConvGroup(){return ConvGroup;} public void SetConvGroup(int v){this.ConvGroup=v;}
 public int GetSelectorRank(){return SelectorRank;} public void SetSelectorRank(int v){this.SelectorRank=v;}
 public int GetSelectorTopK(){return SelectorTopK;} public void SetSelectorTopK(int v){this.SelectorTopK=v;}
 public int GetCausal(){return Causal;} public void SetCausal(int v){this.Causal=v;}
 public int GetWeightBits(){return WeightBits;} public void SetWeightBits(int v){this.WeightBits=v;}
 public int GetWeightFormat(){return WeightFormat;} public void SetWeightFormat(int v){this.WeightFormat=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetTheta(){return Theta;} public void SetTheta(float v){this.Theta=v;}
}
