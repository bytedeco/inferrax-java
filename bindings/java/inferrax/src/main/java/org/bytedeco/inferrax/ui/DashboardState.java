package org.bytedeco.inferrax.ui;
import java.time.Instant;
/** Transpiled from Rust `src/ui.rs` struct DashboardState (full field-for-field transpilation). */
public final class DashboardState {
 /** Rust field type: `Instant`. */ public long Started;
 /** Rust field type: `Instant`. */ public long LastSampleAt;
 /** Rust field type: `u64`. */ public long LastTotalTokens;
 /** Rust field type: `usize`. */ public long Tick;
 /** Rust field type: `VecDeque<f64>`. */ public double[] TpsHistory;
 /** Rust field type: `VecDeque<f64>`. */ public double[] MemGibHistory;
 /** Rust field type: `VecDeque<f64>`. */ public double[] TtftMsHistory;
 /** Rust field type: `f64`. */ public double PeakTps;
 /** Rust field type: `u64`. */ public long LastCompletedCount;
 public DashboardState(){}
 public DashboardState(long p0, long p1, long p2, long p3, double[] p4, double[] p5, double[] p6, double p7, long p8){
  this.Started=p0;
  this.LastSampleAt=p1;
  this.LastTotalTokens=p2;
  this.Tick=p3;
  this.TpsHistory=p4;
  this.MemGibHistory=p5;
  this.TtftMsHistory=p6;
  this.PeakTps=p7;
  this.LastCompletedCount=p8;
 }
 public long GetStarted(){return Started;} public void SetStarted(long v){this.Started=v;}
 public long GetLastSampleAt(){return LastSampleAt;} public void SetLastSampleAt(long v){this.LastSampleAt=v;}
 public long GetLastTotalTokens(){return LastTotalTokens;} public void SetLastTotalTokens(long v){this.LastTotalTokens=v;}
 public long GetTick(){return Tick;} public void SetTick(long v){this.Tick=v;}
 public double[] GetTpsHistory(){return TpsHistory;} public void SetTpsHistory(double[] v){this.TpsHistory=v;}
 public double[] GetMemGibHistory(){return MemGibHistory;} public void SetMemGibHistory(double[] v){this.MemGibHistory=v;}
 public double[] GetTtftMsHistory(){return TtftMsHistory;} public void SetTtftMsHistory(double[] v){this.TtftMsHistory=v;}
 public double GetPeakTps(){return PeakTps;} public void SetPeakTps(double v){this.PeakTps=v;}
 public long GetLastCompletedCount(){return LastCompletedCount;} public void SetLastCompletedCount(long v){this.LastCompletedCount=v;}
}
