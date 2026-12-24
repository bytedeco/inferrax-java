package org.bytedeco.inferrax.ui;
import java.nio.file.Path;
/** Transpiled from Rust `src/ui.rs` struct LiveReqView (full field-for-field transpilation). */
public final class LiveReqView {
 /** Rust field type: `String`. */ public String Method;
 /** Rust field type: `String`. */ public String Path;
 /** Rust field type: `bool`. */ public boolean Stream;
 /** Rust field type: `usize`. */ public long PromptTokens;
 /** Rust field type: `usize`. */ public long CachedTokens;
 /** Rust field type: `usize`. */ public long OutputTokens;
 /** Rust field type: `f64`. */ public double ElapsedMs;
 /** Rust field type: `Option<f64>`. */ public Double TtftMs;
 /** Rust field type: `f64`. */ public double LiveTokS;
 public LiveReqView(){}
 public LiveReqView(String p0, String p1, boolean p2, long p3, long p4, long p5, double p6, Double p7, double p8){
  this.Method=p0;
  this.Path=p1;
  this.Stream=p2;
  this.PromptTokens=p3;
  this.CachedTokens=p4;
  this.OutputTokens=p5;
  this.ElapsedMs=p6;
  this.TtftMs=p7;
  this.LiveTokS=p8;
 }
 public String GetMethod(){return Method;} public void SetMethod(String v){this.Method=v;}
 public String GetPath(){return Path;} public void SetPath(String v){this.Path=v;}
 public boolean GetStream(){return Stream;} public void SetStream(boolean v){this.Stream=v;}
 public long GetPromptTokens(){return PromptTokens;} public void SetPromptTokens(long v){this.PromptTokens=v;}
 public long GetCachedTokens(){return CachedTokens;} public void SetCachedTokens(long v){this.CachedTokens=v;}
 public long GetOutputTokens(){return OutputTokens;} public void SetOutputTokens(long v){this.OutputTokens=v;}
 public double GetElapsedMs(){return ElapsedMs;} public void SetElapsedMs(double v){this.ElapsedMs=v;}
 public Double GetTtftMs(){return TtftMs;} public void SetTtftMs(Double v){this.TtftMs=v;}
 public double GetLiveTokS(){return LiveTokS;} public void SetLiveTokS(double v){this.LiveTokS=v;}
}
