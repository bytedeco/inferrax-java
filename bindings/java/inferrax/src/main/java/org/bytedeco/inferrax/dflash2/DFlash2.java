package org.bytedeco.inferrax.dflash2;
import org.bytedeco.inferrax.Range;
/** Transpiled from Rust `src/dflash2.rs` struct DFlash2 (full field-for-field transpilation). */
public final class DFlash2 {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `*mut c_void`. */ public long LinearPtr;
 /** Rust field type: `NativeConfig`. */ public NativeConfig Cfg;
 /** Rust field type: `Vec<usize>`. */ public long[] TargetLayerIds;
 /** Rust field type: `usize`. */ public long VocabSize;
 /** Rust field type: `u32`. */ public int MaskTokenId;
 /** Rust field type: `&'static str`. */ public String EmbedBase;
 /** Rust field type: `&'static str`. */ public String HeadBase;
 /** Rust field type: `Option<usize>`. */ public Long EmbedId;
 /** Rust field type: `Option<usize>`. */ public Long HeadId;
 /** Rust field type: `Vec<f32>`. */ public float[] MaskEmbedding;
 /** Rust field type: `Mmap`. */ public byte[] Mmap;
 /** Rust field type: `Range<usize>`. */ public long[] PredCb;
 /** Rust field type: `Range<usize>`. */ public long[] SuccCb;
 /** Rust field type: `bool`. */ public boolean UseSelector;
 /** Rust field type: `bool`. */ public boolean VocabSubset;
 /** Rust field type: `bool`. */ public boolean ThroughputSizing;
 /** Rust field type: `f32`. */ public float MinCumProb;
 /** Rust field type: `usize`. */ public long MinDrafts;
 /** Rust field type: `usize`. */ public long WeightBytes;
 /** Rust field type: `Cell<usize>`. */ public long Calls;
 /** Rust field type: `Cell<usize>`. */ public long IngestTokens;
 /** Rust field type: `Cell<usize>`. */ public long DraftedTokens;
 /** Rust field type: `Cell<f64>`. */ public double TotalMs;
 public DFlash2(){}
 public DFlash2(long p0, long p1, NativeConfig p2, long[] p3, long p4, int p5, String p6, String p7, Long p8, Long p9, float[] p10, byte[] p11, long[] p12, long[] p13, boolean p14, boolean p15, boolean p16, float p17, long p18, long p19, long p20, long p21, long p22, double p23){
  this.Handle=p0;
  this.LinearPtr=p1;
  this.Cfg=p2;
  this.TargetLayerIds=p3;
  this.VocabSize=p4;
  this.MaskTokenId=p5;
  this.EmbedBase=p6;
  this.HeadBase=p7;
  this.EmbedId=p8;
  this.HeadId=p9;
  this.MaskEmbedding=p10;
  this.Mmap=p11;
  this.PredCb=p12;
  this.SuccCb=p13;
  this.UseSelector=p14;
  this.VocabSubset=p15;
  this.ThroughputSizing=p16;
  this.MinCumProb=p17;
  this.MinDrafts=p18;
  this.WeightBytes=p19;
  this.Calls=p20;
  this.IngestTokens=p21;
  this.DraftedTokens=p22;
  this.TotalMs=p23;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public long GetLinearPtr(){return LinearPtr;} public void SetLinearPtr(long v){this.LinearPtr=v;}
 public NativeConfig GetCfg(){return Cfg;} public void SetCfg(NativeConfig v){this.Cfg=v;}
 public long[] GetTargetLayerIds(){return TargetLayerIds;} public void SetTargetLayerIds(long[] v){this.TargetLayerIds=v;}
 public long GetVocabSize(){return VocabSize;} public void SetVocabSize(long v){this.VocabSize=v;}
 public int GetMaskTokenId(){return MaskTokenId;} public void SetMaskTokenId(int v){this.MaskTokenId=v;}
 public String GetEmbedBase(){return EmbedBase;} public void SetEmbedBase(String v){this.EmbedBase=v;}
 public String GetHeadBase(){return HeadBase;} public void SetHeadBase(String v){this.HeadBase=v;}
 public Long GetEmbedId(){return EmbedId;} public void SetEmbedId(Long v){this.EmbedId=v;}
 public Long GetHeadId(){return HeadId;} public void SetHeadId(Long v){this.HeadId=v;}
 public float[] GetMaskEmbedding(){return MaskEmbedding;} public void SetMaskEmbedding(float[] v){this.MaskEmbedding=v;}
 public byte[] GetMmap(){return Mmap;} public void SetMmap(byte[] v){this.Mmap=v;}
 public long[] GetPredCb(){return PredCb;} public void SetPredCb(long[] v){this.PredCb=v;}
 public long[] GetSuccCb(){return SuccCb;} public void SetSuccCb(long[] v){this.SuccCb=v;}
 public boolean GetUseSelector(){return UseSelector;} public void SetUseSelector(boolean v){this.UseSelector=v;}
 public boolean GetVocabSubset(){return VocabSubset;} public void SetVocabSubset(boolean v){this.VocabSubset=v;}
 public boolean GetThroughputSizing(){return ThroughputSizing;} public void SetThroughputSizing(boolean v){this.ThroughputSizing=v;}
 public float GetMinCumProb(){return MinCumProb;} public void SetMinCumProb(float v){this.MinCumProb=v;}
 public long GetMinDrafts(){return MinDrafts;} public void SetMinDrafts(long v){this.MinDrafts=v;}
 public long GetWeightBytes(){return WeightBytes;} public void SetWeightBytes(long v){this.WeightBytes=v;}
 public long GetCalls(){return Calls;} public void SetCalls(long v){this.Calls=v;}
 public long GetIngestTokens(){return IngestTokens;} public void SetIngestTokens(long v){this.IngestTokens=v;}
 public long GetDraftedTokens(){return DraftedTokens;} public void SetDraftedTokens(long v){this.DraftedTokens=v;}
 public double GetTotalMs(){return TotalMs;} public void SetTotalMs(double v){this.TotalMs=v;}
}
