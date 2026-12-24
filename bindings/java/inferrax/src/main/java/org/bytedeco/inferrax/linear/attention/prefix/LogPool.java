package org.bytedeco.inferrax.linear.attention.prefix;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct LogPool (full field-for-field transpilation). */
public final class LogPool {
 /** Rust field type: `Option<(Rc<LogBuffer>, usize)>`. */ public Pair<LogBuffer, Long> Buffer;
 public LogPool(){}
 public LogPool(Pair<LogBuffer, Long> p0){
  this.Buffer=p0;
 }
 public Pair<LogBuffer, Long> GetBuffer(){return Buffer;} public void SetBuffer(Pair<LogBuffer, Long> v){this.Buffer=v;}
}
