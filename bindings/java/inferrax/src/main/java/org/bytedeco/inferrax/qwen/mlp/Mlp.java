package org.bytedeco.inferrax.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct Mlp (full field-for-field transpilation). */
public final class Mlp {
 /** Rust field type: `std::rc::Rc<MlpInner>`. */ public MlpInner Inner;
 public Mlp(){}
 public Mlp(MlpInner p0){
  this.Inner=p0;
 }
 public MlpInner GetInner(){return Inner;} public void SetInner(MlpInner v){this.Inner=v;}
}
