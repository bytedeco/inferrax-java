package org.bytedeco.inferrax.ui;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
/** Transpiled from Rust `src/ui.rs` struct Spinner (full field-for-field transpilation). */
public final class Spinner {
 /** Rust field type: `Arc<AtomicBool>`. */ public AtomicBoolean Stop;
 /** Rust field type: `Option<JoinHandle<()>>`. */ public Thread Handle;
 /** Rust field type: `Instant`. */ public long Started;
 /** Rust field type: `Style`. */ public Style St;
 /** Rust field type: `String`. */ public String Label;
 public Spinner(){}
 public Spinner(AtomicBoolean p0, Thread p1, long p2, Style p3, String p4){
  this.Stop=p0;
  this.Handle=p1;
  this.Started=p2;
  this.St=p3;
  this.Label=p4;
 }
 public AtomicBoolean GetStop(){return Stop;} public void SetStop(AtomicBoolean v){this.Stop=v;}
 public Thread GetHandle(){return Handle;} public void SetHandle(Thread v){this.Handle=v;}
 public long GetStarted(){return Started;} public void SetStarted(long v){this.Started=v;}
 public Style GetSt(){return St;} public void SetSt(Style v){this.St=v;}
 public String GetLabel(){return Label;} public void SetLabel(String v){this.Label=v;}
}
