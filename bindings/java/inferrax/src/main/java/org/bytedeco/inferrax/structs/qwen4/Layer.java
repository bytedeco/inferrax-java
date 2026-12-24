package org.bytedeco.inferrax.structs.qwen4;
/** Transpiled from Rust `src/qwen4.rs` struct Layer (full field-for-field transpilation). */
public final class Layer {
 /** Rust field type: `qwen::Layer`. */ public Object Block;
 /** Rust field type: `Option<Ple>`. */ public Object Ple;
 /** Rust field type: `Rc<LayerMeta>`. */ public Object Meta;
 public Layer(){}
 public Layer(Object p0, Object p1, Object p2){
  this.Block=p0;
  this.Ple=p1;
  this.Meta=p2;
 }
 public Object GetBlock(){return Block;} public void SetBlock(Object v){this.Block=v;}
 public Object GetPle(){return Ple;} public void SetPle(Object v){this.Ple=v;}
 public Object GetMeta(){return Meta;} public void SetMeta(Object v){this.Meta=v;}
}
