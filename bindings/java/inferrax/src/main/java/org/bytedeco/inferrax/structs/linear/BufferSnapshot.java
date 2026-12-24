package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct BufferSnapshot (full field-for-field transpilation). */
public final class BufferSnapshot {
 /** Rust field type: `*mut c_void`. */ public long Handle;
 public BufferSnapshot(){}
 public BufferSnapshot(long p0){
  this.Handle=p0;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
}
