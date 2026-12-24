package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct ServerTelemetry (full field-for-field transpilation). */
public final class ServerTelemetry {
 /** Rust field type: `Arc<Mutex<LiveStats>>`. */ public Object Stats;
 /** Rust field type: `Arc<AtomicU64>`. */ public Object TotalTokensGenerated;
 public ServerTelemetry(){}
 public ServerTelemetry(Object p0, Object p1){
  this.Stats=p0;
  this.TotalTokensGenerated=p1;
 }
 public Object GetStats(){return Stats;} public void SetStats(Object v){this.Stats=v;}
 public Object GetTotalTokensGenerated(){return TotalTokensGenerated;} public void SetTotalTokensGenerated(Object v){this.TotalTokensGenerated=v;}
}
