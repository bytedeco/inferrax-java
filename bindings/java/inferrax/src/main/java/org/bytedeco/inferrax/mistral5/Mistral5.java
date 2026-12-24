package org.bytedeco.inferrax.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Mistral5 (full field-for-field transpilation). */
public final class Mistral5 {
 /** Rust field type: `Config`. */ public Config Cfg;
 /** Rust field type: `Engine`. */ public Engine Engine;
 public Mistral5(){}
 public Mistral5(Config p0, Engine p1){
  this.Cfg=p0;
  this.Engine=p1;
 }
 public Config GetCfg(){return Cfg;} public void SetCfg(Config v){this.Cfg=v;}
 public Engine GetEngine(){return Engine;} public void SetEngine(Engine v){this.Engine=v;}
}
