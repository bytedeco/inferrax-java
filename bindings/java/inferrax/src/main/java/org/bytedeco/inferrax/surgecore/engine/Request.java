package org.bytedeco.inferrax.surgecore.engine;
import java.math.BigInteger;
import org.bytedeco.inferrax.surgecore.kv.Tokens;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `vendor/surgecore/src/engine/request.rs` struct Request (full field-for-field transpilation). */
public final class Request {
 /** Rust field type: `Handle`. */ public long Handle;
 /** Rust field type: `usize`. */ public long Rank;
 /** Rust field type: `Status`. */ public Status Status;
 /** Rust field type: `Vec<i32>`. */ public int[] Tokens;
 /** Rust field type: `i64`. */ public long NumPrompt;
 /** Rust field type: `i64`. */ public long Computed;
 /** Rust field type: `i64`. */ public long Placeholders;
 /** Rust field type: `i64`. */ public long MaxTokens;
 /** Rust field type: `i64`. */ public long MinTokens;
 /** Rust field type: `Option<i32>`. */ public Integer Eos;
 /** Rust field type: `bool`. */ public boolean IgnoreEos;
 /** Rust field type: `Vec<i32>`. */ public int[] StopIds;
 /** Rust field type: `i64`. */ public long Priority;
 /** Rust field type: `f64`. */ public double Arrival;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `Vec<(i64, i64)>`. */ public Pair<Long, Long>[] Spans;
 /** Rust field type: `u128`. */ public java.math.BigInteger HashExtra;
 /** Rust field type: `Sampling`. */ public Sampling Sampling;
 /** Rust field type: `Option<usize>`. */ public Long KvSlot;
 /** Rust field type: `Option<(i64, u128)>`. */ public Pair<Long, BigInteger> SaveTarget;
 /** Rust field type: `Option<(i64, i64)>`. */ public Pair<Long, Long> DecodeSnap;
 /** Rust field type: `u64`. */ public long DecodePlan;
 /** Rust field type: `i64`. */ public long CachedTokens;
 /** Rust field type: `Option<i32>`. */ public Integer StopReason;
 /** Rust field type: `Vec<i32>`. */ public int[] Drafts;
 /** Rust field type: `Vec<f64>`. */ public double[] Accept;
 /** Rust field type: `i64`. */ public long InflightDrafts;
 public Request(){}
 public Request(long p0, long p1, Status p2, int[] p3, long p4, long p5, long p6, long p7, long p8, Integer p9, boolean p10, int[] p11, long p12, double p13, int p14, Pair<Long, Long>[] p15, java.math.BigInteger p16, Sampling p17, Long p18, Pair<Long, BigInteger> p19, Pair<Long, Long> p20, long p21, long p22, Integer p23, int[] p24, double[] p25, long p26){
  this.Handle=p0;
  this.Rank=p1;
  this.Status=p2;
  this.Tokens=p3;
  this.NumPrompt=p4;
  this.Computed=p5;
  this.Placeholders=p6;
  this.MaxTokens=p7;
  this.MinTokens=p8;
  this.Eos=p9;
  this.IgnoreEos=p10;
  this.StopIds=p11;
  this.Priority=p12;
  this.Arrival=p13;
  this.Flags=p14;
  this.Spans=p15;
  this.HashExtra=p16;
  this.Sampling=p17;
  this.KvSlot=p18;
  this.SaveTarget=p19;
  this.DecodeSnap=p20;
  this.DecodePlan=p21;
  this.CachedTokens=p22;
  this.StopReason=p23;
  this.Drafts=p24;
  this.Accept=p25;
  this.InflightDrafts=p26;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public long GetRank(){return Rank;} public void SetRank(long v){this.Rank=v;}
 public Status GetStatus(){return Status;} public void SetStatus(Status v){this.Status=v;}
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
 public long GetNumPrompt(){return NumPrompt;} public void SetNumPrompt(long v){this.NumPrompt=v;}
 public long GetComputed(){return Computed;} public void SetComputed(long v){this.Computed=v;}
 public long GetPlaceholders(){return Placeholders;} public void SetPlaceholders(long v){this.Placeholders=v;}
 public long GetMaxTokens(){return MaxTokens;} public void SetMaxTokens(long v){this.MaxTokens=v;}
 public long GetMinTokens(){return MinTokens;} public void SetMinTokens(long v){this.MinTokens=v;}
 public Integer GetEos(){return Eos;} public void SetEos(Integer v){this.Eos=v;}
 public boolean GetIgnoreEos(){return IgnoreEos;} public void SetIgnoreEos(boolean v){this.IgnoreEos=v;}
 public int[] GetStopIds(){return StopIds;} public void SetStopIds(int[] v){this.StopIds=v;}
 public long GetPriority(){return Priority;} public void SetPriority(long v){this.Priority=v;}
 public double GetArrival(){return Arrival;} public void SetArrival(double v){this.Arrival=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public Pair<Long, Long>[] GetSpans(){return Spans;} public void SetSpans(Pair<Long, Long>[] v){this.Spans=v;}
 public java.math.BigInteger GetHashExtra(){return HashExtra;} public void SetHashExtra(java.math.BigInteger v){this.HashExtra=v;}
 public Sampling GetSampling(){return Sampling;} public void SetSampling(Sampling v){this.Sampling=v;}
 public Long GetKvSlot(){return KvSlot;} public void SetKvSlot(Long v){this.KvSlot=v;}
 public Pair<Long, BigInteger> GetSaveTarget(){return SaveTarget;} public void SetSaveTarget(Pair<Long, BigInteger> v){this.SaveTarget=v;}
 public Pair<Long, Long> GetDecodeSnap(){return DecodeSnap;} public void SetDecodeSnap(Pair<Long, Long> v){this.DecodeSnap=v;}
 public long GetDecodePlan(){return DecodePlan;} public void SetDecodePlan(long v){this.DecodePlan=v;}
 public long GetCachedTokens(){return CachedTokens;} public void SetCachedTokens(long v){this.CachedTokens=v;}
 public Integer GetStopReason(){return StopReason;} public void SetStopReason(Integer v){this.StopReason=v;}
 public int[] GetDrafts(){return Drafts;} public void SetDrafts(int[] v){this.Drafts=v;}
 public double[] GetAccept(){return Accept;} public void SetAccept(double[] v){this.Accept=v;}
 public long GetInflightDrafts(){return InflightDrafts;} public void SetInflightDrafts(long v){this.InflightDrafts=v;}
}
