package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct Slab (full field-for-field transpilation). */
public final class Slab {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `NonNull<u8>`. */ public Object Contents;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `u64`. */ public long GpuAddr;
 public Slab(){}
 public Slab(long p0, Object p1, long p2, long p3){
  this.Handle=p0;
  this.Contents=p1;
  this.Bytes=p2;
  this.GpuAddr=p3;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public Object GetContents(){return Contents;} public void SetContents(Object v){this.Contents=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public long GetGpuAddr(){return GpuAddr;} public void SetGpuAddr(long v){this.GpuAddr=v;}
}
