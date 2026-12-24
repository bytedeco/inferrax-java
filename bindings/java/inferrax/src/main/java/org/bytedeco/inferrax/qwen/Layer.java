package org.bytedeco.inferrax.qwen;
import org.bytedeco.inferrax.mistral5.Attention;
import org.bytedeco.inferrax.qwen.mlp.Mlp;
/** Transpiled from Rust `src/qwen.rs` struct Layer (full field-for-field transpilation). */
public final class Layer {
 /** Rust field type: `String`. */ public String Base;
 /** Rust field type: `mlp::Mlp`. */ public Mlp Mlp;
 /** Rust field type: `Attention`. */ public Attention Attention;
 public Layer(){}
 public Layer(String p0, Mlp p1, Attention p2){
  this.Base=p0;
  this.Mlp=p1;
  this.Attention=p2;
 }
 public String GetBase(){return Base;} public void SetBase(String v){this.Base=v;}
 public Mlp GetMlp(){return Mlp;} public void SetMlp(Mlp v){this.Mlp=v;}
 public Attention GetAttention(){return Attention;} public void SetAttention(Attention v){this.Attention=v;}
}
