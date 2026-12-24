package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/mistral5.rs` struct GpuMtp (full field-for-field transpilation). */
public final class GpuMtp {
 /** Rust field type: `Rc<Packed>`. */ public Packed AuxBuf;
 /** Rust field type: `*mut c_void`. */ public long KvBuf;
 /** Rust field type: `*mut c_void`. */ public long IdxKBuf;
 /** Rust field type: `bool`. */ public boolean HasIndexer;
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
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> EagleLinearId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> QkvId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> OId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> IdxWqBId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> IdxWkId;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> IdxWprojId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> MoeGateId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> MoeDownId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> MoeUpId;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> SharedW1Id;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> SharedW2Id;
 /** Rust field type: `M5ExpertTable`. */ public M5ExpertTable Experts;
 /** Rust field type: `bool`. */ public boolean Active;
 /** Rust field type: `usize`. */ public long CommittedPos;
 /** Rust field type: `Option<Vec<f32>>`. */ public float[] LastTargetH;
 /** Rust field type: `Vec<u32>`. */ public int[] PendingTokens;
 /** Rust field type: `Vec<f32>`. */ public float[] PendingHiddens;
 /** Rust field type: `Vec<f32>`. */ public float[] EmbScratch;
 /** Rust field type: `Vec<u32>`. */ public int[] IdsScratch;
 /** Rust field type: `Vec<f32>`. */ public float[] HoutScratch;
 public GpuMtp(){}
 public GpuMtp(Packed p0, long p1, long p2, boolean p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, Pair<Long, String> p16, Pair<Long, String> p17, Pair<Long, String> p18, Pair<Long, String> p19, Pair<Long, String> p20, Pair<Long, String> p21, Pair<Long, String> p22, Pair<Long, String> p23, Pair<Long, String> p24, Pair<Long, String> p25, Pair<Long, String> p26, M5ExpertTable p27, boolean p28, long p29, float[] p30, int[] p31, float[] p32, float[] p33, int[] p34, float[] p35){
  this.AuxBuf=p0;
  this.KvBuf=p1;
  this.IdxKBuf=p2;
  this.HasIndexer=p3;
  this.NormEOff=p4;
  this.NormHOff=p5;
  this.InputNormOff=p6;
  this.ShortcutNormOff=p7;
  this.PostNormOff=p8;
  this.RoutedNormOff=p9;
  this.OutNormOff=p10;
  this.RouterBiasOff=p11;
  this.IdxQnormWOff=p12;
  this.IdxQnormBOff=p13;
  this.IdxKnormWOff=p14;
  this.IdxKnormBOff=p15;
  this.EagleLinearId=p16;
  this.QkvId=p17;
  this.OId=p18;
  this.IdxWqBId=p19;
  this.IdxWkId=p20;
  this.IdxWprojId=p21;
  this.MoeGateId=p22;
  this.MoeDownId=p23;
  this.MoeUpId=p24;
  this.SharedW1Id=p25;
  this.SharedW2Id=p26;
  this.Experts=p27;
  this.Active=p28;
  this.CommittedPos=p29;
  this.LastTargetH=p30;
  this.PendingTokens=p31;
  this.PendingHiddens=p32;
  this.EmbScratch=p33;
  this.IdsScratch=p34;
  this.HoutScratch=p35;
 }
 public Packed GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(Packed v){this.AuxBuf=v;}
 public long GetKvBuf(){return KvBuf;} public void SetKvBuf(long v){this.KvBuf=v;}
 public long GetIdxKBuf(){return IdxKBuf;} public void SetIdxKBuf(long v){this.IdxKBuf=v;}
 public boolean GetHasIndexer(){return HasIndexer;} public void SetHasIndexer(boolean v){this.HasIndexer=v;}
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
 public Pair<Long, String> GetEagleLinearId(){return EagleLinearId;} public void SetEagleLinearId(Pair<Long, String> v){this.EagleLinearId=v;}
 public Pair<Long, String> GetQkvId(){return QkvId;} public void SetQkvId(Pair<Long, String> v){this.QkvId=v;}
 public Pair<Long, String> GetOId(){return OId;} public void SetOId(Pair<Long, String> v){this.OId=v;}
 public Pair<Long, String> GetIdxWqBId(){return IdxWqBId;} public void SetIdxWqBId(Pair<Long, String> v){this.IdxWqBId=v;}
 public Pair<Long, String> GetIdxWkId(){return IdxWkId;} public void SetIdxWkId(Pair<Long, String> v){this.IdxWkId=v;}
 public Pair<Long, String> GetIdxWprojId(){return IdxWprojId;} public void SetIdxWprojId(Pair<Long, String> v){this.IdxWprojId=v;}
 public Pair<Long, String> GetMoeGateId(){return MoeGateId;} public void SetMoeGateId(Pair<Long, String> v){this.MoeGateId=v;}
 public Pair<Long, String> GetMoeDownId(){return MoeDownId;} public void SetMoeDownId(Pair<Long, String> v){this.MoeDownId=v;}
 public Pair<Long, String> GetMoeUpId(){return MoeUpId;} public void SetMoeUpId(Pair<Long, String> v){this.MoeUpId=v;}
 public Pair<Long, String> GetSharedW1Id(){return SharedW1Id;} public void SetSharedW1Id(Pair<Long, String> v){this.SharedW1Id=v;}
 public Pair<Long, String> GetSharedW2Id(){return SharedW2Id;} public void SetSharedW2Id(Pair<Long, String> v){this.SharedW2Id=v;}
 public M5ExpertTable GetExperts(){return Experts;} public void SetExperts(M5ExpertTable v){this.Experts=v;}
 public boolean GetActive(){return Active;} public void SetActive(boolean v){this.Active=v;}
 public long GetCommittedPos(){return CommittedPos;} public void SetCommittedPos(long v){this.CommittedPos=v;}
 public float[] GetLastTargetH(){return LastTargetH;} public void SetLastTargetH(float[] v){this.LastTargetH=v;}
 public int[] GetPendingTokens(){return PendingTokens;} public void SetPendingTokens(int[] v){this.PendingTokens=v;}
 public float[] GetPendingHiddens(){return PendingHiddens;} public void SetPendingHiddens(float[] v){this.PendingHiddens=v;}
 public float[] GetEmbScratch(){return EmbScratch;} public void SetEmbScratch(float[] v){this.EmbScratch=v;}
 public int[] GetIdsScratch(){return IdsScratch;} public void SetIdsScratch(int[] v){this.IdsScratch=v;}
 public float[] GetHoutScratch(){return HoutScratch;} public void SetHoutScratch(float[] v){this.HoutScratch=v;}
}
