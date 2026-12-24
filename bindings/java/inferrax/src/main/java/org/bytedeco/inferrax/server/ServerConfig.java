package org.bytedeco.inferrax.server;
import org.bytedeco.inferrax.surgecore.engine.sched.TokenBudget;
import org.bytedeco.inferrax.QuantFormat;
import org.bytedeco.inferrax.quant.ActQuantMode;
/** Transpiled from Rust `src/server.rs` struct ServerConfig (full field-for-field transpilation). */
public final class ServerConfig {
 /** Rust field type: `PathBuf`. */ public String ModelDir;
 /** Rust field type: `String`. */ public String ModelName;
 /** Rust field type: `String`. */ public String Host;
 /** Rust field type: `u16`. */ public int Port;
 /** Rust field type: `usize`. */ public long SharedCacheBytes;
 /** Rust field type: `usize`. */ public long ExpertCacheBytes;
 /** Rust field type: `usize`. */ public long MaxSequences;
 /** Rust field type: `Option<usize>`. */ public Long MaxModelLen;
 /** Rust field type: `usize`. */ public long TokenBudget;
 /** Rust field type: `usize`. */ public long Lookahead;
 /** Rust field type: `Option<PathBuf>`. */ public String DraftDir;
 /** Rust field type: `QuantFormat`. */ public QuantFormat DraftFormat;
 /** Rust field type: `Option<f32>`. */ public Float DraftClip;
 /** Rust field type: `String`. */ public String DefaultThinking;
 /** Rust field type: `usize`. */ public long PrefixCacheEntries;
 /** Rust field type: `bool`. */ public boolean KvFp16;
 /** Rust field type: `Option<QuantFormat>`. */ public QuantFormat TargetQuant;
 /** Rust field type: `ActQuantMode`. */ public ActQuantMode ActQuant;
 /** Rust field type: `bool`. */ public boolean LogRequests;
 public ServerConfig(){}
 public ServerConfig(String p0, String p1, String p2, int p3, long p4, long p5, long p6, Long p7, long p8, long p9, String p10, QuantFormat p11, Float p12, String p13, long p14, boolean p15, QuantFormat p16, ActQuantMode p17, boolean p18){
  this.ModelDir=p0;
  this.ModelName=p1;
  this.Host=p2;
  this.Port=p3;
  this.SharedCacheBytes=p4;
  this.ExpertCacheBytes=p5;
  this.MaxSequences=p6;
  this.MaxModelLen=p7;
  this.TokenBudget=p8;
  this.Lookahead=p9;
  this.DraftDir=p10;
  this.DraftFormat=p11;
  this.DraftClip=p12;
  this.DefaultThinking=p13;
  this.PrefixCacheEntries=p14;
  this.KvFp16=p15;
  this.TargetQuant=p16;
  this.ActQuant=p17;
  this.LogRequests=p18;
 }
 public String GetModelDir(){return ModelDir;} public void SetModelDir(String v){this.ModelDir=v;}
 public String GetModelName(){return ModelName;} public void SetModelName(String v){this.ModelName=v;}
 public String GetHost(){return Host;} public void SetHost(String v){this.Host=v;}
 public int GetPort(){return Port;} public void SetPort(int v){this.Port=v;}
 public long GetSharedCacheBytes(){return SharedCacheBytes;} public void SetSharedCacheBytes(long v){this.SharedCacheBytes=v;}
 public long GetExpertCacheBytes(){return ExpertCacheBytes;} public void SetExpertCacheBytes(long v){this.ExpertCacheBytes=v;}
 public long GetMaxSequences(){return MaxSequences;} public void SetMaxSequences(long v){this.MaxSequences=v;}
 public Long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(Long v){this.MaxModelLen=v;}
 public long GetTokenBudget(){return TokenBudget;} public void SetTokenBudget(long v){this.TokenBudget=v;}
 public long GetLookahead(){return Lookahead;} public void SetLookahead(long v){this.Lookahead=v;}
 public String GetDraftDir(){return DraftDir;} public void SetDraftDir(String v){this.DraftDir=v;}
 public QuantFormat GetDraftFormat(){return DraftFormat;} public void SetDraftFormat(QuantFormat v){this.DraftFormat=v;}
 public Float GetDraftClip(){return DraftClip;} public void SetDraftClip(Float v){this.DraftClip=v;}
 public String GetDefaultThinking(){return DefaultThinking;} public void SetDefaultThinking(String v){this.DefaultThinking=v;}
 public long GetPrefixCacheEntries(){return PrefixCacheEntries;} public void SetPrefixCacheEntries(long v){this.PrefixCacheEntries=v;}
 public boolean GetKvFp16(){return KvFp16;} public void SetKvFp16(boolean v){this.KvFp16=v;}
 public QuantFormat GetTargetQuant(){return TargetQuant;} public void SetTargetQuant(QuantFormat v){this.TargetQuant=v;}
 public ActQuantMode GetActQuant(){return ActQuant;} public void SetActQuant(ActQuantMode v){this.ActQuant=v;}
 public boolean GetLogRequests(){return LogRequests;} public void SetLogRequests(boolean v){this.LogRequests=v;}
}
