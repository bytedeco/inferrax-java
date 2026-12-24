package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct ToolCall (full field-for-field transpilation). */
public final class ToolCall {
 /** Rust field type: `String`. */ public String Id;
 /** Rust field type: `String`. */ public String Name;
 /** Rust field type: `String`. */ public String ArgumentsJson;
 public ToolCall(){}
 public ToolCall(String p0, String p1, String p2){
  this.Id=p0;
  this.Name=p1;
  this.ArgumentsJson=p2;
 }
 public String GetId(){return Id;} public void SetId(String v){this.Id=v;}
 public String GetName(){return Name;} public void SetName(String v){this.Name=v;}
 public String GetArgumentsJson(){return ArgumentsJson;} public void SetArgumentsJson(String v){this.ArgumentsJson=v;}
}
