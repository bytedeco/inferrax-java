package org.bytedeco.inferrax.server;
import java.nio.file.Path;
import java.time.Instant;
/** Transpiled from Rust `src/server.rs` struct InFlightTrack (full field-for-field transpilation). */
public final class InFlightTrack {
 /** Rust field type: `String`. */ public String Id;
 /** Rust field type: `&'static str`. */ public String Method;
 /** Rust field type: `&'static str`. */ public String Path;
 /** Rust field type: `bool`. */ public boolean Stream;
 /** Rust field type: `usize`. */ public long PromptTokens;
 /** Rust field type: `usize`. */ public long CachedTokens;
 /** Rust field type: `usize`. */ public long OutputTokens;
 /** Rust field type: `Instant`. */ public long Started;
 /** Rust field type: `Option<Instant>`. */ public Long FirstTokenAt;
 public InFlightTrack(){}
 public InFlightTrack(String p0, String p1, String p2, boolean p3, long p4, long p5, long p6, long p7, Long p8){
  this.Id=p0;
  this.Method=p1;
  this.Path=p2;
  this.Stream=p3;
  this.PromptTokens=p4;
  this.CachedTokens=p5;
  this.OutputTokens=p6;
  this.Started=p7;
  this.FirstTokenAt=p8;
 }
 public String GetId(){return Id;} public void SetId(String v){this.Id=v;}
 public String GetMethod(){return Method;} public void SetMethod(String v){this.Method=v;}
 public String GetPath(){return Path;} public void SetPath(String v){this.Path=v;}
 public boolean GetStream(){return Stream;} public void SetStream(boolean v){this.Stream=v;}
 public long GetPromptTokens(){return PromptTokens;} public void SetPromptTokens(long v){this.PromptTokens=v;}
 public long GetCachedTokens(){return CachedTokens;} public void SetCachedTokens(long v){this.CachedTokens=v;}
 public long GetOutputTokens(){return OutputTokens;} public void SetOutputTokens(long v){this.OutputTokens=v;}
 public long GetStarted(){return Started;} public void SetStarted(long v){this.Started=v;}
 public Long GetFirstTokenAt(){return FirstTokenAt;} public void SetFirstTokenAt(Long v){this.FirstTokenAt=v;}
}
