package org.bytedeco.inferrax.structs.vision;
/** Transpiled from Rust `src/vision.rs` struct VisionTensor (full field-for-field transpilation). */
public final class VisionTensor {
 /** Rust field type: `*const u8`. */ public long Ptr;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `u32`. */ public int Dtype;
 /** Rust field type: `u32`. */ public int Pad;
 public VisionTensor(){}
 public VisionTensor(long p0, long p1, int p2, int p3){
  this.Ptr=p0;
  this.Bytes=p1;
  this.Dtype=p2;
  this.Pad=p3;
 }
 public long GetPtr(){return Ptr;} public void SetPtr(long v){this.Ptr=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public int GetDtype(){return Dtype;} public void SetDtype(int v){this.Dtype=v;}
 public int GetPad(){return Pad;} public void SetPad(int v){this.Pad=v;}
}
