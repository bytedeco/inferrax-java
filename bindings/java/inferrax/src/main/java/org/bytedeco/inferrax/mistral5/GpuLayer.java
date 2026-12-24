package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/mistral5.rs` struct GpuLayer (full field-for-field transpilation). */
public final class GpuLayer {
 /** Rust field type: `u32`. */ public int AttnKind;
 /** Rust field type: `u32`. */ public int FfnKind;
 /** Rust field type: `bool`. */ public boolean HasIndexer;
 /** Rust field type: `Rc<Packed>`. */ public Packed AuxBuf;
 /** Rust field type: `*mut c_void`. */ public long StateBuf;
 /** Rust field type: `*mut c_void`. */ public long IdxKBuf;
 /** Rust field type: `*mut c_void`. */ public long SnapBuf;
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
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> AttnInId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> AttnBetaId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> AttnOId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> IdxWqBId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> IdxWkId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> IdxWprojId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> FfnW1Id;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> FfnW2Id;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> MoeGateId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> MoeDownId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> MoeUpId;
 /** Rust field type: `Option<M5ExpertTable>`. */ public M5ExpertTable Experts;
 public GpuLayer(){}
 public GpuLayer(int p0, int p1, boolean p2, Packed p3, long p4, long p5, long p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, int p25, int p26, Pair<Long, String> p27, Pair<Long, String> p28, Pair<Long, String> p29, Pair<Long, String> p30, Pair<Long, String> p31, Pair<Long, String> p32, Pair<Long, String> p33, Pair<Long, String> p34, Pair<Long, String> p35, Pair<Long, String> p36, Pair<Long, String> p37, M5ExpertTable p38){
  this.AttnKind=p0;
  this.FfnKind=p1;
  this.HasIndexer=p2;
  this.AuxBuf=p3;
  this.StateBuf=p4;
  this.IdxKBuf=p5;
  this.SnapBuf=p6;
  this.AttnReadOff=p7;
  this.AttnWriteOff=p8;
  this.AttnRetOff=p9;
  this.InputNormOff=p10;
  this.ConvOff=p11;
  this.ALogOff=p12;
  this.DtBiasOff=p13;
  this.ONormOff=p14;
  this.IdxQnormWOff=p15;
  this.IdxQnormBOff=p16;
  this.IdxKnormWOff=p17;
  this.IdxKnormBOff=p18;
  this.ShortcutReadOff=p19;
  this.ShortcutNormOff=p20;
  this.RouterBiasOff=p21;
  this.RoutedNormOff=p22;
  this.FfnReadOff=p23;
  this.FfnWriteOff=p24;
  this.FfnRetOff=p25;
  this.PostNormOff=p26;
  this.AttnInId=p27;
  this.AttnBetaId=p28;
  this.AttnOId=p29;
  this.IdxWqBId=p30;
  this.IdxWkId=p31;
  this.IdxWprojId=p32;
  this.FfnW1Id=p33;
  this.FfnW2Id=p34;
  this.MoeGateId=p35;
  this.MoeDownId=p36;
  this.MoeUpId=p37;
  this.Experts=p38;
 }
 public int GetAttnKind(){return AttnKind;} public void SetAttnKind(int v){this.AttnKind=v;}
 public int GetFfnKind(){return FfnKind;} public void SetFfnKind(int v){this.FfnKind=v;}
 public boolean GetHasIndexer(){return HasIndexer;} public void SetHasIndexer(boolean v){this.HasIndexer=v;}
 public Packed GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(Packed v){this.AuxBuf=v;}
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
 public Pair<Long, String> GetAttnInId(){return AttnInId;} public void SetAttnInId(Pair<Long, String> v){this.AttnInId=v;}
 public Pair<Long, String> GetAttnBetaId(){return AttnBetaId;} public void SetAttnBetaId(Pair<Long, String> v){this.AttnBetaId=v;}
 public Pair<Long, String> GetAttnOId(){return AttnOId;} public void SetAttnOId(Pair<Long, String> v){this.AttnOId=v;}
 public Pair<Long, String> GetIdxWqBId(){return IdxWqBId;} public void SetIdxWqBId(Pair<Long, String> v){this.IdxWqBId=v;}
 public Pair<Long, String> GetIdxWkId(){return IdxWkId;} public void SetIdxWkId(Pair<Long, String> v){this.IdxWkId=v;}
 public Pair<Long, String> GetIdxWprojId(){return IdxWprojId;} public void SetIdxWprojId(Pair<Long, String> v){this.IdxWprojId=v;}
 public Pair<Long, String> GetFfnW1Id(){return FfnW1Id;} public void SetFfnW1Id(Pair<Long, String> v){this.FfnW1Id=v;}
 public Pair<Long, String> GetFfnW2Id(){return FfnW2Id;} public void SetFfnW2Id(Pair<Long, String> v){this.FfnW2Id=v;}
 public Pair<Long, String> GetMoeGateId(){return MoeGateId;} public void SetMoeGateId(Pair<Long, String> v){this.MoeGateId=v;}
 public Pair<Long, String> GetMoeDownId(){return MoeDownId;} public void SetMoeDownId(Pair<Long, String> v){this.MoeDownId=v;}
 public Pair<Long, String> GetMoeUpId(){return MoeUpId;} public void SetMoeUpId(Pair<Long, String> v){this.MoeUpId=v;}
 public M5ExpertTable GetExperts(){return Experts;} public void SetExperts(M5ExpertTable v){this.Experts=v;}
}
