package org.bytedeco.inferrax.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct PleRoute (full field-for-field transpilation). */
public final class PleRoute {
 /** Rust field type: `Vec<&'a mut PleState>`. */ public PleState[] States;
 /** Rust field type: `Vec<u32>`. */ public int[] Pos;
 /** Rust field type: `PleBinding<'a>`. */ public PleBinding Binding;
 /** Rust field type: `Vec<f32>`. */ public float[] Embeds;
 /** Rust field type: `usize`. */ public long EmbedDim;
 /** Rust field type: `usize`. */ public long Kernel;
 /** Rust field type: `usize`. */ public long Dilation;
 /** Rust field type: `usize`. */ public long RingCap;
 public PleRoute(){}
 public PleRoute(PleState[] p0, int[] p1, PleBinding p2, float[] p3, long p4, long p5, long p6, long p7){
  this.States=p0;
  this.Pos=p1;
  this.Binding=p2;
  this.Embeds=p3;
  this.EmbedDim=p4;
  this.Kernel=p5;
  this.Dilation=p6;
  this.RingCap=p7;
 }
 public PleState[] GetStates(){return States;} public void SetStates(PleState[] v){this.States=v;}
 public int[] GetPos(){return Pos;} public void SetPos(int[] v){this.Pos=v;}
 public PleBinding GetBinding(){return Binding;} public void SetBinding(PleBinding v){this.Binding=v;}
 public float[] GetEmbeds(){return Embeds;} public void SetEmbeds(float[] v){this.Embeds=v;}
 public long GetEmbedDim(){return EmbedDim;} public void SetEmbedDim(long v){this.EmbedDim=v;}
 public long GetKernel(){return Kernel;} public void SetKernel(long v){this.Kernel=v;}
 public long GetDilation(){return Dilation;} public void SetDilation(long v){this.Dilation=v;}
 public long GetRingCap(){return RingCap;} public void SetRingCap(long v){this.RingCap=v;}
}
