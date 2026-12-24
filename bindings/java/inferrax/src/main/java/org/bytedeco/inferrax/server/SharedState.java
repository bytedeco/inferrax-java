package org.bytedeco.inferrax.server;
import org.bytedeco.inferrax.experts.Queue;
import org.bytedeco.inferrax.mistral5.Config;
import org.bytedeco.inferrax.surgecore.engine.Stats;
import java.util.concurrent.atomic.AtomicLong;
import org.bytedeco.inferrax.vision.VisionConfig;
/** Transpiled from Rust `src/server.rs` struct SharedState (full field-for-field transpilation). */
public final class SharedState {
 /** Rust field type: `ServerConfig`. */ public ServerConfig Config;
 /** Rust field type: `ChatTokenizer`. */ public ChatTokenizer Tokenizer;
 /** Rust field type: `Arc<EngineQueue>`. */ public EngineQueue Queue;
 /** Rust field type: `Arc<Mutex<LiveStats>>`. */ public LiveStats Stats;
 /** Rust field type: `Arc<AtomicU64>`. */ public AtomicLong TotalTokensGenerated;
 /** Rust field type: `AtomicU64`. */ public AtomicLong NextReqId;
 /** Rust field type: `u64`. */ public long CreatedUnix;
 /** Rust field type: `bool`. */ public boolean DraftActive;
 /** Rust field type: `Option<String>`. */ public String SpecFormat;
 /** Rust field type: `usize`. */ public long MaxModelLen;
 /** Rust field type: `Option<VisionConfig>`. */ public VisionConfig VisionConfig;
 public SharedState(){}
 public SharedState(ServerConfig p0, ChatTokenizer p1, EngineQueue p2, LiveStats p3, AtomicLong p4, AtomicLong p5, long p6, boolean p7, String p8, long p9, VisionConfig p10){
  this.Config=p0;
  this.Tokenizer=p1;
  this.Queue=p2;
  this.Stats=p3;
  this.TotalTokensGenerated=p4;
  this.NextReqId=p5;
  this.CreatedUnix=p6;
  this.DraftActive=p7;
  this.SpecFormat=p8;
  this.MaxModelLen=p9;
  this.VisionConfig=p10;
 }
 public ServerConfig GetConfig(){return Config;} public void SetConfig(ServerConfig v){this.Config=v;}
 public ChatTokenizer GetTokenizer(){return Tokenizer;} public void SetTokenizer(ChatTokenizer v){this.Tokenizer=v;}
 public EngineQueue GetQueue(){return Queue;} public void SetQueue(EngineQueue v){this.Queue=v;}
 public LiveStats GetStats(){return Stats;} public void SetStats(LiveStats v){this.Stats=v;}
 public AtomicLong GetTotalTokensGenerated(){return TotalTokensGenerated;} public void SetTotalTokensGenerated(AtomicLong v){this.TotalTokensGenerated=v;}
 public AtomicLong GetNextReqId(){return NextReqId;} public void SetNextReqId(AtomicLong v){this.NextReqId=v;}
 public long GetCreatedUnix(){return CreatedUnix;} public void SetCreatedUnix(long v){this.CreatedUnix=v;}
 public boolean GetDraftActive(){return DraftActive;} public void SetDraftActive(boolean v){this.DraftActive=v;}
 public String GetSpecFormat(){return SpecFormat;} public void SetSpecFormat(String v){this.SpecFormat=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public VisionConfig GetVisionConfig(){return VisionConfig;} public void SetVisionConfig(VisionConfig v){this.VisionConfig=v;}
}
