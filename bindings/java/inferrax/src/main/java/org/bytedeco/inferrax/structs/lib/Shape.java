package org.bytedeco.inferrax.structs.lib;
/** Transpiled from Rust `src/lib.rs` struct Shape (full field-for-field transpilation). */
public final class Shape {
 /** Rust field type: `u32`. */ public int Width;
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int Experts;
 /** Rust field type: `u32`. */ public int TopK;
 public Shape(){}
 public Shape(int p0, int p1, int p2, int p3){
  this.Width=p0;
  this.Hidden=p1;
  this.Experts=p2;
  this.TopK=p3;
 }
 public int GetWidth(){return Width;} public void SetWidth(int v){this.Width=v;}
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetExperts(){return Experts;} public void SetExperts(int v){this.Experts=v;}
 public int GetTopK(){return TopK;} public void SetTopK(int v){this.TopK=v;}
}
