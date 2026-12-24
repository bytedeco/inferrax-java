package org.bytedeco.inferrax.vision;
/** Transpiled from Rust `src/vision.rs` struct VisionEncodeDesc (full field-for-field transpilation). */
public final class VisionEncodeDesc {
 /** Rust field type: `u32`. */ public int SeqLen;
 /** Rust field type: `u32`. */ public int PatchDim;
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int Intermediate;
 /** Rust field type: `u32`. */ public int Heads;
 /** Rust field type: `u32`. */ public int HeadDim;
 /** Rust field type: `u32`. */ public int MergeSize;
 /** Rust field type: `u32`. */ public int OutHidden;
 /** Rust field type: `u32`. */ public int Depth;
 /** Rust field type: `u32`. */ public int NumSegs;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `u32`. */ public int Pad;
 /** Rust field type: `*const f32`. */ public long Patches;
 /** Rust field type: `*const f32`. */ public long PosEmbeds;
 /** Rust field type: `*const f32`. */ public long Freqs;
 /** Rust field type: `*const u32`. */ public long CuSeqlens;
 /** Rust field type: `VisionTensor`. */ public VisionTensor PatchW;
 /** Rust field type: `VisionTensor`. */ public VisionTensor PatchB;
 /** Rust field type: `*const VisionBlockDesc`. */ public long Blocks;
 /** Rust field type: `VisionTensor`. */ public VisionTensor MergerNormW;
 /** Rust field type: `VisionTensor`. */ public VisionTensor MergerNormB;
 /** Rust field type: `VisionTensor`. */ public VisionTensor MergerFc1W;
 /** Rust field type: `VisionTensor`. */ public VisionTensor MergerFc1B;
 /** Rust field type: `VisionTensor`. */ public VisionTensor MergerFc2W;
 /** Rust field type: `VisionTensor`. */ public VisionTensor MergerFc2B;
 public VisionEncodeDesc(){}
 public VisionEncodeDesc(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, float p10, int p11, long p12, long p13, long p14, long p15, VisionTensor p16, VisionTensor p17, long p18, VisionTensor p19, VisionTensor p20, VisionTensor p21, VisionTensor p22, VisionTensor p23, VisionTensor p24){
  this.SeqLen=p0;
  this.PatchDim=p1;
  this.Hidden=p2;
  this.Intermediate=p3;
  this.Heads=p4;
  this.HeadDim=p5;
  this.MergeSize=p6;
  this.OutHidden=p7;
  this.Depth=p8;
  this.NumSegs=p9;
  this.Eps=p10;
  this.Pad=p11;
  this.Patches=p12;
  this.PosEmbeds=p13;
  this.Freqs=p14;
  this.CuSeqlens=p15;
  this.PatchW=p16;
  this.PatchB=p17;
  this.Blocks=p18;
  this.MergerNormW=p19;
  this.MergerNormB=p20;
  this.MergerFc1W=p21;
  this.MergerFc1B=p22;
  this.MergerFc2W=p23;
  this.MergerFc2B=p24;
 }
 public int GetSeqLen(){return SeqLen;} public void SetSeqLen(int v){this.SeqLen=v;}
 public int GetPatchDim(){return PatchDim;} public void SetPatchDim(int v){this.PatchDim=v;}
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetIntermediate(){return Intermediate;} public void SetIntermediate(int v){this.Intermediate=v;}
 public int GetHeads(){return Heads;} public void SetHeads(int v){this.Heads=v;}
 public int GetHeadDim(){return HeadDim;} public void SetHeadDim(int v){this.HeadDim=v;}
 public int GetMergeSize(){return MergeSize;} public void SetMergeSize(int v){this.MergeSize=v;}
 public int GetOutHidden(){return OutHidden;} public void SetOutHidden(int v){this.OutHidden=v;}
 public int GetDepth(){return Depth;} public void SetDepth(int v){this.Depth=v;}
 public int GetNumSegs(){return NumSegs;} public void SetNumSegs(int v){this.NumSegs=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public int GetPad(){return Pad;} public void SetPad(int v){this.Pad=v;}
 public long GetPatches(){return Patches;} public void SetPatches(long v){this.Patches=v;}
 public long GetPosEmbeds(){return PosEmbeds;} public void SetPosEmbeds(long v){this.PosEmbeds=v;}
 public long GetFreqs(){return Freqs;} public void SetFreqs(long v){this.Freqs=v;}
 public long GetCuSeqlens(){return CuSeqlens;} public void SetCuSeqlens(long v){this.CuSeqlens=v;}
 public VisionTensor GetPatchW(){return PatchW;} public void SetPatchW(VisionTensor v){this.PatchW=v;}
 public VisionTensor GetPatchB(){return PatchB;} public void SetPatchB(VisionTensor v){this.PatchB=v;}
 public long GetBlocks(){return Blocks;} public void SetBlocks(long v){this.Blocks=v;}
 public VisionTensor GetMergerNormW(){return MergerNormW;} public void SetMergerNormW(VisionTensor v){this.MergerNormW=v;}
 public VisionTensor GetMergerNormB(){return MergerNormB;} public void SetMergerNormB(VisionTensor v){this.MergerNormB=v;}
 public VisionTensor GetMergerFc1W(){return MergerFc1W;} public void SetMergerFc1W(VisionTensor v){this.MergerFc1W=v;}
 public VisionTensor GetMergerFc1B(){return MergerFc1B;} public void SetMergerFc1B(VisionTensor v){this.MergerFc1B=v;}
 public VisionTensor GetMergerFc2W(){return MergerFc2W;} public void SetMergerFc2W(VisionTensor v){this.MergerFc2W=v;}
 public VisionTensor GetMergerFc2B(){return MergerFc2B;} public void SetMergerFc2B(VisionTensor v){this.MergerFc2B=v;}
}
