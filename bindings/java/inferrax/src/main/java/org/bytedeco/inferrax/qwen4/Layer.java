package org.bytedeco.inferrax.qwen4;
import org.bytedeco.inferrax.linear.swiglu.Block;
/** Transpiled from Rust `src/qwen4.rs` struct Layer (full field-for-field transpilation). */
public final class Layer {
 /** Rust field type: `qwen::Layer`. */ public Layer Block;
 /** Rust field type: `Option<Ple>`. */ public Ple Ple;
 /** Rust field type: `Rc<LayerMeta>`. */ public LayerMeta Meta;
 public Layer(){}
 public Layer(Layer p0, Ple p1, LayerMeta p2){
  this.Block=p0;
  this.Ple=p1;
  this.Meta=p2;
 }
 public Layer GetBlock(){return Block;} public void SetBlock(Layer v){this.Block=v;}
 public Ple GetPle(){return Ple;} public void SetPle(Ple v){this.Ple=v;}
 public LayerMeta GetMeta(){return Meta;} public void SetMeta(LayerMeta v){this.Meta=v;}
}
