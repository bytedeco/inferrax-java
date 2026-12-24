package org.bytedeco.inferrax.structs.linear.attention.prefix;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct LogPool (full field-for-field transpilation). */
public final class LogPool {
 /** Rust field type: `Option<(Rc<LogBuffer>, usize)>`. */ public Object Buffer;
 public LogPool(){}
 public LogPool(Object p0){
  this.Buffer=p0;
 }
 public Object GetBuffer(){return Buffer;} public void SetBuffer(Object v){this.Buffer=v;}
}
