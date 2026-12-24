package org.bytedeco.inferrax.structs.qwen35;
/** Transpiled from Rust `src/qwen35.rs` struct Qwen35PromptSnap (full field-for-field transpilation). */
public final class Qwen35PromptSnap {
 /** Rust field type: `usize`. */ public long Pos;
 /** Rust field type: `i32`. */ public int RopeDelta;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public Object LinearBufs;
 /** Rust field type: `Vec<u32>`. */ public int[] QkSlots;
 /** Rust field type: `Option<Vec<CpuAttentionSnap>>`. */ public Object[] CpuLayers;
 public Qwen35PromptSnap(){}
 public Qwen35PromptSnap(long p0, int p1, Object p2, int[] p3, Object[] p4){
  this.Pos=p0;
  this.RopeDelta=p1;
  this.LinearBufs=p2;
  this.QkSlots=p3;
  this.CpuLayers=p4;
 }
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
 public Object GetLinearBufs(){return LinearBufs;} public void SetLinearBufs(Object v){this.LinearBufs=v;}
 public int[] GetQkSlots(){return QkSlots;} public void SetQkSlots(int[] v){this.QkSlots=v;}
 public Object[] GetCpuLayers(){return CpuLayers;} public void SetCpuLayers(Object[] v){this.CpuLayers=v;}
}
