package org.bytedeco.inferrax.structs.qwen4;
/** Transpiled from Rust `src/qwen4.rs` struct Ple (full field-for-field transpilation). */
public final class Ple {
 /** Rust field type: `Rc<PleMeta>`. */ public Object Meta;
 /** Rust field type: `NGrams`. */ public Object Ngrams;
 /** Rust field type: `ShortConv`. */ public Object Conv;
 /** Rust field type: `PleState`. */ public Object GpuState;
 /** Rust field type: `u32`. */ public int GpuPos;
 public Ple(){}
 public Ple(Object p0, Object p1, Object p2, Object p3, int p4){
  this.Meta=p0;
  this.Ngrams=p1;
  this.Conv=p2;
  this.GpuState=p3;
  this.GpuPos=p4;
 }
 public Object GetMeta(){return Meta;} public void SetMeta(Object v){this.Meta=v;}
 public Object GetNgrams(){return Ngrams;} public void SetNgrams(Object v){this.Ngrams=v;}
 public Object GetConv(){return Conv;} public void SetConv(Object v){this.Conv=v;}
 public Object GetGpuState(){return GpuState;} public void SetGpuState(Object v){this.GpuState=v;}
 public int GetGpuPos(){return GpuPos;} public void SetGpuPos(int v){this.GpuPos=v;}
}
