package org.bytedeco.inferrax.structs.quant;
/** Transpiled from Rust `src/quant.rs` struct QuantLayout (full field-for-field transpilation). */
public final class QuantLayout {
 /** Rust field type: `usize`. */ public long DataBytes;
 /** Rust field type: `usize`. */ public long ScalesOffset;
 /** Rust field type: `usize`. */ public long ScalesBytes;
 /** Rust field type: `usize`. */ public long BiasesOffset;
 /** Rust field type: `usize`. */ public long BiasesBytes;
 /** Rust field type: `usize`. */ public long TotalBytes;
 public QuantLayout(){}
 public QuantLayout(long p0, long p1, long p2, long p3, long p4, long p5){
  this.DataBytes=p0;
  this.ScalesOffset=p1;
  this.ScalesBytes=p2;
  this.BiasesOffset=p3;
  this.BiasesBytes=p4;
  this.TotalBytes=p5;
 }
 public long GetDataBytes(){return DataBytes;} public void SetDataBytes(long v){this.DataBytes=v;}
 public long GetScalesOffset(){return ScalesOffset;} public void SetScalesOffset(long v){this.ScalesOffset=v;}
 public long GetScalesBytes(){return ScalesBytes;} public void SetScalesBytes(long v){this.ScalesBytes=v;}
 public long GetBiasesOffset(){return BiasesOffset;} public void SetBiasesOffset(long v){this.BiasesOffset=v;}
 public long GetBiasesBytes(){return BiasesBytes;} public void SetBiasesBytes(long v){this.BiasesBytes=v;}
 public long GetTotalBytes(){return TotalBytes;} public void SetTotalBytes(long v){this.TotalBytes=v;}
}
