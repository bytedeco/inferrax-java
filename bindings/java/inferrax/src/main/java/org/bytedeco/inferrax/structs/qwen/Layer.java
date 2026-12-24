package org.bytedeco.inferrax.structs.qwen;
/** Transpiled from Rust `src/qwen.rs` struct Layer (full field-for-field transpilation). */
public final class Layer {
 /** Rust field type: `String`. */ public String Base;
 /** Rust field type: `mlp::Mlp`. */ public Object Mlp;
 /** Rust field type: `Attention`. */ public Object Attention;
 public Layer(){}
 public Layer(String p0, Object p1, Object p2){
  this.Base=p0;
  this.Mlp=p1;
  this.Attention=p2;
 }
 public String GetBase(){return Base;} public void SetBase(String v){this.Base=v;}
 public Object GetMlp(){return Mlp;} public void SetMlp(Object v){this.Mlp=v;}
 public Object GetAttention(){return Attention;} public void SetAttention(Object v){this.Attention=v;}
}
