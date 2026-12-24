package org.bytedeco.inferrax.linear.prefill;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/linear/prefill.rs` struct PrefillPleDesc (full field-for-field transpilation). */
public final class PrefillPleDesc {
 /** Rust field type: `*mut *mut c_void`. */ public long RingState;
 /** Rust field type: `u32`. */ public int BasePos;
 /** Rust field type: `u32`. */ public int EmbedDim;
 /** Rust field type: `u32`. */ public int Kernel;
 /** Rust field type: `u32`. */ public int Dilation;
 /** Rust field type: `u32`. */ public int RingCap;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `NativeProjection`. */ public NativeProjection KeyProj;
 /** Rust field type: `NativeProjection`. */ public NativeProjection ValueProj;
 /** Rust field type: `*const f32`. */ public long Embeds;
 /** Rust field type: `*mut c_void`. */ public long NormKeyBuf;
 /** Rust field type: `*mut c_void`. */ public long NormQueryBuf;
 /** Rust field type: `*mut c_void`. */ public long NormConvBuf;
 /** Rust field type: `*mut c_void`. */ public long ConvWBuf;
 public PrefillPleDesc(){}
 public PrefillPleDesc(long p0, int p1, int p2, int p3, int p4, int p5, float p6, NativeProjection p7, NativeProjection p8, long p9, long p10, long p11, long p12, long p13){
  this.RingState=p0;
  this.BasePos=p1;
  this.EmbedDim=p2;
  this.Kernel=p3;
  this.Dilation=p4;
  this.RingCap=p5;
  this.Eps=p6;
  this.KeyProj=p7;
  this.ValueProj=p8;
  this.Embeds=p9;
  this.NormKeyBuf=p10;
  this.NormQueryBuf=p11;
  this.NormConvBuf=p12;
  this.ConvWBuf=p13;
 }
 public long GetRingState(){return RingState;} public void SetRingState(long v){this.RingState=v;}
 public int GetBasePos(){return BasePos;} public void SetBasePos(int v){this.BasePos=v;}
 public int GetEmbedDim(){return EmbedDim;} public void SetEmbedDim(int v){this.EmbedDim=v;}
 public int GetKernel(){return Kernel;} public void SetKernel(int v){this.Kernel=v;}
 public int GetDilation(){return Dilation;} public void SetDilation(int v){this.Dilation=v;}
 public int GetRingCap(){return RingCap;} public void SetRingCap(int v){this.RingCap=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public NativeProjection GetKeyProj(){return KeyProj;} public void SetKeyProj(NativeProjection v){this.KeyProj=v;}
 public NativeProjection GetValueProj(){return ValueProj;} public void SetValueProj(NativeProjection v){this.ValueProj=v;}
 public long GetEmbeds(){return Embeds;} public void SetEmbeds(long v){this.Embeds=v;}
 public long GetNormKeyBuf(){return NormKeyBuf;} public void SetNormKeyBuf(long v){this.NormKeyBuf=v;}
 public long GetNormQueryBuf(){return NormQueryBuf;} public void SetNormQueryBuf(long v){this.NormQueryBuf=v;}
 public long GetNormConvBuf(){return NormConvBuf;} public void SetNormConvBuf(long v){this.NormConvBuf=v;}
 public long GetConvWBuf(){return ConvWBuf;} public void SetConvWBuf(long v){this.ConvWBuf=v;}
}
