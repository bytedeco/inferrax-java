package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct RenderOptions (full field-for-field transpilation). */
public final class RenderOptions {
 /** Rust field type: `ToolChoice`. */ public Object ToolChoice;
 /** Rust field type: `ResponseFormat`. */ public Object ResponseFormat;
 /** Rust field type: `Option<bool>`. */ public Boolean ParallelToolCalls;
 public RenderOptions(){}
 public RenderOptions(Object p0, Object p1, Boolean p2){
  this.ToolChoice=p0;
  this.ResponseFormat=p1;
  this.ParallelToolCalls=p2;
 }
 public Object GetToolChoice(){return ToolChoice;} public void SetToolChoice(Object v){this.ToolChoice=v;}
 public Object GetResponseFormat(){return ResponseFormat;} public void SetResponseFormat(Object v){this.ResponseFormat=v;}
 public Boolean GetParallelToolCalls(){return ParallelToolCalls;} public void SetParallelToolCalls(Boolean v){this.ParallelToolCalls=v;}
}
