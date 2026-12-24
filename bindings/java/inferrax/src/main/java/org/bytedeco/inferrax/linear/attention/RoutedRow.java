package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.experts.Shared;
/** Transpiled from Rust `src/linear/attention.rs` struct RoutedRow (full field-for-field transpilation). */
public final class RoutedRow {
 /** Rust field type: `*mut f32`. */ public long Residual;
 /** Rust field type: `*mut f32`. */ public long Inject;
 /** Rust field type: `*mut f32`. */ public long Logits;
 /** Rust field type: `*mut f32`. */ public long Shared;
 /** Rust field type: `u32`. */ public int Failure;
 public RoutedRow(){}
 public RoutedRow(long p0, long p1, long p2, long p3, int p4){
  this.Residual=p0;
  this.Inject=p1;
  this.Logits=p2;
  this.Shared=p3;
  this.Failure=p4;
 }
 public long GetResidual(){return Residual;} public void SetResidual(long v){this.Residual=v;}
 public long GetInject(){return Inject;} public void SetInject(long v){this.Inject=v;}
 public long GetLogits(){return Logits;} public void SetLogits(long v){this.Logits=v;}
 public long GetShared(){return Shared;} public void SetShared(long v){this.Shared=v;}
 public int GetFailure(){return Failure;} public void SetFailure(int v){this.Failure=v;}
}
