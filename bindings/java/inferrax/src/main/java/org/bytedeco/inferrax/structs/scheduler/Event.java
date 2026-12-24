package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct Event (full field-for-field transpilation). */
public final class Event {
 /** Rust field type: `String`. */ public String Id;
 /** Rust field type: `Option<u32>`. */ public Integer Token;
 /** Rust field type: `bool`. */ public boolean Finished;
 /** Rust field type: `Option<String>`. */ public String Error;
 public Event(){}
 public Event(String p0, Integer p1, boolean p2, String p3){
  this.Id=p0;
  this.Token=p1;
  this.Finished=p2;
  this.Error=p3;
 }
 public String GetId(){return Id;} public void SetId(String v){this.Id=v;}
 public Integer GetToken(){return Token;} public void SetToken(Integer v){this.Token=v;}
 public boolean GetFinished(){return Finished;} public void SetFinished(boolean v){this.Finished=v;}
 public String GetError(){return Error;} public void SetError(String v){this.Error=v;}
}
