package org.bytedeco.inferrax.server;
/** Transpiled from Rust `src/server.rs` struct ChatMessage (full field-for-field transpilation). */
public final class ChatMessage {
 /** Rust field type: `String`. */ public String Role;
 /** Rust field type: `String`. */ public String Content;
 /** Rust field type: `String`. */ public String Reasoning;
 /** Rust field type: `Vec<ToolCall>`. */ public ToolCall[] ToolCalls;
 public ChatMessage(){}
 public ChatMessage(String p0, String p1, String p2, ToolCall[] p3){
  this.Role=p0;
  this.Content=p1;
  this.Reasoning=p2;
  this.ToolCalls=p3;
 }
 public String GetRole(){return Role;} public void SetRole(String v){this.Role=v;}
 public String GetContent(){return Content;} public void SetContent(String v){this.Content=v;}
 public String GetReasoning(){return Reasoning;} public void SetReasoning(String v){this.Reasoning=v;}
 public ToolCall[] GetToolCalls(){return ToolCalls;} public void SetToolCalls(ToolCall[] v){this.ToolCalls=v;}
}
