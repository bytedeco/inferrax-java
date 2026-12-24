package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Layer (full field-for-field transpilation). */
public final class Layer {
 /** Rust field type: `Attention`. */ public Object Attention;
 /** Rust field type: `Ffn`. */ public Object Ffn;
 public Layer(){}
 public Layer(Object p0, Object p1){
  this.Attention=p0;
  this.Ffn=p1;
 }
 public Object GetAttention(){return Attention;} public void SetAttention(Object v){this.Attention=v;}
 public Object GetFfn(){return Ffn;} public void SetFfn(Object v){this.Ffn=v;}
}
