package org.bytedeco.inferrax.server;
/** Transpiled from Rust `src/server.rs` struct RenderOptions (full field-for-field transpilation). */
public final class RenderOptions {
 /** Rust field type: `ToolChoice`. */ public ToolChoice ToolChoice;
 /** Rust field type: `ResponseFormat`. */ public ResponseFormat ResponseFormat;
 /** Rust field type: `Option<bool>`. */ public Boolean ParallelToolCalls;
 public RenderOptions(){}
 public RenderOptions(ToolChoice p0, ResponseFormat p1, Boolean p2){
  this.ToolChoice=p0;
  this.ResponseFormat=p1;
  this.ParallelToolCalls=p2;
 }
 public ToolChoice GetToolChoice(){return ToolChoice;} public void SetToolChoice(ToolChoice v){this.ToolChoice=v;}
 public ResponseFormat GetResponseFormat(){return ResponseFormat;} public void SetResponseFormat(ResponseFormat v){this.ResponseFormat=v;}
 public Boolean GetParallelToolCalls(){return ParallelToolCalls;} public void SetParallelToolCalls(Boolean v){this.ParallelToolCalls=v;}
}
