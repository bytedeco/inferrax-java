package org.bytedeco.inferrax.surgecore.engine;
import java.math.BigInteger;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `vendor/surgecore/src/engine/request.rs` struct NewRequest (full field-for-field transpilation). */
public final class NewRequest {
 /** Rust field type: `&'a [i32]`. */ public int[] Prompt;
 /** Rust field type: `i64`. */ public long MaxTokens;
 /** Rust field type: `i64`. */ public long MinTokens;
 /** Rust field type: `Option<i32>`. */ public Integer Eos;
 /** Rust field type: `bool`. */ public boolean IgnoreEos;
 /** Rust field type: `i64`. */ public long Priority;
 /** Rust field type: `f64`. */ public double Arrival;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `&'a [i32]`. */ public int[] StopIds;
 /** Rust field type: `&'a [(i64, i64)]`. */ public Pair<Long, Long>[] Spans;
 /** Rust field type: `Option<usize>`. */ public Long DpRank;
 /** Rust field type: `u128`. */ public java.math.BigInteger HashExtra;
 /** Rust field type: `Sampling`. */ public Sampling Sampling;
 public NewRequest(){}
 public NewRequest(int[] p0, long p1, long p2, Integer p3, boolean p4, long p5, double p6, int p7, int[] p8, Pair<Long, Long>[] p9, Long p10, java.math.BigInteger p11, Sampling p12){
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
 public int[] GetPrompt(){return Prompt;} public void SetPrompt(int[] v){this.Prompt=v;}
 public long GetMaxTokens(){return MaxTokens;} public void SetMaxTokens(long v){this.MaxTokens=v;}
 public long GetMinTokens(){return MinTokens;} public void SetMinTokens(long v){this.MinTokens=v;}
 public Integer GetEos(){return Eos;} public void SetEos(Integer v){this.Eos=v;}
 public boolean GetIgnoreEos(){return IgnoreEos;} public void SetIgnoreEos(boolean v){this.IgnoreEos=v;}
 public long GetPriority(){return Priority;} public void SetPriority(long v){this.Priority=v;}
 public double GetArrival(){return Arrival;} public void SetArrival(double v){this.Arrival=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public int[] GetStopIds(){return StopIds;} public void SetStopIds(int[] v){this.StopIds=v;}
 public Pair<Long, Long>[] GetSpans(){return Spans;} public void SetSpans(Pair<Long, Long>[] v){this.Spans=v;}
 public Long GetDpRank(){return DpRank;} public void SetDpRank(Long v){this.DpRank=v;}
 public java.math.BigInteger GetHashExtra(){return HashExtra;} public void SetHashExtra(java.math.BigInteger v){this.HashExtra=v;}
 public Sampling GetSampling(){return Sampling;} public void SetSampling(Sampling v){this.Sampling=v;}
}
