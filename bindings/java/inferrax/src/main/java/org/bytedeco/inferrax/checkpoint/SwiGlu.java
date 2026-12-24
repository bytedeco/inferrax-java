package org.bytedeco.inferrax.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct SwiGlu (full field-for-field transpilation). */
public final class SwiGlu {
 /** Rust field type: `[String; 3]`. */ public String[] Names;
 /** Rust field type: `Option<usize>`. */ public Long Expert;
 /** Rust field type: `Vec<&'a [f32]>`. */ public float[] Inputs;
 public SwiGlu(){}
 public SwiGlu(String[] p0, Long p1, float[] p2){
  this.Names=p0;
  this.Expert=p1;
  this.Inputs=p2;
 }
 public String[] GetNames(){return Names;} public void SetNames(String[] v){this.Names=v;}
 public Long GetExpert(){return Expert;} public void SetExpert(Long v){this.Expert=v;}
 public float[] GetInputs(){return Inputs;} public void SetInputs(float[] v){this.Inputs=v;}
}
