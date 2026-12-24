package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct EngineQueue (full field-for-field transpilation). */
public final class EngineQueue {
 /** Rust field type: `Mutex<(Vec<EngineMsg>, bool)>`. */ public Object Lock;
 /** Rust field type: `Condvar`. */ public Object Cv;
 public EngineQueue(){}
 public EngineQueue(Object p0, Object p1){
  this.Lock=p0;
  this.Cv=p1;
 }
 public Object GetLock(){return Lock;} public void SetLock(Object v){this.Lock=v;}
 public Object GetCv(){return Cv;} public void SetCv(Object v){this.Cv=v;}
}
