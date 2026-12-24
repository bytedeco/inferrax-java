package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct Packed (full field-for-field transpilation). */
public final class Packed {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `usize`. */ public long Offset;
 /** Rust field type: `u64`. */ public long GpuAddr;
 /** Rust field type: `Option<(crate::quant::QuantFormat, f32)>`. */ public Object Quant;
 /** Rust field type: `bool`. */ public boolean ExpandedG64;
 /** Rust field type: `bool`. */ public boolean Owned;
 public Packed(){}
 public Packed(long p0, long p1, long p2, long p3, Object p4, boolean p5, boolean p6){
  this.Handle=p0;
  this.Bytes=p1;
  this.Offset=p2;
  this.GpuAddr=p3;
  this.Quant=p4;
  this.ExpandedG64=p5;
  this.Owned=p6;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public long GetOffset(){return Offset;} public void SetOffset(long v){this.Offset=v;}
 public long GetGpuAddr(){return GpuAddr;} public void SetGpuAddr(long v){this.GpuAddr=v;}
 public Object GetQuant(){return Quant;} public void SetQuant(Object v){this.Quant=v;}
 public boolean GetExpandedG64(){return ExpandedG64;} public void SetExpandedG64(boolean v){this.ExpandedG64=v;}
 public boolean GetOwned(){return Owned;} public void SetOwned(boolean v){this.Owned=v;}
}
