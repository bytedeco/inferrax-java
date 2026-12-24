package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct PleLayer (full field-for-field transpilation). */
public final class PleLayer {
 /** Rust field type: `[*mut *mut c_void; 8]`. */ public long[] States;
 /** Rust field type: `[u32; 8]`. */ public int[] Pos;
 /** Rust field type: `*const NativeProjection`. */ public long KeyProj;
 /** Rust field type: `*const NativeProjection`. */ public long ValueProj;
 /** Rust field type: `*const f32`. */ public long Embeds;
 /** Rust field type: `*mut c_void`. */ public long NormKeyBuf;
 /** Rust field type: `*mut c_void`. */ public long NormQueryBuf;
 /** Rust field type: `*mut c_void`. */ public long NormConvBuf;
 /** Rust field type: `*mut c_void`. */ public long ConvWBuf;
 /** Rust field type: `u32`. */ public int EmbedDim;
 /** Rust field type: `u32`. */ public int Kernel;
 /** Rust field type: `u32`. */ public int Dilation;
 /** Rust field type: `u32`. */ public int RingCap;
 /** Rust field type: `f32`. */ public float Eps;
 public PleLayer(){}
 public PleLayer(long[] p0, int[] p1, long p2, long p3, long p4, long p5, long p6, long p7, long p8, int p9, int p10, int p11, int p12, float p13){
  this.States=p0;
  this.Pos=p1;
  this.KeyProj=p2;
  this.ValueProj=p3;
  this.Embeds=p4;
  this.NormKeyBuf=p5;
  this.NormQueryBuf=p6;
  this.NormConvBuf=p7;
  this.ConvWBuf=p8;
  this.EmbedDim=p9;
  this.Kernel=p10;
  this.Dilation=p11;
  this.RingCap=p12;
  this.Eps=p13;
 }
 public long[] GetStates(){return States;} public void SetStates(long[] v){this.States=v;}
 public int[] GetPos(){return Pos;} public void SetPos(int[] v){this.Pos=v;}
 public long GetKeyProj(){return KeyProj;} public void SetKeyProj(long v){this.KeyProj=v;}
 public long GetValueProj(){return ValueProj;} public void SetValueProj(long v){this.ValueProj=v;}
 public long GetEmbeds(){return Embeds;} public void SetEmbeds(long v){this.Embeds=v;}
 public long GetNormKeyBuf(){return NormKeyBuf;} public void SetNormKeyBuf(long v){this.NormKeyBuf=v;}
 public long GetNormQueryBuf(){return NormQueryBuf;} public void SetNormQueryBuf(long v){this.NormQueryBuf=v;}
 public long GetNormConvBuf(){return NormConvBuf;} public void SetNormConvBuf(long v){this.NormConvBuf=v;}
 public long GetConvWBuf(){return ConvWBuf;} public void SetConvWBuf(long v){this.ConvWBuf=v;}
 public int GetEmbedDim(){return EmbedDim;} public void SetEmbedDim(int v){this.EmbedDim=v;}
 public int GetKernel(){return Kernel;} public void SetKernel(int v){this.Kernel=v;}
 public int GetDilation(){return Dilation;} public void SetDilation(int v){this.Dilation=v;}
 public int GetRingCap(){return RingCap;} public void SetRingCap(int v){this.RingCap=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
}
