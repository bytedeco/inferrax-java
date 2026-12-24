package org.bytedeco.inferrax.ui;
import java.nio.file.Path;
import org.bytedeco.inferrax.surgecore.engine.Status;
/** Transpiled from Rust `src/ui.rs` struct CompletedReqView (full field-for-field transpilation). */
public final class CompletedReqView {
 /** Rust field type: `String`. */ public String Clock;
 /** Rust field type: `String`. */ public String Method;
 /** Rust field type: `String`. */ public String Path;
 /** Rust field type: `u16`. */ public int Status;
 /** Rust field type: `bool`. */ public boolean Stream;
 /** Rust field type: `usize`. */ public long PromptTokens;
 /** Rust field type: `usize`. */ public long CachedTokens;
 /** Rust field type: `usize`. */ public long MissLcp;
 /** Rust field type: `usize`. */ public long MissCachedLen;
 /** Rust field type: `usize`. */ public long OutputTokens;
 /** Rust field type: `f64`. */ public double ElapsedMs;
 /** Rust field type: `Option<f64>`. */ public Double TtftMs;
 /** Rust field type: `f64`. */ public double TokS;
 /** Rust field type: `bool`. */ public boolean UsedThinking;
 /** Rust field type: `bool`. */ public boolean UsedTools;
 public CompletedReqView(){}
 public CompletedReqView(String p0, String p1, String p2, int p3, boolean p4, long p5, long p6, long p7, long p8, long p9, double p10, Double p11, double p12, boolean p13, boolean p14){
  this.Clock=p0;
  this.Method=p1;
  this.Path=p2;
  this.Status=p3;
  this.Stream=p4;
  this.PromptTokens=p5;
  this.CachedTokens=p6;
  this.MissLcp=p7;
  this.MissCachedLen=p8;
  this.OutputTokens=p9;
  this.ElapsedMs=p10;
  this.TtftMs=p11;
  this.TokS=p12;
  this.UsedThinking=p13;
  this.UsedTools=p14;
 }
 public String GetClock(){return Clock;} public void SetClock(String v){this.Clock=v;}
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
 public double GetTokS(){return TokS;} public void SetTokS(double v){this.TokS=v;}
 public boolean GetUsedThinking(){return UsedThinking;} public void SetUsedThinking(boolean v){this.UsedThinking=v;}
 public boolean GetUsedTools(){return UsedTools;} public void SetUsedTools(boolean v){this.UsedTools=v;}
}
