package org.bytedeco.inferrax.server;
import java.nio.file.Path;
/** Transpiled from Rust `src/server.rs` struct HttpRequest (full field-for-field transpilation). */
public final class HttpRequest {
 /** Rust field type: `String`. */ public String Method;
 /** Rust field type: `String`. */ public String Path;
 /** Rust field type: `Vec<u8>`. */ public int[] Body;
 public HttpRequest(){}
 public HttpRequest(String p0, String p1, int[] p2){
  this.Method=p0;
  this.Path=p1;
  this.Body=p2;
 }
 public String GetMethod(){return Method;} public void SetMethod(String v){this.Method=v;}
 public String GetPath(){return Path;} public void SetPath(String v){this.Path=v;}
 public int[] GetBody(){return Body;} public void SetBody(int[] v){this.Body=v;}
}
