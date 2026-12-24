package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct ChatTurn (full field-for-field transpilation). */
public final class ChatTurn {
 /** Rust field type: `String`. */ public String Role;
 /** Rust field type: `String`. */ public String Content;
 /** Rust field type: `String`. */ public String Reasoning;
 public ChatTurn(){}
 public ChatTurn(String p0, String p1, String p2){
  this.Role=p0;
  this.Content=p1;
  this.Reasoning=p2;
 }
 public String GetRole(){return Role;} public void SetRole(String v){this.Role=v;}
 public String GetContent(){return Content;} public void SetContent(String v){this.Content=v;}
 public String GetReasoning(){return Reasoning;} public void SetReasoning(String v){this.Reasoning=v;}
}
