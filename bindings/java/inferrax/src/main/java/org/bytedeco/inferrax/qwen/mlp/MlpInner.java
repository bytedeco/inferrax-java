package org.bytedeco.inferrax.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct MlpInner (full field-for-field transpilation). */
public final class MlpInner {
 /** Rust field type: `String`. */ public String Base;
 /** Rust field type: `Option<Routed>`. */ public Routed Routed;
 public MlpInner(){}
 public MlpInner(String p0, Routed p1){
  this.Base=p0;
  this.Routed=p1;
 }
 public String GetBase(){return Base;} public void SetBase(String v){this.Base=v;}
 public Routed GetRouted(){return Routed;} public void SetRouted(Routed v){this.Routed=v;}
}
