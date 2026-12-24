package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/plan.rs` struct Events (full field-for-field transpilation). */
public final class Events {
 /** Rust field type: `Vec<Handle>`. */ public Object[] Handles;
 /** Rust field type: `Vec<i32>`. */ public int[] TokenOffsets;
 /** Rust field type: `Vec<i32>`. */ public int[] Tokens;
 /** Rust field type: `Vec<i32>`. */ public int[] LogprobStarts;
 /** Rust field type: `Vec<i8>`. */ public int[] Finish;
 /** Rust field type: `Vec<i32>`. */ public int[] StopToken;
 /** Rust field type: `Vec<i32>`. */ public int[] CachedTokens;
 /** Rust field type: `Vec<Handle>`. */ public Object[] FinishedAll;
 public Events(){}
 public Events(Object[] p0, int[] p1, int[] p2, int[] p3, int[] p4, int[] p5, int[] p6, Object[] p7){
  this.Handles=p0;
  this.TokenOffsets=p1;
  this.Tokens=p2;
  this.LogprobStarts=p3;
  this.Finish=p4;
  this.StopToken=p5;
  this.CachedTokens=p6;
  this.FinishedAll=p7;
 }
 public Object[] GetHandles(){return Handles;} public void SetHandles(Object[] v){this.Handles=v;}
 public int[] GetTokenOffsets(){return TokenOffsets;} public void SetTokenOffsets(int[] v){this.TokenOffsets=v;}
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
 public int[] GetLogprobStarts(){return LogprobStarts;} public void SetLogprobStarts(int[] v){this.LogprobStarts=v;}
 public int[] GetFinish(){return Finish;} public void SetFinish(int[] v){this.Finish=v;}
 public int[] GetStopToken(){return StopToken;} public void SetStopToken(int[] v){this.StopToken=v;}
 public int[] GetCachedTokens(){return CachedTokens;} public void SetCachedTokens(int[] v){this.CachedTokens=v;}
 public Object[] GetFinishedAll(){return FinishedAll;} public void SetFinishedAll(Object[] v){this.FinishedAll=v;}
}
