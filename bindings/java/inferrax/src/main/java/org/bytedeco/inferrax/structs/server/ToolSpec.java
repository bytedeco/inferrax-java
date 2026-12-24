package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct ToolSpec (full field-for-field transpilation). */
public final class ToolSpec {
 /** Rust field type: `String`. */ public String Name;
 /** Rust field type: `String`. */ public String Description;
 /** Rust field type: `Value`. */ public org.json.JSONObject Parameters;
 public ToolSpec(){}
 public ToolSpec(String p0, String p1, org.json.JSONObject p2){
  this.Name=p0;
  this.Description=p1;
  this.Parameters=p2;
 }
 public String GetName(){return Name;} public void SetName(String v){this.Name=v;}
 public String GetDescription(){return Description;} public void SetDescription(String v){this.Description=v;}
 public org.json.JSONObject GetParameters(){return Parameters;} public void SetParameters(org.json.JSONObject v){this.Parameters=v;}
}
