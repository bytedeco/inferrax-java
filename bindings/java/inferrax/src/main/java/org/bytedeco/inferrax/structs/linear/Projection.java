package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct Projection (full field-for-field transpilation). */
public final class Projection {
 /** Rust field type: `Input<'a>`. */ public Object X;
 /** Rust field type: `Option<&'a Packed>`. */ public Object Packed;
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `&'a [u8]`. */ public Object Data;
 /** Rust field type: `Option<Affine<'a>>`. */ public Object Affine;
 public Projection(){}
 public Projection(Object p0, Object p1, long p2, String p3, Object p4, Object p5){
  this.X=p0;
  this.Packed=p1;
  this.Rows=p2;
  this.Dtype=p3;
  this.Data=p4;
  this.Affine=p5;
 }
 public Object GetX(){return X;} public void SetX(Object v){this.X=v;}
 public Object GetPacked(){return Packed;} public void SetPacked(Object v){this.Packed=v;}
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public Object GetData(){return Data;} public void SetData(Object v){this.Data=v;}
 public Object GetAffine(){return Affine;} public void SetAffine(Object v){this.Affine=v;}
}
