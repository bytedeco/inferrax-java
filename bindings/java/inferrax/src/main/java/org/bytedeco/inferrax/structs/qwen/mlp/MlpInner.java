package org.bytedeco.inferrax.structs.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct MlpInner (full field-for-field transpilation). */
public final class MlpInner {
 /** Rust field type: `String`. */ public String Base;
 /** Rust field type: `Option<Routed>`. */ public Object Routed;
 public MlpInner(){}
 public MlpInner(String p0, Object p1){
  this.Base=p0;
  this.Routed=p1;
 }
 public String GetBase(){return Base;} public void SetBase(String v){this.Base=v;}
 public Object GetRouted(){return Routed;} public void SetRouted(Object v){this.Routed=v;}
}
