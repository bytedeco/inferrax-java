package org.bytedeco.inferrax.structs.qwen4;
/** Transpiled from Rust `src/qwen4.rs` struct Qwen4PromptSnap (full field-for-field transpilation). */
public final class Qwen4PromptSnap {
 /** Rust field type: `usize`. */ public long Pos;
 /** Rust field type: `i32`. */ public int RopeDelta;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public Object DeltaBufs;
 /** Rust field type: `Vec<u32>`. */ public int[] QkSlots;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public Object PleBufs;
 /** Rust field type: `Vec<(NGrams, ShortConv, u32)>`. */ public Object[] PleMeta;
 public Qwen4PromptSnap(){}
 public Qwen4PromptSnap(long p0, int p1, Object p2, int[] p3, Object p4, Object[] p5){
  this.Pos=p0;
  this.RopeDelta=p1;
  this.DeltaBufs=p2;
  this.QkSlots=p3;
  this.PleBufs=p4;
  this.PleMeta=p5;
 }
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
 public Object GetDeltaBufs(){return DeltaBufs;} public void SetDeltaBufs(Object v){this.DeltaBufs=v;}
 public int[] GetQkSlots(){return QkSlots;} public void SetQkSlots(int[] v){this.QkSlots=v;}
 public Object GetPleBufs(){return PleBufs;} public void SetPleBufs(Object v){this.PleBufs=v;}
 public Object[] GetPleMeta(){return PleMeta;} public void SetPleMeta(Object[] v){this.PleMeta=v;}
}
