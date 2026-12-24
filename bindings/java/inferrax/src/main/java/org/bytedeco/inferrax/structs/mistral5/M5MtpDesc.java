package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct M5MtpDesc (full field-for-field transpilation). */
public final class M5MtpDesc {
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int Heads;
 /** Rust field type: `u32`. */ public int Dim;
 /** Rust field type: `u32`. */ public int IdxHeads;
 /** Rust field type: `u32`. */ public int IdxDim;
 /** Rust field type: `u32`. */ public int IdxTopk;
 /** Rust field type: `u32`. */ public int HasIndexer;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float IdxEps;
 /** Rust field type: `f32`. */ public float ClampScale;
 /** Rust field type: `f32`. */ public float RoutedScale;
 /** Rust field type: `u32`. */ public int Experts;
 /** Rust field type: `u32`. */ public int TopK;
 /** Rust field type: `u32`. */ public int Latent;
 /** Rust field type: `u32`. */ public int MoeInter;
 /** Rust field type: `u32`. */ public int BasePos;
 /** Rust field type: `u32`. */ public int KvFp16;
 /** Rust field type: `u32`. */ public int DoGreedy;
 /** Rust field type: `*mut c_void`. */ public long AuxBuf;
 /** Rust field type: `*mut *mut c_void`. */ public long KvBuf;
 /** Rust field type: `*mut *mut c_void`. */ public long IdxKBuf;
 /** Rust field type: `u32`. */ public int NormEOff;
 /** Rust field type: `u32`. */ public int NormHOff;
 /** Rust field type: `u32`. */ public int InputNormOff;
 /** Rust field type: `u32`. */ public int ShortcutNormOff;
 /** Rust field type: `u32`. */ public int PostNormOff;
 /** Rust field type: `u32`. */ public int RoutedNormOff;
 /** Rust field type: `u32`. */ public int OutNormOff;
 /** Rust field type: `u32`. */ public int RouterBiasOff;
 /** Rust field type: `u32`. */ public int IdxQnormWOff;
 /** Rust field type: `u32`. */ public int IdxQnormBOff;
 /** Rust field type: `u32`. */ public int IdxKnormWOff;
 /** Rust field type: `u32`. */ public int IdxKnormBOff;
 /** Rust field type: `NativeProjection`. */ public Object EagleLinear;
 /** Rust field type: `NativeProjection`. */ public Object QkvProj;
 /** Rust field type: `NativeProjection`. */ public Object OProj;
 /** Rust field type: `NativeProjection`. */ public Object IdxWqB;
 /** Rust field type: `NativeProjection`. */ public Object IdxWk;
 /** Rust field type: `NativeProjection`. */ public Object IdxWproj;
 /** Rust field type: `NativeProjection`. */ public Object MoeGate;
 /** Rust field type: `NativeProjection`. */ public Object MoeDown;
 /** Rust field type: `NativeProjection`. */ public Object MoeUp;
 /** Rust field type: `NativeProjection`. */ public Object SharedW1;
 /** Rust field type: `NativeProjection`. */ public Object SharedW2;
 /** Rust field type: `NativeProjection`. */ public Object LmHead;
 /** Rust field type: `*mut c_void`. */ public long ExpertTableBuf;
 /** Rust field type: `*mut c_void`. */ public long EmbedWBuf;
 /** Rust field type: `usize`. */ public long EmbedWOff;
 /** Rust field type: `*mut c_void`. */ public long EmbedSBuf;
 /** Rust field type: `usize`. */ public long EmbedSOff;
 /** Rust field type: `*mut c_void`. */ public long EmbedBBuf;
 /** Rust field type: `usize`. */ public long EmbedBOff;
 /** Rust field type: `u32`. */ public int EmbedVocab;
 /** Rust field type: `u32`. */ public int EmbedPad;
 public M5MtpDesc(){}
 public M5MtpDesc(int p0, int p1, int p2, int p3, int p4, int p5, int p6, float p7, float p8, float p9, float p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17, long p18, long p19, long p20, int p21, int p22, int p23, int p24, int p25, int p26, int p27, int p28, int p29, int p30, int p31, int p32, Object p33, Object p34, Object p35, Object p36, Object p37, Object p38, Object p39, Object p40, Object p41, Object p42, Object p43, Object p44, long p45, long p46, long p47, long p48, long p49, long p50, long p51, int p52, int p53){
  this.Hidden=p0;
  this.Heads=p1;
  this.Dim=p2;
  this.IdxHeads=p3;
  this.IdxDim=p4;
  this.IdxTopk=p5;
  this.HasIndexer=p6;
  this.Eps=p7;
  this.IdxEps=p8;
  this.ClampScale=p9;
  this.RoutedScale=p10;
  this.Experts=p11;
  this.TopK=p12;
  this.Latent=p13;
  this.MoeInter=p14;
  this.BasePos=p15;
  this.KvFp16=p16;
  this.DoGreedy=p17;
  this.AuxBuf=p18;
  this.KvBuf=p19;
  this.IdxKBuf=p20;
  this.NormEOff=p21;
  this.NormHOff=p22;
  this.InputNormOff=p23;
  this.ShortcutNormOff=p24;
  this.PostNormOff=p25;
  this.RoutedNormOff=p26;
  this.OutNormOff=p27;
  this.RouterBiasOff=p28;
  this.IdxQnormWOff=p29;
  this.IdxQnormBOff=p30;
  this.IdxKnormWOff=p31;
  this.IdxKnormBOff=p32;
  this.EagleLinear=p33;
  this.QkvProj=p34;
  this.OProj=p35;
  this.IdxWqB=p36;
  this.IdxWk=p37;
  this.IdxWproj=p38;
  this.MoeGate=p39;
  this.MoeDown=p40;
  this.MoeUp=p41;
  this.SharedW1=p42;
  this.SharedW2=p43;
  this.LmHead=p44;
  this.ExpertTableBuf=p45;
  this.EmbedWBuf=p46;
  this.EmbedWOff=p47;
  this.EmbedSBuf=p48;
  this.EmbedSOff=p49;
  this.EmbedBBuf=p50;
  this.EmbedBOff=p51;
  this.EmbedVocab=p52;
  this.EmbedPad=p53;
 }
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetHeads(){return Heads;} public void SetHeads(int v){this.Heads=v;}
 public int GetDim(){return Dim;} public void SetDim(int v){this.Dim=v;}
 public int GetIdxHeads(){return IdxHeads;} public void SetIdxHeads(int v){this.IdxHeads=v;}
 public int GetIdxDim(){return IdxDim;} public void SetIdxDim(int v){this.IdxDim=v;}
 public int GetIdxTopk(){return IdxTopk;} public void SetIdxTopk(int v){this.IdxTopk=v;}
 public int GetHasIndexer(){return HasIndexer;} public void SetHasIndexer(int v){this.HasIndexer=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetIdxEps(){return IdxEps;} public void SetIdxEps(float v){this.IdxEps=v;}
 public float GetClampScale(){return ClampScale;} public void SetClampScale(float v){this.ClampScale=v;}
 public float GetRoutedScale(){return RoutedScale;} public void SetRoutedScale(float v){this.RoutedScale=v;}
 public int GetExperts(){return Experts;} public void SetExperts(int v){this.Experts=v;}
 public int GetTopK(){return TopK;} public void SetTopK(int v){this.TopK=v;}
 public int GetLatent(){return Latent;} public void SetLatent(int v){this.Latent=v;}
 public int GetMoeInter(){return MoeInter;} public void SetMoeInter(int v){this.MoeInter=v;}
 public int GetBasePos(){return BasePos;} public void SetBasePos(int v){this.BasePos=v;}
 public int GetKvFp16(){return KvFp16;} public void SetKvFp16(int v){this.KvFp16=v;}
 public int GetDoGreedy(){return DoGreedy;} public void SetDoGreedy(int v){this.DoGreedy=v;}
 public long GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(long v){this.AuxBuf=v;}
 public long GetKvBuf(){return KvBuf;} public void SetKvBuf(long v){this.KvBuf=v;}
 public long GetIdxKBuf(){return IdxKBuf;} public void SetIdxKBuf(long v){this.IdxKBuf=v;}
 public int GetNormEOff(){return NormEOff;} public void SetNormEOff(int v){this.NormEOff=v;}
 public int GetNormHOff(){return NormHOff;} public void SetNormHOff(int v){this.NormHOff=v;}
 public int GetInputNormOff(){return InputNormOff;} public void SetInputNormOff(int v){this.InputNormOff=v;}
 public int GetShortcutNormOff(){return ShortcutNormOff;} public void SetShortcutNormOff(int v){this.ShortcutNormOff=v;}
 public int GetPostNormOff(){return PostNormOff;} public void SetPostNormOff(int v){this.PostNormOff=v;}
 public int GetRoutedNormOff(){return RoutedNormOff;} public void SetRoutedNormOff(int v){this.RoutedNormOff=v;}
 public int GetOutNormOff(){return OutNormOff;} public void SetOutNormOff(int v){this.OutNormOff=v;}
 public int GetRouterBiasOff(){return RouterBiasOff;} public void SetRouterBiasOff(int v){this.RouterBiasOff=v;}
 public int GetIdxQnormWOff(){return IdxQnormWOff;} public void SetIdxQnormWOff(int v){this.IdxQnormWOff=v;}
 public int GetIdxQnormBOff(){return IdxQnormBOff;} public void SetIdxQnormBOff(int v){this.IdxQnormBOff=v;}
 public int GetIdxKnormWOff(){return IdxKnormWOff;} public void SetIdxKnormWOff(int v){this.IdxKnormWOff=v;}
 public int GetIdxKnormBOff(){return IdxKnormBOff;} public void SetIdxKnormBOff(int v){this.IdxKnormBOff=v;}
 public Object GetEagleLinear(){return EagleLinear;} public void SetEagleLinear(Object v){this.EagleLinear=v;}
 public Object GetQkvProj(){return QkvProj;} public void SetQkvProj(Object v){this.QkvProj=v;}
 public Object GetOProj(){return OProj;} public void SetOProj(Object v){this.OProj=v;}
 public Object GetIdxWqB(){return IdxWqB;} public void SetIdxWqB(Object v){this.IdxWqB=v;}
 public Object GetIdxWk(){return IdxWk;} public void SetIdxWk(Object v){this.IdxWk=v;}
 public Object GetIdxWproj(){return IdxWproj;} public void SetIdxWproj(Object v){this.IdxWproj=v;}
 public Object GetMoeGate(){return MoeGate;} public void SetMoeGate(Object v){this.MoeGate=v;}
 public Object GetMoeDown(){return MoeDown;} public void SetMoeDown(Object v){this.MoeDown=v;}
 public Object GetMoeUp(){return MoeUp;} public void SetMoeUp(Object v){this.MoeUp=v;}
 public Object GetSharedW1(){return SharedW1;} public void SetSharedW1(Object v){this.SharedW1=v;}
 public Object GetSharedW2(){return SharedW2;} public void SetSharedW2(Object v){this.SharedW2=v;}
 public Object GetLmHead(){return LmHead;} public void SetLmHead(Object v){this.LmHead=v;}
 public long GetExpertTableBuf(){return ExpertTableBuf;} public void SetExpertTableBuf(long v){this.ExpertTableBuf=v;}
 public long GetEmbedWBuf(){return EmbedWBuf;} public void SetEmbedWBuf(long v){this.EmbedWBuf=v;}
 public long GetEmbedWOff(){return EmbedWOff;} public void SetEmbedWOff(long v){this.EmbedWOff=v;}
 public long GetEmbedSBuf(){return EmbedSBuf;} public void SetEmbedSBuf(long v){this.EmbedSBuf=v;}
 public long GetEmbedSOff(){return EmbedSOff;} public void SetEmbedSOff(long v){this.EmbedSOff=v;}
 public long GetEmbedBBuf(){return EmbedBBuf;} public void SetEmbedBBuf(long v){this.EmbedBBuf=v;}
 public long GetEmbedBOff(){return EmbedBOff;} public void SetEmbedBOff(long v){this.EmbedBOff=v;}
 public int GetEmbedVocab(){return EmbedVocab;} public void SetEmbedVocab(int v){this.EmbedVocab=v;}
 public int GetEmbedPad(){return EmbedPad;} public void SetEmbedPad(int v){this.EmbedPad=v;}
}
