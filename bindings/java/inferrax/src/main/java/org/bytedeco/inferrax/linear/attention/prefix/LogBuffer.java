package org.bytedeco.inferrax.linear.attention.prefix;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct LogBuffer (full field-for-field transpilation). */
public final class LogBuffer {
 /** Rust field type: `ptr::NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `*mut c_void`. */ public long Pool;
 public LogBuffer(){}
 public LogBuffer(long p0, long p1){
  this.Handle=p0;
  this.Pool=p1;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public long GetPool(){return Pool;} public void SetPool(long v){this.Pool=v;}
}
