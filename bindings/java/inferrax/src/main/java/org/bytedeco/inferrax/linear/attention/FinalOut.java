package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.surgecore.kv.Tokens;
/** Transpiled from Rust `src/linear/attention.rs` struct FinalOut (full field-for-field transpilation). */
public final class FinalOut {
 /** Rust field type: `Vec<Vec<f32>>`. */ public float[][] Hidden;
 /** Rust field type: `Option<Vec<u32>>`. */ public int[] Tokens;
 public FinalOut(){}
 public FinalOut(float[][] p0, int[] p1){
  this.Hidden=p0;
  this.Tokens=p1;
 }
 public float[][] GetHidden(){return Hidden;} public void SetHidden(float[][] v){this.Hidden=v;}
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
}
