package org.bytedeco.inferrax.structs.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct Mlp (full field-for-field transpilation). */
public final class Mlp {
 /** Rust field type: `std::rc::Rc<MlpInner>`. */ public Object Inner;
 public Mlp(){}
 public Mlp(Object p0){
  this.Inner=p0;
 }
 public Object GetInner(){return Inner;} public void SetInner(Object v){this.Inner=v;}
}
