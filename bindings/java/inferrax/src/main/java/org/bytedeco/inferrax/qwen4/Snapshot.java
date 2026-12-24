package org.bytedeco.inferrax.qwen4;
import org.bytedeco.inferrax.qwen4.math.NGrams;
import org.bytedeco.inferrax.qwen4.math.ShortConv;
import org.bytedeco.inferrax.Triple;
/** Transpiled from Rust `src/qwen4.rs` struct Snapshot (full field-for-field transpilation). */
public final class Snapshot {
 /** Rust field type: `usize`. */ public long Pos;
 /** Rust field type: `usize`. */ public long Span;
 /** Rust field type: `bool`. */ public boolean Recorded;
 /** Rust field type: `Vec<(NGrams, ShortConv, u32)>`. */ public Triple<NGrams, ShortConv, Integer>[] Ple;
 public Snapshot(){}
 public Snapshot(long p0, long p1, boolean p2, Triple<NGrams, ShortConv, Integer>[] p3){
  this.Pos=p0;
  this.Span=p1;
  this.Recorded=p2;
  this.Ple=p3;
 }
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
 public long GetSpan(){return Span;} public void SetSpan(long v){this.Span=v;}
 public boolean GetRecorded(){return Recorded;} public void SetRecorded(boolean v){this.Recorded=v;}
 public Triple<NGrams, ShortConv, Integer>[] GetPle(){return Ple;} public void SetPle(Triple<NGrams, ShortConv, Integer>[] v){this.Ple=v;}
}
