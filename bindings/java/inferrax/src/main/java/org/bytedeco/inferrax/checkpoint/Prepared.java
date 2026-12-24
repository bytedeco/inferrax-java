package org.bytedeco.inferrax.checkpoint;
import org.bytedeco.inferrax.experts.Payload;
/** Transpiled from Rust `src/checkpoint.rs` struct Prepared (full field-for-field transpilation). */
public final class Prepared {
 /** Rust field type: `Matrix<'a>`. */ public Matrix Matrix;
 /** Rust field type: `Option<Rc<Payload>>`. */ public Payload Cached;
 public Prepared(){}
 public Prepared(Matrix p0, Payload p1){
  this.Matrix=p0;
  this.Cached=p1;
 }
 public Matrix GetMatrix(){return Matrix;} public void SetMatrix(Matrix v){this.Matrix=v;}
 public Payload GetCached(){return Cached;} public void SetCached(Payload v){this.Cached=v;}
}
