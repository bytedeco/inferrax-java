package org.bytedeco.inferrax.server;
import org.bytedeco.inferrax.surgecore.engine.Stats;
import java.util.concurrent.atomic.AtomicLong;
/** Transpiled from Rust `src/server.rs` struct ServerTelemetry (full field-for-field transpilation). */
public final class ServerTelemetry {
 /** Rust field type: `Arc<Mutex<LiveStats>>`. */ public LiveStats Stats;
 /** Rust field type: `Arc<AtomicU64>`. */ public AtomicLong TotalTokensGenerated;
 public ServerTelemetry(){}
 public ServerTelemetry(LiveStats p0, AtomicLong p1){
  this.Stats=p0;
  this.TotalTokensGenerated=p1;
 }
 public LiveStats GetStats(){return Stats;} public void SetStats(LiveStats v){this.Stats=v;}
 public AtomicLong GetTotalTokensGenerated(){return TotalTokensGenerated;} public void SetTotalTokensGenerated(AtomicLong v){this.TotalTokensGenerated=v;}
}
