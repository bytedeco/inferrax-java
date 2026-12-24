package org.bytedeco.inferrax.linear;
/** Transpiled from Rust `src/linear.rs` struct Projection (full field-for-field transpilation). */
public final class Projection {
 /** Rust field type: `Input<'a>`. */ public Input X;
 /** Rust field type: `Option<&'a Packed>`. */ public Packed Packed;
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `&'a [u8]`. */ public byte[] Data;
 /** Rust field type: `Option<Affine<'a>>`. */ public Affine Affine;
 public Projection(){}
 public Projection(Input p0, Packed p1, long p2, String p3, byte[] p4, Affine p5){
  this.X=p0;
  this.Packed=p1;
  this.Rows=p2;
  this.Dtype=p3;
  this.Data=p4;
  this.Affine=p5;
 }
 public Input GetX(){return X;} public void SetX(Input v){this.X=v;}
 public Packed GetPacked(){return Packed;} public void SetPacked(Packed v){this.Packed=v;}
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public byte[] GetData(){return Data;} public void SetData(byte[] v){this.Data=v;}
 public Affine GetAffine(){return Affine;} public void SetAffine(Affine v){this.Affine=v;}
}
