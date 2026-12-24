package org.bytedeco.inferrax.server;
import java.util.concurrent.locks.Condition;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `src/server.rs` struct EngineQueue (full field-for-field transpilation). */
public final class EngineQueue {
 /** Rust field type: `Mutex<(Vec<EngineMsg>, bool)>`. */ public Pair<EngineMsg[], Boolean> Lock;
 /** Rust field type: `Condvar`. */ public Condition Cv;
 public EngineQueue(){}
 public EngineQueue(Pair<EngineMsg[], Boolean> p0, Condition p1){
  this.Lock=p0;
  this.Cv=p1;
 }
 public Pair<EngineMsg[], Boolean> GetLock(){return Lock;} public void SetLock(Pair<EngineMsg[], Boolean> v){this.Lock=v;}
 public Condition GetCv(){return Cv;} public void SetCv(Condition v){this.Cv=v;}
}
