package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.experts.Shared;
import org.bytedeco.inferrax.surgecore.engine.Ids;
/** Transpiled from Rust `src/linear/attention.rs` struct RoutedScratch (full field-for-field transpilation). */
public final class RoutedScratch {
 /** Rust field type: `Vec<f32>`. */ public float[] Residual;
 /** Rust field type: `Vec<f32>`. */ public float[] Inject;
 /** Rust field type: `Vec<f32>`. */ public float[] Logits;
 /** Rust field type: `Vec<f32>`. */ public float[] Shared;
 /** Rust field type: `Vec<f32>`. */ public float[] Outputs;
 /** Rust field type: `Vec<u32>`. */ public int[] Ids;
 /** Rust field type: `Vec<f32>`. */ public float[] Scores;
 /** Rust field type: `Vec<u32>`. */ public int[] Selected;
 /** Rust field type: `Vec<f32>`. */ public float[] TailHidden;
 /** Rust field type: `Vec<u8>`. */ public int[] ErrorBuf;
 /** Rust field type: `Vec<RouteWork>`. */ public RouteWork[] Work;
 /** Rust field type: `Vec<AttentionLayer>`. */ public AttentionLayer[] Descriptors;
 public RoutedScratch(){}
 public RoutedScratch(float[] p0, float[] p1, float[] p2, float[] p3, float[] p4, int[] p5, float[] p6, int[] p7, float[] p8, int[] p9, RouteWork[] p10, AttentionLayer[] p11){
  this.Residual=p0;
  this.Inject=p1;
  this.Logits=p2;
  this.Shared=p3;
  this.Outputs=p4;
  this.Ids=p5;
  this.Scores=p6;
  this.Selected=p7;
  this.TailHidden=p8;
  this.ErrorBuf=p9;
  this.Work=p10;
  this.Descriptors=p11;
 }
 public float[] GetResidual(){return Residual;} public void SetResidual(float[] v){this.Residual=v;}
 public float[] GetInject(){return Inject;} public void SetInject(float[] v){this.Inject=v;}
 public float[] GetLogits(){return Logits;} public void SetLogits(float[] v){this.Logits=v;}
 public float[] GetShared(){return Shared;} public void SetShared(float[] v){this.Shared=v;}
 public float[] GetOutputs(){return Outputs;} public void SetOutputs(float[] v){this.Outputs=v;}
 public int[] GetIds(){return Ids;} public void SetIds(int[] v){this.Ids=v;}
 public float[] GetScores(){return Scores;} public void SetScores(float[] v){this.Scores=v;}
 public int[] GetSelected(){return Selected;} public void SetSelected(int[] v){this.Selected=v;}
 public float[] GetTailHidden(){return TailHidden;} public void SetTailHidden(float[] v){this.TailHidden=v;}
 public int[] GetErrorBuf(){return ErrorBuf;} public void SetErrorBuf(int[] v){this.ErrorBuf=v;}
 public RouteWork[] GetWork(){return Work;} public void SetWork(RouteWork[] v){this.Work=v;}
 public AttentionLayer[] GetDescriptors(){return Descriptors;} public void SetDescriptors(AttentionLayer[] v){this.Descriptors=v;}
}
