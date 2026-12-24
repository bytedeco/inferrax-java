package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/mistral5.rs` struct M5RunConfig (full field-for-field transpilation). */
public final class M5RunConfig {
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int ExpertBits;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float MaxForget;
 /** Rust field type: `f32`. */ public float ClampScale;
 /** Rust field type: `f32`. */ public float RoutedScale;
 /** Rust field type: `u32`. */ public int Heads;
 /** Rust field type: `u32`. */ public int Dim;
 /** Rust field type: `u32`. */ public int IdxHeads;
 /** Rust field type: `u32`. */ public int IdxDim;
 /** Rust field type: `u32`. */ public int IdxTopk;
 /** Rust field type: `f32`. */ public float IdxEps;
 /** Rust field type: `u32`. */ public int LinearHeads;
 /** Rust field type: `u32`. */ public int Dk;
 /** Rust field type: `u32`. */ public int Dv;
 /** Rust field type: `u32`. */ public int Steps;
 /** Rust field type: `u32`. */ public int KernelSize;
 /** Rust field type: `u32`. */ public int Channels;
 /** Rust field type: `u32`. */ public int Experts;
 /** Rust field type: `u32`. */ public int TopK;
 /** Rust field type: `u32`. */ public int Latent;
 /** Rust field type: `u32`. */ public int MoeInter;
 /** Rust field type: `u32`. */ public int DenseInter;
 /** Rust field type: `u32`. */ public int BasePos;
 /** Rust field type: `u32`. */ public int KvFp16;
 /** Rust field type: `*mut c_void`. */ public long ReadoutAuxBuf;
 /** Rust field type: `u32`. */ public int ReadoutLogitOff;
 /** Rust field type: `u32`. */ public int ReadoutNormOff;
 /** Rust field type: `NativeProjection`. */ public NativeProjection LmHead;
 /** Rust field type: `u32`. */ public int DoReadout;
 /** Rust field type: `u32`. */ public int DoGreedy;
 /** Rust field type: `u32`. */ public int GreedyLastOnly;
 /** Rust field type: `u32`. */ public int RecordGdpSnaps;
 /** Rust field type: `u32`. */ public int RestoreGdpSnapIdx;
 public M5RunConfig(){}
 public M5RunConfig(int p0, int p1, float p2, float p3, float p4, float p5, int p6, int p7, int p8, int p9, int p10, float p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, long p25, int p26, int p27, NativeProjection p28, int p29, int p30, int p31, int p32, int p33){
  this.Hidden=p0;
  this.ExpertBits=p1;
  this.Eps=p2;
  this.MaxForget=p3;
  this.ClampScale=p4;
  this.RoutedScale=p5;
  this.Heads=p6;
  this.Dim=p7;
  this.IdxHeads=p8;
  this.IdxDim=p9;
  this.IdxTopk=p10;
  this.IdxEps=p11;
  this.LinearHeads=p12;
  this.Dk=p13;
  this.Dv=p14;
  this.Steps=p15;
  this.KernelSize=p16;
  this.Channels=p17;
  this.Experts=p18;
  this.TopK=p19;
  this.Latent=p20;
  this.MoeInter=p21;
  this.DenseInter=p22;
  this.BasePos=p23;
  this.KvFp16=p24;
  this.ReadoutAuxBuf=p25;
  this.ReadoutLogitOff=p26;
  this.ReadoutNormOff=p27;
  this.LmHead=p28;
  this.DoReadout=p29;
  this.DoGreedy=p30;
  this.GreedyLastOnly=p31;
  this.RecordGdpSnaps=p32;
  this.RestoreGdpSnapIdx=p33;
 }
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetExpertBits(){return ExpertBits;} public void SetExpertBits(int v){this.ExpertBits=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetMaxForget(){return MaxForget;} public void SetMaxForget(float v){this.MaxForget=v;}
 public float GetClampScale(){return ClampScale;} public void SetClampScale(float v){this.ClampScale=v;}
 public float GetRoutedScale(){return RoutedScale;} public void SetRoutedScale(float v){this.RoutedScale=v;}
 public int GetHeads(){return Heads;} public void SetHeads(int v){this.Heads=v;}
 public int GetDim(){return Dim;} public void SetDim(int v){this.Dim=v;}
 public int GetIdxHeads(){return IdxHeads;} public void SetIdxHeads(int v){this.IdxHeads=v;}
 public int GetIdxDim(){return IdxDim;} public void SetIdxDim(int v){this.IdxDim=v;}
 public int GetIdxTopk(){return IdxTopk;} public void SetIdxTopk(int v){this.IdxTopk=v;}
 public float GetIdxEps(){return IdxEps;} public void SetIdxEps(float v){this.IdxEps=v;}
 public int GetLinearHeads(){return LinearHeads;} public void SetLinearHeads(int v){this.LinearHeads=v;}
 public int GetDk(){return Dk;} public void SetDk(int v){this.Dk=v;}
 public int GetDv(){return Dv;} public void SetDv(int v){this.Dv=v;}
 public int GetSteps(){return Steps;} public void SetSteps(int v){this.Steps=v;}
 public int GetKernelSize(){return KernelSize;} public void SetKernelSize(int v){this.KernelSize=v;}
 public int GetChannels(){return Channels;} public void SetChannels(int v){this.Channels=v;}
 public int GetExperts(){return Experts;} public void SetExperts(int v){this.Experts=v;}
 public int GetTopK(){return TopK;} public void SetTopK(int v){this.TopK=v;}
 public int GetLatent(){return Latent;} public void SetLatent(int v){this.Latent=v;}
 public int GetMoeInter(){return MoeInter;} public void SetMoeInter(int v){this.MoeInter=v;}
 public int GetDenseInter(){return DenseInter;} public void SetDenseInter(int v){this.DenseInter=v;}
 public int GetBasePos(){return BasePos;} public void SetBasePos(int v){this.BasePos=v;}
 public int GetKvFp16(){return KvFp16;} public void SetKvFp16(int v){this.KvFp16=v;}
 public long GetReadoutAuxBuf(){return ReadoutAuxBuf;} public void SetReadoutAuxBuf(long v){this.ReadoutAuxBuf=v;}
 public int GetReadoutLogitOff(){return ReadoutLogitOff;} public void SetReadoutLogitOff(int v){this.ReadoutLogitOff=v;}
 public int GetReadoutNormOff(){return ReadoutNormOff;} public void SetReadoutNormOff(int v){this.ReadoutNormOff=v;}
 public NativeProjection GetLmHead(){return LmHead;} public void SetLmHead(NativeProjection v){this.LmHead=v;}
 public int GetDoReadout(){return DoReadout;} public void SetDoReadout(int v){this.DoReadout=v;}
 public int GetDoGreedy(){return DoGreedy;} public void SetDoGreedy(int v){this.DoGreedy=v;}
 public int GetGreedyLastOnly(){return GreedyLastOnly;} public void SetGreedyLastOnly(int v){this.GreedyLastOnly=v;}
 public int GetRecordGdpSnaps(){return RecordGdpSnaps;} public void SetRecordGdpSnaps(int v){this.RecordGdpSnaps=v;}
 public int GetRestoreGdpSnapIdx(){return RestoreGdpSnapIdx;} public void SetRestoreGdpSnapIdx(int v){this.RestoreGdpSnapIdx=v;}
}
