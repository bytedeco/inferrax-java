package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct SharedState (full field-for-field transpilation). */
public final class SharedState {
 /** Rust field type: `ServerConfig`. */ public Object Config;
 /** Rust field type: `ChatTokenizer`. */ public Object Tokenizer;
 /** Rust field type: `Arc<EngineQueue>`. */ public Object Queue;
 /** Rust field type: `Arc<Mutex<LiveStats>>`. */ public Object Stats;
 /** Rust field type: `Arc<AtomicU64>`. */ public Object TotalTokensGenerated;
 /** Rust field type: `AtomicU64`. */ public Object NextReqId;
 /** Rust field type: `u64`. */ public long CreatedUnix;
 /** Rust field type: `bool`. */ public boolean DraftActive;
 /** Rust field type: `Option<String>`. */ public String SpecFormat;
 /** Rust field type: `usize`. */ public long MaxModelLen;
 /** Rust field type: `Option<VisionConfig>`. */ public Object VisionConfig;
 public SharedState(){}
 public SharedState(Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, long p6, boolean p7, String p8, long p9, Object p10){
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
 public Object GetConfig(){return Config;} public void SetConfig(Object v){this.Config=v;}
 public Object GetTokenizer(){return Tokenizer;} public void SetTokenizer(Object v){this.Tokenizer=v;}
 public Object GetQueue(){return Queue;} public void SetQueue(Object v){this.Queue=v;}
 public Object GetStats(){return Stats;} public void SetStats(Object v){this.Stats=v;}
 public Object GetTotalTokensGenerated(){return TotalTokensGenerated;} public void SetTotalTokensGenerated(Object v){this.TotalTokensGenerated=v;}
 public Object GetNextReqId(){return NextReqId;} public void SetNextReqId(Object v){this.NextReqId=v;}
 public long GetCreatedUnix(){return CreatedUnix;} public void SetCreatedUnix(long v){this.CreatedUnix=v;}
 public boolean GetDraftActive(){return DraftActive;} public void SetDraftActive(boolean v){this.DraftActive=v;}
 public String GetSpecFormat(){return SpecFormat;} public void SetSpecFormat(String v){this.SpecFormat=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public Object GetVisionConfig(){return VisionConfig;} public void SetVisionConfig(Object v){this.VisionConfig=v;}
}
