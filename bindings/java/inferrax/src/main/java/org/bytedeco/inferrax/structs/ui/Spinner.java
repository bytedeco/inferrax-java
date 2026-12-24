package org.bytedeco.inferrax.structs.ui;
/** Transpiled from Rust `src/ui.rs` struct Spinner (full field-for-field transpilation). */
public final class Spinner {
 /** Rust field type: `Arc<AtomicBool>`. */ public Object Stop;
 /** Rust field type: `Option<JoinHandle<()>>`. */ public Object Handle;
 /** Rust field type: `Instant`. */ public long Started;
 /** Rust field type: `Style`. */ public Object St;
 /** Rust field type: `String`. */ public String Label;
 public Spinner(){}
 public Spinner(Object p0, Object p1, long p2, Object p3, String p4){
  this.Stop=p0;
  this.Handle=p1;
  this.Started=p2;
  this.St=p3;
  this.Label=p4;
 }
 public Object GetStop(){return Stop;} public void SetStop(Object v){this.Stop=v;}
 public Object GetHandle(){return Handle;} public void SetHandle(Object v){this.Handle=v;}
 public long GetStarted(){return Started;} public void SetStarted(long v){this.Started=v;}
 public Object GetSt(){return St;} public void SetSt(Object v){this.St=v;}
 public String GetLabel(){return Label;} public void SetLabel(String v){this.Label=v;}
}
