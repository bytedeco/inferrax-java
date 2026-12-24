package org.bytedeco.inferrax.server;
/** Transpiled from Rust `src/server.rs` struct AnthropicSseState (full field-for-field transpilation). */
public final class AnthropicSseState {
 /** Rust field type: `AnthropicBlock`. */ public AnthropicBlock Open;
 /** Rust field type: `usize`. */ public long NextIdx;
 /** Rust field type: `bool`. */ public boolean SawToolUse;
 public AnthropicSseState(){}
 public AnthropicSseState(AnthropicBlock p0, long p1, boolean p2){
  this.Open=p0;
  this.NextIdx=p1;
  this.SawToolUse=p2;
 }
 public AnthropicBlock GetOpen(){return Open;} public void SetOpen(AnthropicBlock v){this.Open=v;}
 public long GetNextIdx(){return NextIdx;} public void SetNextIdx(long v){this.NextIdx=v;}
 public boolean GetSawToolUse(){return SawToolUse;} public void SetSawToolUse(boolean v){this.SawToolUse=v;}
}
