package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.experts.Shared;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `src/linear/attention.rs` struct RoutedInput (full field-for-field transpilation). */
public final class RoutedInput {
 /** Rust field type: `bool`. */ public boolean Complete;
 /** Rust field type: `Option<&'static str>`. */ public String Failure;
 /** Rust field type: `Vec<f32>`. */ public float[] Residual;
 /** Rust field type: `Vec<f32>`. */ public float[] X;
 /** Rust field type: `[f32; 4]`. */ public float[] Inject;
 /** Rust field type: `Vec<f32>`. */ public float[] Logits;
 /** Rust field type: `f32`. */ public float Shared;
 /** Rust field type: `Option<Vec<(usize, f32)>>`. */ public Pair<Long, Float>[] Selection;
 public RoutedInput(){}
 public RoutedInput(boolean p0, String p1, float[] p2, float[] p3, float[] p4, float[] p5, float p6, Pair<Long, Float>[] p7){
  this.Complete=p0;
  this.Failure=p1;
  this.Residual=p2;
  this.X=p3;
  this.Inject=p4;
  this.Logits=p5;
  this.Shared=p6;
  this.Selection=p7;
 }
 public boolean GetComplete(){return Complete;} public void SetComplete(boolean v){this.Complete=v;}
 public String GetFailure(){return Failure;} public void SetFailure(String v){this.Failure=v;}
 public float[] GetResidual(){return Residual;} public void SetResidual(float[] v){this.Residual=v;}
 public float[] GetX(){return X;} public void SetX(float[] v){this.X=v;}
 public float[] GetInject(){return Inject;} public void SetInject(float[] v){this.Inject=v;}
 public float[] GetLogits(){return Logits;} public void SetLogits(float[] v){this.Logits=v;}
 public float GetShared(){return Shared;} public void SetShared(float v){this.Shared=v;}
 public Pair<Long, Float>[] GetSelection(){return Selection;} public void SetSelection(Pair<Long, Float>[] v){this.Selection=v;}
}
