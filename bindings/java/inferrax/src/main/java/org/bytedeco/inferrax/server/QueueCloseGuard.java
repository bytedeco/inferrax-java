package org.bytedeco.inferrax.server;
/** Transpiled from Rust `src/server.rs` struct QueueCloseGuard (full field-for-field transpilation). */
public final class QueueCloseGuard {
 /** Rust field type: `Arc<EngineQueue>`. */ public EngineQueue F0;
 public QueueCloseGuard(){}
 public QueueCloseGuard(EngineQueue p0){
  this.F0=p0;
 }
 public EngineQueue GetF0(){return F0;} public void SetF0(EngineQueue v){this.F0=v;}
}
