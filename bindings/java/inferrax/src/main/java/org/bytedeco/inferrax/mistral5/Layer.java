package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.qwen.Attention;
/** Transpiled from Rust `src/mistral5.rs` struct Layer (full field-for-field transpilation). */
public final class Layer {
 /** Rust field type: `Attention`. */ public Attention Attention;
 /** Rust field type: `Ffn`. */ public Ffn Ffn;
 public Layer(){}
 public Layer(Attention p0, Ffn p1){
  this.Attention=p0;
  this.Ffn=p1;
 }
 public Attention GetAttention(){return Attention;} public void SetAttention(Attention v){this.Attention=v;}
 public Ffn GetFfn(){return Ffn;} public void SetFfn(Ffn v){this.Ffn=v;}
}
