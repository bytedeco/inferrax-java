package org.bytedeco.inferrax.structs.linear.attention.prefix;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct LogBuffer (full field-for-field transpilation). */
public final class LogBuffer {
 /** Rust field type: `ptr::NonNull<c_void>`. */ public Object Handle;
 /** Rust field type: `*mut c_void`. */ public long Pool;
 public LogBuffer(){}
 public LogBuffer(Object p0, long p1){
  this.Handle=p0;
  this.Pool=p1;
 }
 public Object GetHandle(){return Handle;} public void SetHandle(Object v){this.Handle=v;}
 public long GetPool(){return Pool;} public void SetPool(long v){this.Pool=v;}
}
