package org.bytedeco.inferrax.structs.dflash2;
/** Transpiled from Rust `src/dflash2.rs` struct DFlash2Stats (full field-for-field transpilation). */
public final class DFlash2Stats {
 /** Rust field type: `usize`. */ public long Calls;
 /** Rust field type: `usize`. */ public long IngestTokens;
 /** Rust field type: `usize`. */ public long DraftedTokens;
 /** Rust field type: `f64`. */ public double TotalMs;
 /** Rust field type: `usize`. */ public long WeightBytes;
 public DFlash2Stats(){}
 public DFlash2Stats(long p0, long p1, long p2, double p3, long p4){
  this.Calls=p0;
  this.IngestTokens=p1;
  this.DraftedTokens=p2;
  this.TotalMs=p3;
  this.WeightBytes=p4;
 }
 public long GetCalls(){return Calls;} public void SetCalls(long v){this.Calls=v;}
 public long GetIngestTokens(){return IngestTokens;} public void SetIngestTokens(long v){this.IngestTokens=v;}
 public long GetDraftedTokens(){return DraftedTokens;} public void SetDraftedTokens(long v){this.DraftedTokens=v;}
 public double GetTotalMs(){return TotalMs;} public void SetTotalMs(double v){this.TotalMs=v;}
 public long GetWeightBytes(){return WeightBytes;} public void SetWeightBytes(long v){this.WeightBytes=v;}
}
