package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct Prepared (full field-for-field transpilation). */
public final class Prepared {
 /** Rust field type: `Matrix<'a>`. */ public Object Matrix;
 /** Rust field type: `Option<Rc<Payload>>`. */ public Object Cached;
 public Prepared(){}
 public Prepared(Object p0, Object p1){
  this.Matrix=p0;
  this.Cached=p1;
 }
 public Object GetMatrix(){return Matrix;} public void SetMatrix(Object v){this.Matrix=v;}
 public Object GetCached(){return Cached;} public void SetCached(Object v){this.Cached=v;}
}
