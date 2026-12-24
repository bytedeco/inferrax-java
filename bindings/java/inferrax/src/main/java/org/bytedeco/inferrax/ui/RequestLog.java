package org.bytedeco.inferrax.ui;
import java.nio.file.Path;
import org.bytedeco.inferrax.surgecore.engine.Status;
/** Transpiled from Rust `src/ui.rs` struct RequestLog (full field-for-field transpilation). */
public final class RequestLog {
 /** Rust field type: `&'a str`. */ public String Method;
 /** Rust field type: `&'a str`. */ public String Path;
 /** Rust field type: `u16`. */ public int Status;
 /** Rust field type: `bool`. */ public boolean Stream;
 /** Rust field type: `usize`. */ public long PromptTokens;
 /** Rust field type: `usize`. */ public long CachedTokens;
 /** Rust field type: `usize`. */ public long MissLcp;
 /** Rust field type: `usize`. */ public long MissCachedLen;
 /** Rust field type: `usize`. */ public long OutputTokens;
 /** Rust field type: `f64`. */ public double ElapsedMs;
 /** Rust field type: `Option<f64>`. */ public Double TtftMs;
 /** Rust field type: `bool`. */ public boolean UsedThinking;
 /** Rust field type: `bool`. */ public boolean UsedTools;
 public RequestLog(){}
 public RequestLog(String p0, String p1, int p2, boolean p3, long p4, long p5, long p6, long p7, long p8, double p9, Double p10, boolean p11, boolean p12){
  this.Method=p0;
  this.Path=p1;
  this.Status=p2;
  this.Stream=p3;
  this.PromptTokens=p4;
  this.CachedTokens=p5;
  this.MissLcp=p6;
  this.MissCachedLen=p7;
  this.OutputTokens=p8;
  this.ElapsedMs=p9;
  this.TtftMs=p10;
  this.UsedThinking=p11;
  this.UsedTools=p12;
 }
 public String GetMethod(){return Method;} public void SetMethod(String v){this.Method=v;}
 public String GetPath(){return Path;} public void SetPath(String v){this.Path=v;}
 public int GetStatus(){return Status;} public void SetStatus(int v){this.Status=v;}
 public boolean GetStream(){return Stream;} public void SetStream(boolean v){this.Stream=v;}
 public long GetPromptTokens(){return PromptTokens;} public void SetPromptTokens(long v){this.PromptTokens=v;}
 public long GetCachedTokens(){return CachedTokens;} public void SetCachedTokens(long v){this.CachedTokens=v;}
 public long GetMissLcp(){return MissLcp;} public void SetMissLcp(long v){this.MissLcp=v;}
 public long GetMissCachedLen(){return MissCachedLen;} public void SetMissCachedLen(long v){this.MissCachedLen=v;}
 public long GetOutputTokens(){return OutputTokens;} public void SetOutputTokens(long v){this.OutputTokens=v;}
 public double GetElapsedMs(){return ElapsedMs;} public void SetElapsedMs(double v){this.ElapsedMs=v;}
 public Double GetTtftMs(){return TtftMs;} public void SetTtftMs(Double v){this.TtftMs=v;}
 public boolean GetUsedThinking(){return UsedThinking;} public void SetUsedThinking(boolean v){this.UsedThinking=v;}
 public boolean GetUsedTools(){return UsedTools;} public void SetUsedTools(boolean v){this.UsedTools=v;}
}
