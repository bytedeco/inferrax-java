package org.bytedeco.inferrax.linear.attention.prefix;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct Recording (full field-for-field transpilation). */
public final class Recording {
 /** Rust field type: `Rc<LogBuffer>`. */ public LogBuffer Buffer;
 /** Rust field type: `usize`. */ public long Offset;
 /** Rust field type: `usize`. */ public long Start;
 /** Rust field type: `usize`. */ public long Span;
 public Recording(){}
 public Recording(LogBuffer p0, long p1, long p2, long p3){
  this.Buffer=p0;
  this.Offset=p1;
  this.Start=p2;
  this.Span=p3;
 }
 public LogBuffer GetBuffer(){return Buffer;} public void SetBuffer(LogBuffer v){this.Buffer=v;}
 public long GetOffset(){return Offset;} public void SetOffset(long v){this.Offset=v;}
 public long GetStart(){return Start;} public void SetStart(long v){this.Start=v;}
 public long GetSpan(){return Span;} public void SetSpan(long v){this.Span=v;}
}
