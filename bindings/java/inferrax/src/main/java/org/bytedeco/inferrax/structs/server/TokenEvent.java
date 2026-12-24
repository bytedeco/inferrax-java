package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct TokenEvent (full field-for-field transpilation). */
public final class TokenEvent {
 /** Rust field type: `Option<u32>`. */ public Integer Token;
 /** Rust field type: `bool`. */ public boolean Finished;
 /** Rust field type: `Option<String>`. */ public String Error;
 public TokenEvent(){}
 public TokenEvent(Integer p0, boolean p1, String p2){
  this.Token=p0;
  this.Finished=p1;
  this.Error=p2;
 }
 public Integer GetToken(){return Token;} public void SetToken(Integer v){this.Token=v;}
 public boolean GetFinished(){return Finished;} public void SetFinished(boolean v){this.Finished=v;}
 public String GetError(){return Error;} public void SetError(String v){this.Error=v;}
}
