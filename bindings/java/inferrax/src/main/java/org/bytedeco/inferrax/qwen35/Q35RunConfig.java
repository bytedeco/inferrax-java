package org.bytedeco.inferrax.qwen35;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/qwen35.rs` struct Q35RunConfig (full field-for-field transpilation). */
public final class Q35RunConfig {
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int Inter;
 /** Rust field type: `u32`. */ public int Vocab;
 /** Rust field type: `u32`. */ public int Nq;
 /** Rust field type: `u32`. */ public int Nk;
 /** Rust field type: `u32`. */ public int HeadDim;
 /** Rust field type: `u32`. */ public int Rotary;
 /** Rust field type: `u32`. */ public int LinearNk;
 /** Rust field type: `u32`. */ public int LinearNv;
 /** Rust field type: `u32`. */ public int LinearDk;
 /** Rust field type: `u32`. */ public int LinearDv;
 /** Rust field type: `u32`. */ public int ConvKernel;
 /** Rust field type: `u32`. */ public int LinearSigmoidGate;
 /** Rust field type: `u32`. */ public int BasePos;
 /** Rust field type: `u32`. */ public int KvFp16;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float NormOffset;
 /** Rust field type: `f32`. */ public float RopeTheta;
 /** Rust field type: `*mut c_void`. */ public long SignsBuf;
 /** Rust field type: `u32`. */ public int HadamardBlock;
 /** Rust field type: `u32`. */ public int SignOffHidden;
 /** Rust field type: `u32`. */ public int SignOffAttn;
 /** Rust field type: `u32`. */ public int SignOffInter;
 /** Rust field type: `*mut c_void`. */ public long FinalNormBuf;
 /** Rust field type: `u32`. */ public int FinalNormOff;
 /** Rust field type: `u32`. */ public int DoGreedy;
 /** Rust field type: `i32`. */ public int RopeDelta;
 /** Rust field type: `*const u32`. */ public long MropePos;
 /** Rust field type: `u64`. */ public long MropeAxisLo;
 /** Rust field type: `u64`. */ public long MropeAxisHi;
 /** Rust field type: `NativeProjection`. */ public NativeProjection LmHead;
 public Q35RunConfig(){}
 public Q35RunConfig(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, float p15, float p16, float p17, long p18, int p19, int p20, int p21, int p22, long p23, int p24, int p25, int p26, long p27, long p28, long p29, NativeProjection p30){
  this.Hidden=p0;
  this.Inter=p1;
  this.Vocab=p2;
  this.Nq=p3;
  this.Nk=p4;
  this.HeadDim=p5;
  this.Rotary=p6;
  this.LinearNk=p7;
  this.LinearNv=p8;
  this.LinearDk=p9;
  this.LinearDv=p10;
  this.ConvKernel=p11;
  this.LinearSigmoidGate=p12;
  this.BasePos=p13;
  this.KvFp16=p14;
  this.Eps=p15;
  this.NormOffset=p16;
  this.RopeTheta=p17;
  this.SignsBuf=p18;
  this.HadamardBlock=p19;
  this.SignOffHidden=p20;
  this.SignOffAttn=p21;
  this.SignOffInter=p22;
  this.FinalNormBuf=p23;
  this.FinalNormOff=p24;
  this.DoGreedy=p25;
  this.RopeDelta=p26;
  this.MropePos=p27;
  this.MropeAxisLo=p28;
  this.MropeAxisHi=p29;
  this.LmHead=p30;
 }
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetInter(){return Inter;} public void SetInter(int v){this.Inter=v;}
 public int GetVocab(){return Vocab;} public void SetVocab(int v){this.Vocab=v;}
 public int GetNq(){return Nq;} public void SetNq(int v){this.Nq=v;}
 public int GetNk(){return Nk;} public void SetNk(int v){this.Nk=v;}
 public int GetHeadDim(){return HeadDim;} public void SetHeadDim(int v){this.HeadDim=v;}
 public int GetRotary(){return Rotary;} public void SetRotary(int v){this.Rotary=v;}
 public int GetLinearNk(){return LinearNk;} public void SetLinearNk(int v){this.LinearNk=v;}
 public int GetLinearNv(){return LinearNv;} public void SetLinearNv(int v){this.LinearNv=v;}
 public int GetLinearDk(){return LinearDk;} public void SetLinearDk(int v){this.LinearDk=v;}
 public int GetLinearDv(){return LinearDv;} public void SetLinearDv(int v){this.LinearDv=v;}
 public int GetConvKernel(){return ConvKernel;} public void SetConvKernel(int v){this.ConvKernel=v;}
 public int GetLinearSigmoidGate(){return LinearSigmoidGate;} public void SetLinearSigmoidGate(int v){this.LinearSigmoidGate=v;}
 public int GetBasePos(){return BasePos;} public void SetBasePos(int v){this.BasePos=v;}
 public int GetKvFp16(){return KvFp16;} public void SetKvFp16(int v){this.KvFp16=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetNormOffset(){return NormOffset;} public void SetNormOffset(float v){this.NormOffset=v;}
 public float GetRopeTheta(){return RopeTheta;} public void SetRopeTheta(float v){this.RopeTheta=v;}
 public long GetSignsBuf(){return SignsBuf;} public void SetSignsBuf(long v){this.SignsBuf=v;}
 public int GetHadamardBlock(){return HadamardBlock;} public void SetHadamardBlock(int v){this.HadamardBlock=v;}
 public int GetSignOffHidden(){return SignOffHidden;} public void SetSignOffHidden(int v){this.SignOffHidden=v;}
 public int GetSignOffAttn(){return SignOffAttn;} public void SetSignOffAttn(int v){this.SignOffAttn=v;}
 public int GetSignOffInter(){return SignOffInter;} public void SetSignOffInter(int v){this.SignOffInter=v;}
 public long GetFinalNormBuf(){return FinalNormBuf;} public void SetFinalNormBuf(long v){this.FinalNormBuf=v;}
 public int GetFinalNormOff(){return FinalNormOff;} public void SetFinalNormOff(int v){this.FinalNormOff=v;}
 public int GetDoGreedy(){return DoGreedy;} public void SetDoGreedy(int v){this.DoGreedy=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
 public long GetMropePos(){return MropePos;} public void SetMropePos(long v){this.MropePos=v;}
 public long GetMropeAxisLo(){return MropeAxisLo;} public void SetMropeAxisLo(long v){this.MropeAxisLo=v;}
 public long GetMropeAxisHi(){return MropeAxisHi;} public void SetMropeAxisHi(long v){this.MropeAxisHi=v;}
 public NativeProjection GetLmHead(){return LmHead;} public void SetLmHead(NativeProjection v){this.LmHead=v;}
}
