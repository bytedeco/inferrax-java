package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/request.rs` struct NewRequest (full field-for-field transpilation). */
public final class NewRequest {
 /** Rust field type: `&'a [i32]`. */ public Object Prompt;
 /** Rust field type: `i64`. */ public long MaxTokens;
 /** Rust field type: `i64`. */ public long MinTokens;
 /** Rust field type: `Option<i32>`. */ public Integer Eos;
 /** Rust field type: `bool`. */ public boolean IgnoreEos;
 /** Rust field type: `i64`. */ public long Priority;
 /** Rust field type: `f64`. */ public double Arrival;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `&'a [i32]`. */ public Object StopIds;
 /** Rust field type: `&'a [(i64, i64)]`. */ public Object Spans;
 /** Rust field type: `Option<usize>`. */ public Long DpRank;
 /** Rust field type: `u128`. */ public java.math.BigInteger HashExtra;
 /** Rust field type: `Sampling`. */ public Object Sampling;
 public NewRequest(){}
 public NewRequest(Object p0, long p1, long p2, Integer p3, boolean p4, long p5, double p6, int p7, Object p8, Object p9, Long p10, java.math.BigInteger p11, Object p12){
  this.Prompt=p0;
  this.MaxTokens=p1;
  this.MinTokens=p2;
  this.Eos=p3;
  this.IgnoreEos=p4;
  this.Priority=p5;
  this.Arrival=p6;
  this.Flags=p7;
  this.StopIds=p8;
  this.Spans=p9;
  this.DpRank=p10;
  this.HashExtra=p11;
  this.Sampling=p12;
 }
 public Object GetPrompt(){return Prompt;} public void SetPrompt(Object v){this.Prompt=v;}
 public long GetMaxTokens(){return MaxTokens;} public void SetMaxTokens(long v){this.MaxTokens=v;}
 public long GetMinTokens(){return MinTokens;} public void SetMinTokens(long v){this.MinTokens=v;}
 public Integer GetEos(){return Eos;} public void SetEos(Integer v){this.Eos=v;}
 public boolean GetIgnoreEos(){return IgnoreEos;} public void SetIgnoreEos(boolean v){this.IgnoreEos=v;}
 public long GetPriority(){return Priority;} public void SetPriority(long v){this.Priority=v;}
 public double GetArrival(){return Arrival;} public void SetArrival(double v){this.Arrival=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public Object GetStopIds(){return StopIds;} public void SetStopIds(Object v){this.StopIds=v;}
 public Object GetSpans(){return Spans;} public void SetSpans(Object v){this.Spans=v;}
 public Long GetDpRank(){return DpRank;} public void SetDpRank(Long v){this.DpRank=v;}
 public java.math.BigInteger GetHashExtra(){return HashExtra;} public void SetHashExtra(java.math.BigInteger v){this.HashExtra=v;}
 public Object GetSampling(){return Sampling;} public void SetSampling(Object v){this.Sampling=v;}
}
