package org.bytedeco.inferrax.qwen4;
import org.bytedeco.inferrax.linear.attention.PleState;
import org.bytedeco.inferrax.qwen4.math.NGrams;
import org.bytedeco.inferrax.qwen4.math.ShortConv;
/** Transpiled from Rust `src/qwen4.rs` struct Ple (full field-for-field transpilation). */
public final class Ple {
 /** Rust field type: `Rc<PleMeta>`. */ public PleMeta Meta;
 /** Rust field type: `NGrams`. */ public NGrams Ngrams;
 /** Rust field type: `ShortConv`. */ public ShortConv Conv;
 /** Rust field type: `PleState`. */ public PleState GpuState;
 /** Rust field type: `u32`. */ public int GpuPos;
 public Ple(){}
 public Ple(PleMeta p0, NGrams p1, ShortConv p2, PleState p3, int p4){
  this.Meta=p0;
  this.Ngrams=p1;
  this.Conv=p2;
  this.GpuState=p3;
  this.GpuPos=p4;
 }
 public PleMeta GetMeta(){return Meta;} public void SetMeta(PleMeta v){this.Meta=v;}
 public NGrams GetNgrams(){return Ngrams;} public void SetNgrams(NGrams v){this.Ngrams=v;}
 public ShortConv GetConv(){return Conv;} public void SetConv(ShortConv v){this.Conv=v;}
 public PleState GetGpuState(){return GpuState;} public void SetGpuState(PleState v){this.GpuState=v;}
 public int GetGpuPos(){return GpuPos;} public void SetGpuPos(int v){this.GpuPos=v;}
}
