package org.bytedeco.inferrax.qwen35;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/qwen35.rs` struct GpuQwen35 (full field-for-field transpilation). */
public final class GpuQwen35 {
 /** Rust field type: `*mut c_void`. */ public long Pool;
 /** Rust field type: `Vec<GpuQ35Layer>`. */ public GpuQ35Layer[] Layers;
 /** Rust field type: `usize`. */ public long EmbedId;
 /** Rust field type: `String`. */ public String EmbedBase;
 /** Rust field type: `usize`. */ public long HeadId;
 /** Rust field type: `String`. */ public String HeadBase;
 /** Rust field type: `Rc<Packed>`. */ public Packed FinalNormBuf;
 /** Rust field type: `Option<Rc<Packed>>`. */ public Packed SignsBuf;
 /** Rust field type: `u32`. */ public int HadamardBlock;
 /** Rust field type: `u32`. */ public int SignOffHidden;
 /** Rust field type: `u32`. */ public int SignOffAttn;
 /** Rust field type: `u32`. */ public int SignOffInter;
 /** Rust field type: `usize`. */ public long Hidden;
 /** Rust field type: `usize`. */ public long Inter;
 /** Rust field type: `usize`. */ public long Vocab;
 /** Rust field type: `usize`. */ public long Nq;
 /** Rust field type: `usize`. */ public long Nk;
 /** Rust field type: `usize`. */ public long HeadDim;
 /** Rust field type: `usize`. */ public long Rotary;
 /** Rust field type: `f32`. */ public float RopeTheta;
 /** Rust field type: `usize`. */ public long LinearNk;
 /** Rust field type: `usize`. */ public long LinearNv;
 /** Rust field type: `usize`. */ public long LinearDk;
 /** Rust field type: `usize`. */ public long LinearDv;
 /** Rust field type: `usize`. */ public long ConvKernel;
 /** Rust field type: `bool`. */ public boolean LinearSigmoidGate;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float NormOffset;
 /** Rust field type: `i32`. */ public int RopeDelta;
 /** Rust field type: `Vec<f32>`. */ public float[] XScratch;
 /** Rust field type: `Vec<f32>`. */ public float[] RowScratch;
 public GpuQwen35(){}
 public GpuQwen35(long p0, GpuQ35Layer[] p1, long p2, String p3, long p4, String p5, Packed p6, Packed p7, int p8, int p9, int p10, int p11, long p12, long p13, long p14, long p15, long p16, long p17, long p18, float p19, long p20, long p21, long p22, long p23, long p24, boolean p25, float p26, float p27, int p28, float[] p29, float[] p30){
  this.Pool=p0;
  this.Layers=p1;
  this.EmbedId=p2;
  this.EmbedBase=p3;
  this.HeadId=p4;
  this.HeadBase=p5;
  this.FinalNormBuf=p6;
  this.SignsBuf=p7;
  this.HadamardBlock=p8;
  this.SignOffHidden=p9;
  this.SignOffAttn=p10;
  this.SignOffInter=p11;
  this.Hidden=p12;
  this.Inter=p13;
  this.Vocab=p14;
  this.Nq=p15;
  this.Nk=p16;
  this.HeadDim=p17;
  this.Rotary=p18;
  this.RopeTheta=p19;
  this.LinearNk=p20;
  this.LinearNv=p21;
  this.LinearDk=p22;
  this.LinearDv=p23;
  this.ConvKernel=p24;
  this.LinearSigmoidGate=p25;
  this.Eps=p26;
  this.NormOffset=p27;
  this.RopeDelta=p28;
  this.XScratch=p29;
  this.RowScratch=p30;
 }
 public long GetPool(){return Pool;} public void SetPool(long v){this.Pool=v;}
 public GpuQ35Layer[] GetLayers(){return Layers;} public void SetLayers(GpuQ35Layer[] v){this.Layers=v;}
 public long GetEmbedId(){return EmbedId;} public void SetEmbedId(long v){this.EmbedId=v;}
 public String GetEmbedBase(){return EmbedBase;} public void SetEmbedBase(String v){this.EmbedBase=v;}
 public long GetHeadId(){return HeadId;} public void SetHeadId(long v){this.HeadId=v;}
 public String GetHeadBase(){return HeadBase;} public void SetHeadBase(String v){this.HeadBase=v;}
 public Packed GetFinalNormBuf(){return FinalNormBuf;} public void SetFinalNormBuf(Packed v){this.FinalNormBuf=v;}
 public Packed GetSignsBuf(){return SignsBuf;} public void SetSignsBuf(Packed v){this.SignsBuf=v;}
 public int GetHadamardBlock(){return HadamardBlock;} public void SetHadamardBlock(int v){this.HadamardBlock=v;}
 public int GetSignOffHidden(){return SignOffHidden;} public void SetSignOffHidden(int v){this.SignOffHidden=v;}
 public int GetSignOffAttn(){return SignOffAttn;} public void SetSignOffAttn(int v){this.SignOffAttn=v;}
 public int GetSignOffInter(){return SignOffInter;} public void SetSignOffInter(int v){this.SignOffInter=v;}
 public long GetHidden(){return Hidden;} public void SetHidden(long v){this.Hidden=v;}
 public long GetInter(){return Inter;} public void SetInter(long v){this.Inter=v;}
 public long GetVocab(){return Vocab;} public void SetVocab(long v){this.Vocab=v;}
 public long GetNq(){return Nq;} public void SetNq(long v){this.Nq=v;}
 public long GetNk(){return Nk;} public void SetNk(long v){this.Nk=v;}
 public long GetHeadDim(){return HeadDim;} public void SetHeadDim(long v){this.HeadDim=v;}
 public long GetRotary(){return Rotary;} public void SetRotary(long v){this.Rotary=v;}
 public float GetRopeTheta(){return RopeTheta;} public void SetRopeTheta(float v){this.RopeTheta=v;}
 public long GetLinearNk(){return LinearNk;} public void SetLinearNk(long v){this.LinearNk=v;}
 public long GetLinearNv(){return LinearNv;} public void SetLinearNv(long v){this.LinearNv=v;}
 public long GetLinearDk(){return LinearDk;} public void SetLinearDk(long v){this.LinearDk=v;}
 public long GetLinearDv(){return LinearDv;} public void SetLinearDv(long v){this.LinearDv=v;}
 public long GetConvKernel(){return ConvKernel;} public void SetConvKernel(long v){this.ConvKernel=v;}
 public boolean GetLinearSigmoidGate(){return LinearSigmoidGate;} public void SetLinearSigmoidGate(boolean v){this.LinearSigmoidGate=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetNormOffset(){return NormOffset;} public void SetNormOffset(float v){this.NormOffset=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
 public float[] GetXScratch(){return XScratch;} public void SetXScratch(float[] v){this.XScratch=v;}
 public float[] GetRowScratch(){return RowScratch;} public void SetRowScratch(float[] v){this.RowScratch=v;}
}
