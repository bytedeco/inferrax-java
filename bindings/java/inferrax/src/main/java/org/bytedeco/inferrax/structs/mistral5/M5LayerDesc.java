package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct M5LayerDesc (full field-for-field transpilation). */
public final class M5LayerDesc {
 /** Rust field type: `u32`. */ public int AttnKind;
 /** Rust field type: `u32`. */ public int FfnKind;
 /** Rust field type: `u32`. */ public int HasIndexer;
 /** Rust field type: `u32`. */ public int Pad0;
 /** Rust field type: `*mut c_void`. */ public long AuxBuf;
 /** Rust field type: `*mut *mut c_void`. */ public long StateBuf;
 /** Rust field type: `*mut *mut c_void`. */ public long IdxKBuf;
 /** Rust field type: `*mut *mut c_void`. */ public long SnapBuf;
 /** Rust field type: `u32`. */ public int AttnReadOff;
 /** Rust field type: `u32`. */ public int AttnWriteOff;
 /** Rust field type: `u32`. */ public int AttnRetOff;
 /** Rust field type: `u32`. */ public int InputNormOff;
 /** Rust field type: `u32`. */ public int ConvOff;
 /** Rust field type: `u32`. */ public int ALogOff;
 /** Rust field type: `u32`. */ public int DtBiasOff;
 /** Rust field type: `u32`. */ public int ONormOff;
 /** Rust field type: `u32`. */ public int IdxQnormWOff;
 /** Rust field type: `u32`. */ public int IdxQnormBOff;
 /** Rust field type: `u32`. */ public int IdxKnormWOff;
 /** Rust field type: `u32`. */ public int IdxKnormBOff;
 /** Rust field type: `u32`. */ public int ShortcutReadOff;
 /** Rust field type: `u32`. */ public int ShortcutNormOff;
 /** Rust field type: `u32`. */ public int RouterBiasOff;
 /** Rust field type: `u32`. */ public int RoutedNormOff;
 /** Rust field type: `u32`. */ public int FfnReadOff;
 /** Rust field type: `u32`. */ public int FfnWriteOff;
 /** Rust field type: `u32`. */ public int FfnRetOff;
 /** Rust field type: `u32`. */ public int PostNormOff;
 /** Rust field type: `NativeProjection`. */ public Object AttnInProj;
 /** Rust field type: `NativeProjection`. */ public Object AttnBetaProj;
 /** Rust field type: `NativeProjection`. */ public Object AttnOProj;
 /** Rust field type: `NativeProjection`. */ public Object IdxWqB;
 /** Rust field type: `NativeProjection`. */ public Object IdxWk;
 /** Rust field type: `NativeProjection`. */ public Object IdxWproj;
 /** Rust field type: `NativeProjection`. */ public Object FfnW1;
 /** Rust field type: `NativeProjection`. */ public Object FfnW2;
 /** Rust field type: `NativeProjection`. */ public Object MoeGate;
 /** Rust field type: `NativeProjection`. */ public Object MoeDown;
 /** Rust field type: `NativeProjection`. */ public Object MoeUp;
 /** Rust field type: `*mut c_void`. */ public long ExpertTableBuf;
 public M5LayerDesc(){}
 public M5LayerDesc(int p0, int p1, int p2, int p3, long p4, long p5, long p6, long p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, int p25, int p26, int p27, Object p28, Object p29, Object p30, Object p31, Object p32, Object p33, Object p34, Object p35, Object p36, Object p37, Object p38, long p39){
  this.AttnKind=p0;
  this.FfnKind=p1;
  this.HasIndexer=p2;
  this.Pad0=p3;
  this.AuxBuf=p4;
  this.StateBuf=p5;
  this.IdxKBuf=p6;
  this.SnapBuf=p7;
  this.AttnReadOff=p8;
  this.AttnWriteOff=p9;
  this.AttnRetOff=p10;
  this.InputNormOff=p11;
  this.ConvOff=p12;
  this.ALogOff=p13;
  this.DtBiasOff=p14;
  this.ONormOff=p15;
  this.IdxQnormWOff=p16;
  this.IdxQnormBOff=p17;
  this.IdxKnormWOff=p18;
  this.IdxKnormBOff=p19;
  this.ShortcutReadOff=p20;
  this.ShortcutNormOff=p21;
  this.RouterBiasOff=p22;
  this.RoutedNormOff=p23;
  this.FfnReadOff=p24;
  this.FfnWriteOff=p25;
  this.FfnRetOff=p26;
  this.PostNormOff=p27;
  this.AttnInProj=p28;
  this.AttnBetaProj=p29;
  this.AttnOProj=p30;
  this.IdxWqB=p31;
  this.IdxWk=p32;
  this.IdxWproj=p33;
  this.FfnW1=p34;
  this.FfnW2=p35;
  this.MoeGate=p36;
  this.MoeDown=p37;
  this.MoeUp=p38;
  this.ExpertTableBuf=p39;
 }
 public int GetAttnKind(){return AttnKind;} public void SetAttnKind(int v){this.AttnKind=v;}
 public int GetFfnKind(){return FfnKind;} public void SetFfnKind(int v){this.FfnKind=v;}
 public int GetHasIndexer(){return HasIndexer;} public void SetHasIndexer(int v){this.HasIndexer=v;}
 public int GetPad0(){return Pad0;} public void SetPad0(int v){this.Pad0=v;}
 public long GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(long v){this.AuxBuf=v;}
 public long GetStateBuf(){return StateBuf;} public void SetStateBuf(long v){this.StateBuf=v;}
 public long GetIdxKBuf(){return IdxKBuf;} public void SetIdxKBuf(long v){this.IdxKBuf=v;}
 public long GetSnapBuf(){return SnapBuf;} public void SetSnapBuf(long v){this.SnapBuf=v;}
 public int GetAttnReadOff(){return AttnReadOff;} public void SetAttnReadOff(int v){this.AttnReadOff=v;}
 public int GetAttnWriteOff(){return AttnWriteOff;} public void SetAttnWriteOff(int v){this.AttnWriteOff=v;}
 public int GetAttnRetOff(){return AttnRetOff;} public void SetAttnRetOff(int v){this.AttnRetOff=v;}
 public int GetInputNormOff(){return InputNormOff;} public void SetInputNormOff(int v){this.InputNormOff=v;}
 public int GetConvOff(){return ConvOff;} public void SetConvOff(int v){this.ConvOff=v;}
 public int GetALogOff(){return ALogOff;} public void SetALogOff(int v){this.ALogOff=v;}
 public int GetDtBiasOff(){return DtBiasOff;} public void SetDtBiasOff(int v){this.DtBiasOff=v;}
 public int GetONormOff(){return ONormOff;} public void SetONormOff(int v){this.ONormOff=v;}
 public int GetIdxQnormWOff(){return IdxQnormWOff;} public void SetIdxQnormWOff(int v){this.IdxQnormWOff=v;}
 public int GetIdxQnormBOff(){return IdxQnormBOff;} public void SetIdxQnormBOff(int v){this.IdxQnormBOff=v;}
 public int GetIdxKnormWOff(){return IdxKnormWOff;} public void SetIdxKnormWOff(int v){this.IdxKnormWOff=v;}
 public int GetIdxKnormBOff(){return IdxKnormBOff;} public void SetIdxKnormBOff(int v){this.IdxKnormBOff=v;}
 public int GetShortcutReadOff(){return ShortcutReadOff;} public void SetShortcutReadOff(int v){this.ShortcutReadOff=v;}
 public int GetShortcutNormOff(){return ShortcutNormOff;} public void SetShortcutNormOff(int v){this.ShortcutNormOff=v;}
 public int GetRouterBiasOff(){return RouterBiasOff;} public void SetRouterBiasOff(int v){this.RouterBiasOff=v;}
 public int GetRoutedNormOff(){return RoutedNormOff;} public void SetRoutedNormOff(int v){this.RoutedNormOff=v;}
 public int GetFfnReadOff(){return FfnReadOff;} public void SetFfnReadOff(int v){this.FfnReadOff=v;}
 public int GetFfnWriteOff(){return FfnWriteOff;} public void SetFfnWriteOff(int v){this.FfnWriteOff=v;}
 public int GetFfnRetOff(){return FfnRetOff;} public void SetFfnRetOff(int v){this.FfnRetOff=v;}
 public int GetPostNormOff(){return PostNormOff;} public void SetPostNormOff(int v){this.PostNormOff=v;}
 public Object GetAttnInProj(){return AttnInProj;} public void SetAttnInProj(Object v){this.AttnInProj=v;}
 public Object GetAttnBetaProj(){return AttnBetaProj;} public void SetAttnBetaProj(Object v){this.AttnBetaProj=v;}
 public Object GetAttnOProj(){return AttnOProj;} public void SetAttnOProj(Object v){this.AttnOProj=v;}
 public Object GetIdxWqB(){return IdxWqB;} public void SetIdxWqB(Object v){this.IdxWqB=v;}
 public Object GetIdxWk(){return IdxWk;} public void SetIdxWk(Object v){this.IdxWk=v;}
 public Object GetIdxWproj(){return IdxWproj;} public void SetIdxWproj(Object v){this.IdxWproj=v;}
 public Object GetFfnW1(){return FfnW1;} public void SetFfnW1(Object v){this.FfnW1=v;}
 public Object GetFfnW2(){return FfnW2;} public void SetFfnW2(Object v){this.FfnW2=v;}
 public Object GetMoeGate(){return MoeGate;} public void SetMoeGate(Object v){this.MoeGate=v;}
 public Object GetMoeDown(){return MoeDown;} public void SetMoeDown(Object v){this.MoeDown=v;}
 public Object GetMoeUp(){return MoeUp;} public void SetMoeUp(Object v){this.MoeUp=v;}
 public long GetExpertTableBuf(){return ExpertTableBuf;} public void SetExpertTableBuf(long v){this.ExpertTableBuf=v;}
}
