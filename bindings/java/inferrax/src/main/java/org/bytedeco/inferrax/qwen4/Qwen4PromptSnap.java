package org.bytedeco.inferrax.qwen4;
import org.bytedeco.inferrax.qwen4.math.NGrams;
import org.bytedeco.inferrax.qwen4.math.ShortConv;
import org.bytedeco.inferrax.Triple;
import org.bytedeco.inferrax.linear.BufferSnapshot;
/** Transpiled from Rust `src/qwen4.rs` struct Qwen4PromptSnap (full field-for-field transpilation). */
public final class Qwen4PromptSnap {
 /** Rust field type: `usize`. */ public long Pos;
 /** Rust field type: `i32`. */ public int RopeDelta;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public BufferSnapshot DeltaBufs;
 /** Rust field type: `Vec<u32>`. */ public int[] QkSlots;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public BufferSnapshot PleBufs;
 /** Rust field type: `Vec<(NGrams, ShortConv, u32)>`. */ public Triple<NGrams, ShortConv, Integer>[] PleMeta;
 public Qwen4PromptSnap(){}
 public Qwen4PromptSnap(long p0, int p1, BufferSnapshot p2, int[] p3, BufferSnapshot p4, Triple<NGrams, ShortConv, Integer>[] p5){
  this.Pos=p0;
  this.RopeDelta=p1;
  this.DeltaBufs=p2;
  this.QkSlots=p3;
  this.PleBufs=p4;
  this.PleMeta=p5;
 }
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
 public BufferSnapshot GetDeltaBufs(){return DeltaBufs;} public void SetDeltaBufs(BufferSnapshot v){this.DeltaBufs=v;}
 public int[] GetQkSlots(){return QkSlots;} public void SetQkSlots(int[] v){this.QkSlots=v;}
 public BufferSnapshot GetPleBufs(){return PleBufs;} public void SetPleBufs(BufferSnapshot v){this.PleBufs=v;}
 public Triple<NGrams, ShortConv, Integer>[] GetPleMeta(){return PleMeta;} public void SetPleMeta(Triple<NGrams, ShortConv, Integer>[] v){this.PleMeta=v;}
}
