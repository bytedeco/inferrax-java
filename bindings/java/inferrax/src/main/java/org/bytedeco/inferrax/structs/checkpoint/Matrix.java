package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct Matrix (full field-for-field transpilation). */
public final class Matrix {
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `Option<&'a Packed>`. */ public Object Packed;
 /** Rust field type: `Option<(QuantFormat, f32)>`. */ public Object Quant;
 /** Rust field type: `Option<NativeQuant<'a>>`. */ public Object NativeQuant;
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `&'a [u8]`. */ public Object Data;
 /** Rust field type: `Option<Affine<'a>>`. */ public Object Affine;
 public Matrix(){}
 public Matrix(long p0, Object p1, Object p2, Object p3, long p4, String p5, Object p6, Object p7){
  this.Rows=p0;
  this.Packed=p1;
  this.Quant=p2;
  this.NativeQuant=p3;
  this.Width=p4;
  this.Dtype=p5;
  this.Data=p6;
  this.Affine=p7;
 }
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public Object GetPacked(){return Packed;} public void SetPacked(Object v){this.Packed=v;}
 public Object GetQuant(){return Quant;} public void SetQuant(Object v){this.Quant=v;}
 public Object GetNativeQuant(){return NativeQuant;} public void SetNativeQuant(Object v){this.NativeQuant=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public Object GetData(){return Data;} public void SetData(Object v){this.Data=v;}
 public Object GetAffine(){return Affine;} public void SetAffine(Object v){this.Affine=v;}
}
