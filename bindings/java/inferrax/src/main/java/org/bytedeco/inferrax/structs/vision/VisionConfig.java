package org.bytedeco.inferrax.structs.vision;
/** Transpiled from Rust `src/vision.rs` struct VisionConfig (full field-for-field transpilation). */
public final class VisionConfig {
 /** Rust field type: `&'static str`. */ public String Prefix;
 /** Rust field type: `usize`. */ public long Depth;
 /** Rust field type: `usize`. */ public long HiddenSize;
 /** Rust field type: `usize`. */ public long IntermediateSize;
 /** Rust field type: `usize`. */ public long NumHeads;
 /** Rust field type: `usize`. */ public long HeadDim;
 /** Rust field type: `usize`. */ public long InChannels;
 /** Rust field type: `usize`. */ public long PatchSize;
 /** Rust field type: `usize`. */ public long TemporalPatchSize;
 /** Rust field type: `usize`. */ public long SpatialMergeSize;
 /** Rust field type: `usize`. */ public long NumPositionEmbeddings;
 /** Rust field type: `usize`. */ public long NumGridPerSide;
 /** Rust field type: `usize`. */ public long OutHiddenSize;
 /** Rust field type: `u32`. */ public int VisionStartTokenId;
 /** Rust field type: `u32`. */ public int VisionEndTokenId;
 /** Rust field type: `u32`. */ public int ImageTokenId;
 /** Rust field type: `usize`. */ public long MinPixels;
 /** Rust field type: `usize`. */ public long MaxPixels;
 /** Rust field type: `[f32; 3]`. */ public float[] ImageMean;
 /** Rust field type: `[f32; 3]`. */ public float[] ImageStd;
 /** Rust field type: `[usize; 3]`. */ public long[] MropeSection;
 /** Rust field type: `bool`. */ public boolean MropeInterleaved;
 /** Rust field type: `usize`. */ public long RotaryPairs;
 public VisionConfig(){}
 public VisionConfig(String p0, long p1, long p2, long p3, long p4, long p5, long p6, long p7, long p8, long p9, long p10, long p11, long p12, int p13, int p14, int p15, long p16, long p17, float[] p18, float[] p19, long[] p20, boolean p21, long p22){
  this.Prefix=p0;
  this.Depth=p1;
  this.HiddenSize=p2;
  this.IntermediateSize=p3;
  this.NumHeads=p4;
  this.HeadDim=p5;
  this.InChannels=p6;
  this.PatchSize=p7;
  this.TemporalPatchSize=p8;
  this.SpatialMergeSize=p9;
  this.NumPositionEmbeddings=p10;
  this.NumGridPerSide=p11;
  this.OutHiddenSize=p12;
  this.VisionStartTokenId=p13;
  this.VisionEndTokenId=p14;
  this.ImageTokenId=p15;
  this.MinPixels=p16;
  this.MaxPixels=p17;
  this.ImageMean=p18;
  this.ImageStd=p19;
  this.MropeSection=p20;
  this.MropeInterleaved=p21;
  this.RotaryPairs=p22;
 }
 public String GetPrefix(){return Prefix;} public void SetPrefix(String v){this.Prefix=v;}
 public long GetDepth(){return Depth;} public void SetDepth(long v){this.Depth=v;}
 public long GetHiddenSize(){return HiddenSize;} public void SetHiddenSize(long v){this.HiddenSize=v;}
 public long GetIntermediateSize(){return IntermediateSize;} public void SetIntermediateSize(long v){this.IntermediateSize=v;}
 public long GetNumHeads(){return NumHeads;} public void SetNumHeads(long v){this.NumHeads=v;}
 public long GetHeadDim(){return HeadDim;} public void SetHeadDim(long v){this.HeadDim=v;}
 public long GetInChannels(){return InChannels;} public void SetInChannels(long v){this.InChannels=v;}
 public long GetPatchSize(){return PatchSize;} public void SetPatchSize(long v){this.PatchSize=v;}
 public long GetTemporalPatchSize(){return TemporalPatchSize;} public void SetTemporalPatchSize(long v){this.TemporalPatchSize=v;}
 public long GetSpatialMergeSize(){return SpatialMergeSize;} public void SetSpatialMergeSize(long v){this.SpatialMergeSize=v;}
 public long GetNumPositionEmbeddings(){return NumPositionEmbeddings;} public void SetNumPositionEmbeddings(long v){this.NumPositionEmbeddings=v;}
 public long GetNumGridPerSide(){return NumGridPerSide;} public void SetNumGridPerSide(long v){this.NumGridPerSide=v;}
 public long GetOutHiddenSize(){return OutHiddenSize;} public void SetOutHiddenSize(long v){this.OutHiddenSize=v;}
 public int GetVisionStartTokenId(){return VisionStartTokenId;} public void SetVisionStartTokenId(int v){this.VisionStartTokenId=v;}
 public int GetVisionEndTokenId(){return VisionEndTokenId;} public void SetVisionEndTokenId(int v){this.VisionEndTokenId=v;}
 public int GetImageTokenId(){return ImageTokenId;} public void SetImageTokenId(int v){this.ImageTokenId=v;}
 public long GetMinPixels(){return MinPixels;} public void SetMinPixels(long v){this.MinPixels=v;}
 public long GetMaxPixels(){return MaxPixels;} public void SetMaxPixels(long v){this.MaxPixels=v;}
 public float[] GetImageMean(){return ImageMean;} public void SetImageMean(float[] v){this.ImageMean=v;}
 public float[] GetImageStd(){return ImageStd;} public void SetImageStd(float[] v){this.ImageStd=v;}
 public long[] GetMropeSection(){return MropeSection;} public void SetMropeSection(long[] v){this.MropeSection=v;}
 public boolean GetMropeInterleaved(){return MropeInterleaved;} public void SetMropeInterleaved(boolean v){this.MropeInterleaved=v;}
 public long GetRotaryPairs(){return RotaryPairs;} public void SetRotaryPairs(long v){this.RotaryPairs=v;}
}
