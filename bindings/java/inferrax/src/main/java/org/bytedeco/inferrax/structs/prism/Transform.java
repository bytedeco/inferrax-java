package org.bytedeco.inferrax.structs.prism;
/** Transpiled from Rust `src/prism.rs` struct Transform (full field-for-field transpilation). */
public final class Transform {
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `bool`. */ public boolean Inverse;
 public Transform(){}
 public Transform(long p0, boolean p1){
  this.Width=p0;
  this.Inverse=p1;
 }
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public boolean GetInverse(){return Inverse;} public void SetInverse(boolean v){this.Inverse=v;}
}
