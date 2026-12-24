package org.bytedeco.inferrax.server;
/** Transpiled from Rust `src/server.rs` struct StreamParser (full field-for-field transpilation). */
public final class StreamParser {
 /** Rust field type: `Vec<u32>`. */ public int[] AllIds;
 /** Rust field type: `usize`. */ public long EmittedBytes;
 /** Rust field type: `String`. */ public String PendingText;
 /** Rust field type: `Vec<String>`. */ public String[] StopSequences;
 /** Rust field type: `Option<String>`. */ public String MatchedStop;
 /** Rust field type: `ParseMode`. */ public ParseMode Mode;
 /** Rust field type: `&'static str`. */ public String ThinkClose;
 /** Rust field type: `String`. */ public String ToolBuf;
 /** Rust field type: `bool`. */ public boolean ParseTags;
 /** Rust field type: `u64`. */ public long CallSeq;
 /** Rust field type: `String`. */ public String ReqTag;
 public StreamParser(){}
 public StreamParser(int[] p0, long p1, String p2, String[] p3, String p4, ParseMode p5, String p6, String p7, boolean p8, long p9, String p10){
  this.AllIds=p0;
  this.EmittedBytes=p1;
  this.PendingText=p2;
  this.StopSequences=p3;
  this.MatchedStop=p4;
  this.Mode=p5;
  this.ThinkClose=p6;
  this.ToolBuf=p7;
  this.ParseTags=p8;
  this.CallSeq=p9;
  this.ReqTag=p10;
 }
 public int[] GetAllIds(){return AllIds;} public void SetAllIds(int[] v){this.AllIds=v;}
 public long GetEmittedBytes(){return EmittedBytes;} public void SetEmittedBytes(long v){this.EmittedBytes=v;}
 public String GetPendingText(){return PendingText;} public void SetPendingText(String v){this.PendingText=v;}
 public String[] GetStopSequences(){return StopSequences;} public void SetStopSequences(String[] v){this.StopSequences=v;}
 public String GetMatchedStop(){return MatchedStop;} public void SetMatchedStop(String v){this.MatchedStop=v;}
 public ParseMode GetMode(){return Mode;} public void SetMode(ParseMode v){this.Mode=v;}
 public String GetThinkClose(){return ThinkClose;} public void SetThinkClose(String v){this.ThinkClose=v;}
 public String GetToolBuf(){return ToolBuf;} public void SetToolBuf(String v){this.ToolBuf=v;}
 public boolean GetParseTags(){return ParseTags;} public void SetParseTags(boolean v){this.ParseTags=v;}
 public long GetCallSeq(){return CallSeq;} public void SetCallSeq(long v){this.CallSeq=v;}
 public String GetReqTag(){return ReqTag;} public void SetReqTag(String v){this.ReqTag=v;}
}
