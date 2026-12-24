package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.lib.Shape;
import org.bytedeco.inferrax.lib.Weights;
import org.bytedeco.inferrax.qwen4.Ple;
import org.bytedeco.inferrax.linear.attention.prefix.DeltaLog;
/** Transpiled from Rust `src/linear/attention.rs` struct AttentionLayer (full field-for-field transpilation). */
public final class AttentionLayer {
 /** Rust field type: `[*mut *mut c_void; 8]`. */ public long[] States;
 /** Rust field type: `[*mut c_void; 8]`. */ public long[] Sources;
 /** Rust field type: `[DeltaLog; 8]`. */ public DeltaLog[] Logs;
 /** Rust field type: `[u32; 8]`. */ public int[] QkSlots;
 /** Rust field type: `usize`. */ public long Sequences;
 /** Rust field type: `Shape`. */ public Shape Shape;
 /** Rust field type: `*const NativeProjection`. */ public long Jobs;
 /** Rust field type: `*const f32`. */ public long Weights;
 /** Rust field type: `*mut c_void`. */ public long WeightsBuf;
 /** Rust field type: `usize`. */ public long WeightCount;
 /** Rust field type: `*const RouteChain`. */ public long Chain;
 /** Rust field type: `*mut CachedExperts`. */ public long Cache;
 /** Rust field type: `*mut f32`. */ public long Capture;
 /** Rust field type: `*const PleLayer`. */ public long Ple;
 /** Rust field type: `QsaShape`. */ public QsaShape Qsa;
 /** Rust field type: `[*mut *mut c_void; 8]`. */ public long[] QsaRawStates;
 /** Rust field type: `[*mut *mut c_void; 8]`. */ public long[] QsaBlockStates;
 /** Rust field type: `*const u32`. */ public long MropePos;
 /** Rust field type: `*const u32`. */ public long QsaBlkMropePos;
 /** Rust field type: `u64`. */ public long MropeAxisLo;
 /** Rust field type: `u64`. */ public long MropeAxisHi;
 public AttentionLayer(){}
 public AttentionLayer(long[] p0, long[] p1, DeltaLog[] p2, int[] p3, long p4, Shape p5, long p6, long p7, long p8, long p9, long p10, long p11, long p12, long p13, QsaShape p14, long[] p15, long[] p16, long p17, long p18, long p19, long p20){
  this.States=p0;
  this.Sources=p1;
  this.Logs=p2;
  this.QkSlots=p3;
  this.Sequences=p4;
  this.Shape=p5;
  this.Jobs=p6;
  this.Weights=p7;
  this.WeightsBuf=p8;
  this.WeightCount=p9;
  this.Chain=p10;
  this.Cache=p11;
  this.Capture=p12;
  this.Ple=p13;
  this.Qsa=p14;
  this.QsaRawStates=p15;
  this.QsaBlockStates=p16;
  this.MropePos=p17;
  this.QsaBlkMropePos=p18;
  this.MropeAxisLo=p19;
  this.MropeAxisHi=p20;
 }
 public long[] GetStates(){return States;} public void SetStates(long[] v){this.States=v;}
 public long[] GetSources(){return Sources;} public void SetSources(long[] v){this.Sources=v;}
 public DeltaLog[] GetLogs(){return Logs;} public void SetLogs(DeltaLog[] v){this.Logs=v;}
 public int[] GetQkSlots(){return QkSlots;} public void SetQkSlots(int[] v){this.QkSlots=v;}
 public long GetSequences(){return Sequences;} public void SetSequences(long v){this.Sequences=v;}
 public Shape GetShape(){return Shape;} public void SetShape(Shape v){this.Shape=v;}
 public long GetJobs(){return Jobs;} public void SetJobs(long v){this.Jobs=v;}
 public long GetWeights(){return Weights;} public void SetWeights(long v){this.Weights=v;}
 public long GetWeightsBuf(){return WeightsBuf;} public void SetWeightsBuf(long v){this.WeightsBuf=v;}
 public long GetWeightCount(){return WeightCount;} public void SetWeightCount(long v){this.WeightCount=v;}
 public long GetChain(){return Chain;} public void SetChain(long v){this.Chain=v;}
 public long GetCache(){return Cache;} public void SetCache(long v){this.Cache=v;}
 public long GetCapture(){return Capture;} public void SetCapture(long v){this.Capture=v;}
 public long GetPle(){return Ple;} public void SetPle(long v){this.Ple=v;}
 public QsaShape GetQsa(){return Qsa;} public void SetQsa(QsaShape v){this.Qsa=v;}
 public long[] GetQsaRawStates(){return QsaRawStates;} public void SetQsaRawStates(long[] v){this.QsaRawStates=v;}
 public long[] GetQsaBlockStates(){return QsaBlockStates;} public void SetQsaBlockStates(long[] v){this.QsaBlockStates=v;}
 public long GetMropePos(){return MropePos;} public void SetMropePos(long v){this.MropePos=v;}
 public long GetQsaBlkMropePos(){return QsaBlkMropePos;} public void SetQsaBlkMropePos(long v){this.QsaBlkMropePos=v;}
 public long GetMropeAxisLo(){return MropeAxisLo;} public void SetMropeAxisLo(long v){this.MropeAxisLo=v;}
 public long GetMropeAxisHi(){return MropeAxisHi;} public void SetMropeAxisHi(long v){this.MropeAxisHi=v;}
}
