package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Mistral5 (full field-for-field transpilation). */
public final class Mistral5 {
 /** Rust field type: `Config`. */ public Object Cfg;
 /** Rust field type: `Engine`. */ public Object Engine;
 public Mistral5(){}
 public Mistral5(Object p0, Object p1){
  this.Cfg=p0;
  this.Engine=p1;
 }
 public Object GetCfg(){return Cfg;} public void SetCfg(Object v){this.Cfg=v;}
 public Object GetEngine(){return Engine;} public void SetEngine(Object v){this.Engine=v;}
}
