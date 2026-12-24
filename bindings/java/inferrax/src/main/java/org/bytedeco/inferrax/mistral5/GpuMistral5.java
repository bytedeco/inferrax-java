package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/mistral5.rs` struct GpuMistral5 (full field-for-field transpilation). */
public final class GpuMistral5 {
 /** Rust field type: `*mut c_void`. */ public long Pool;
 /** Rust field type: `Vec<GpuLayer>`. */ public GpuLayer[] Layers;
 /** Rust field type: `bool`. */ public boolean HasIndexer;
 /** Rust field type: `usize`. */ public long IdxHeads;
 /** Rust field type: `usize`. */ public long IdxDim;
 /** Rust field type: `Rc<Packed>`. */ public Packed ReadoutAux;
 /** Rust field type: `u32`. */ public int ReadoutLogitOff;
 /** Rust field type: `u32`. */ public int ReadoutNormOff;
 /** Rust field type: `usize`. */ public long EmbedId;
 /** Rust field type: `Option<usize>`. */ public Long LmHeadId;
 /** Rust field type: `usize`. */ public long DenseInter;
 /** Rust field type: `usize`. */ public long MoeInter;
 /** Rust field type: `u32`. */ public int ExpertBits;
 /** Rust field type: `usize`. */ public long MaxTile;
 /** Rust field type: `Option<GpuMtp>`. */ public GpuMtp Mtp;
 /** Rust field type: `Option<usize>`. */ public Long PendingGdpRestore;
 /** Rust field type: `Vec<f32>`. */ public float[] StreamsBuf;
 /** Rust field type: `Vec<u32>`. */ public int[] StatusBuf;
 /** Rust field type: `Vec<u32>`. */ public int[] IdsBuf;
 /** Rust field type: `Vec<f32>`. */ public float[] FinalBuf;
 public GpuMistral5(){}
 public GpuMistral5(long p0, GpuLayer[] p1, boolean p2, long p3, long p4, Packed p5, int p6, int p7, long p8, Long p9, long p10, long p11, int p12, long p13, GpuMtp p14, Long p15, float[] p16, int[] p17, int[] p18, float[] p19){
  this.Pool=p0;
  this.Layers=p1;
  this.HasIndexer=p2;
  this.IdxHeads=p3;
  this.IdxDim=p4;
  this.ReadoutAux=p5;
  this.ReadoutLogitOff=p6;
  this.ReadoutNormOff=p7;
  this.EmbedId=p8;
  this.LmHeadId=p9;
  this.DenseInter=p10;
  this.MoeInter=p11;
  this.ExpertBits=p12;
  this.MaxTile=p13;
  this.Mtp=p14;
  this.PendingGdpRestore=p15;
  this.StreamsBuf=p16;
  this.StatusBuf=p17;
  this.IdsBuf=p18;
  this.FinalBuf=p19;
 }
 public long GetPool(){return Pool;} public void SetPool(long v){this.Pool=v;}
 public GpuLayer[] GetLayers(){return Layers;} public void SetLayers(GpuLayer[] v){this.Layers=v;}
 public boolean GetHasIndexer(){return HasIndexer;} public void SetHasIndexer(boolean v){this.HasIndexer=v;}
 public long GetIdxHeads(){return IdxHeads;} public void SetIdxHeads(long v){this.IdxHeads=v;}
 public long GetIdxDim(){return IdxDim;} public void SetIdxDim(long v){this.IdxDim=v;}
 public Packed GetReadoutAux(){return ReadoutAux;} public void SetReadoutAux(Packed v){this.ReadoutAux=v;}
 public int GetReadoutLogitOff(){return ReadoutLogitOff;} public void SetReadoutLogitOff(int v){this.ReadoutLogitOff=v;}
 public int GetReadoutNormOff(){return ReadoutNormOff;} public void SetReadoutNormOff(int v){this.ReadoutNormOff=v;}
 public long GetEmbedId(){return EmbedId;} public void SetEmbedId(long v){this.EmbedId=v;}
 public Long GetLmHeadId(){return LmHeadId;} public void SetLmHeadId(Long v){this.LmHeadId=v;}
 public long GetDenseInter(){return DenseInter;} public void SetDenseInter(long v){this.DenseInter=v;}
 public long GetMoeInter(){return MoeInter;} public void SetMoeInter(long v){this.MoeInter=v;}
 public int GetExpertBits(){return ExpertBits;} public void SetExpertBits(int v){this.ExpertBits=v;}
 public long GetMaxTile(){return MaxTile;} public void SetMaxTile(long v){this.MaxTile=v;}
 public GpuMtp GetMtp(){return Mtp;} public void SetMtp(GpuMtp v){this.Mtp=v;}
 public Long GetPendingGdpRestore(){return PendingGdpRestore;} public void SetPendingGdpRestore(Long v){this.PendingGdpRestore=v;}
 public float[] GetStreamsBuf(){return StreamsBuf;} public void SetStreamsBuf(float[] v){this.StreamsBuf=v;}
 public int[] GetStatusBuf(){return StatusBuf;} public void SetStatusBuf(int[] v){this.StatusBuf=v;}
 public int[] GetIdsBuf(){return IdsBuf;} public void SetIdsBuf(int[] v){this.IdsBuf=v;}
 public float[] GetFinalBuf(){return FinalBuf;} public void SetFinalBuf(float[] v){this.FinalBuf=v;}
}
