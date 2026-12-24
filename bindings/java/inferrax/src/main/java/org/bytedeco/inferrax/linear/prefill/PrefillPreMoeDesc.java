package org.bytedeco.inferrax.linear.prefill;
import org.bytedeco.inferrax.qwen4.Ple;
import org.bytedeco.inferrax.linear.NativeProjection;
import org.bytedeco.inferrax.linear.attention.QsaShape;
import org.bytedeco.inferrax.linear.attention.Shape;
/** Transpiled from Rust `src/linear/prefill.rs` struct PrefillPreMoeDesc (full field-for-field transpilation). */
public final class PrefillPreMoeDesc {
 /** Rust field type: `*mut *mut c_void`. */ public long AttnState;
 /** Rust field type: `*mut u32`. */ public long QkSlot;
 /** Rust field type: `Shape`. */ public Shape Shape;
 /** Rust field type: `*const f32`. */ public long AttnWeights;
 /** Rust field type: `*mut c_void`. */ public long AttnWeightsBuf;
 /** Rust field type: `usize`. */ public long AttnWeightCount;
 /** Rust field type: `[NativeProjection; 5]`. */ public NativeProjection[] AttnJobs;
 /** Rust field type: `[NativeProjection; 3]`. */ public NativeProjection[] HcAttn;
 /** Rust field type: `[NativeProjection; 3]`. */ public NativeProjection[] HcMlp;
 /** Rust field type: `[NativeProjection; 2]`. */ public NativeProjection[] RouterJobs;
 /** Rust field type: `[*mut c_void; 2]`. */ public long[] HcNormBuf;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `u32`. */ public int Experts;
 /** Rust field type: `u32`. */ public int TopK;
 /** Rust field type: `u32`. */ public int Normalize;
 /** Rust field type: `*const PrefillPleDesc`. */ public long Ple;
 /** Rust field type: `QsaShape`. */ public QsaShape Qsa;
 /** Rust field type: `*mut *mut c_void`. */ public long QsaRawState;
 /** Rust field type: `*mut *mut c_void`. */ public long QsaBlockState;
 /** Rust field type: `*const u32`. */ public long MropePos;
 /** Rust field type: `*const u32`. */ public long QsaBlkMropePos;
 /** Rust field type: `u64`. */ public long MropeAxisLo;
 /** Rust field type: `u64`. */ public long MropeAxisHi;
 public PrefillPreMoeDesc(){}
 public PrefillPreMoeDesc(long p0, long p1, Shape p2, long p3, long p4, long p5, NativeProjection[] p6, NativeProjection[] p7, NativeProjection[] p8, NativeProjection[] p9, long[] p10, float p11, int p12, int p13, int p14, long p15, QsaShape p16, long p17, long p18, long p19, long p20, long p21, long p22){
  this.AttnState=p0;
  this.QkSlot=p1;
  this.Shape=p2;
  this.AttnWeights=p3;
  this.AttnWeightsBuf=p4;
  this.AttnWeightCount=p5;
  this.AttnJobs=p6;
  this.HcAttn=p7;
  this.HcMlp=p8;
  this.RouterJobs=p9;
  this.HcNormBuf=p10;
  this.Eps=p11;
  this.Experts=p12;
  this.TopK=p13;
  this.Normalize=p14;
  this.Ple=p15;
  this.Qsa=p16;
  this.QsaRawState=p17;
  this.QsaBlockState=p18;
  this.MropePos=p19;
  this.QsaBlkMropePos=p20;
  this.MropeAxisLo=p21;
  this.MropeAxisHi=p22;
 }
 public long GetAttnState(){return AttnState;} public void SetAttnState(long v){this.AttnState=v;}
 public long GetQkSlot(){return QkSlot;} public void SetQkSlot(long v){this.QkSlot=v;}
 public Shape GetShape(){return Shape;} public void SetShape(Shape v){this.Shape=v;}
 public long GetAttnWeights(){return AttnWeights;} public void SetAttnWeights(long v){this.AttnWeights=v;}
 public long GetAttnWeightsBuf(){return AttnWeightsBuf;} public void SetAttnWeightsBuf(long v){this.AttnWeightsBuf=v;}
 public long GetAttnWeightCount(){return AttnWeightCount;} public void SetAttnWeightCount(long v){this.AttnWeightCount=v;}
 public NativeProjection[] GetAttnJobs(){return AttnJobs;} public void SetAttnJobs(NativeProjection[] v){this.AttnJobs=v;}
 public NativeProjection[] GetHcAttn(){return HcAttn;} public void SetHcAttn(NativeProjection[] v){this.HcAttn=v;}
 public NativeProjection[] GetHcMlp(){return HcMlp;} public void SetHcMlp(NativeProjection[] v){this.HcMlp=v;}
 public NativeProjection[] GetRouterJobs(){return RouterJobs;} public void SetRouterJobs(NativeProjection[] v){this.RouterJobs=v;}
 public long[] GetHcNormBuf(){return HcNormBuf;} public void SetHcNormBuf(long[] v){this.HcNormBuf=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public int GetExperts(){return Experts;} public void SetExperts(int v){this.Experts=v;}
 public int GetTopK(){return TopK;} public void SetTopK(int v){this.TopK=v;}
 public int GetNormalize(){return Normalize;} public void SetNormalize(int v){this.Normalize=v;}
 public long GetPle(){return Ple;} public void SetPle(long v){this.Ple=v;}
 public QsaShape GetQsa(){return Qsa;} public void SetQsa(QsaShape v){this.Qsa=v;}
 public long GetQsaRawState(){return QsaRawState;} public void SetQsaRawState(long v){this.QsaRawState=v;}
 public long GetQsaBlockState(){return QsaBlockState;} public void SetQsaBlockState(long v){this.QsaBlockState=v;}
 public long GetMropePos(){return MropePos;} public void SetMropePos(long v){this.MropePos=v;}
 public long GetQsaBlkMropePos(){return QsaBlkMropePos;} public void SetQsaBlkMropePos(long v){this.QsaBlkMropePos=v;}
 public long GetMropeAxisLo(){return MropeAxisLo;} public void SetMropeAxisLo(long v){this.MropeAxisLo=v;}
 public long GetMropeAxisHi(){return MropeAxisHi;} public void SetMropeAxisHi(long v){this.MropeAxisHi=v;}
}
