package org.bytedeco.inferrax.checkpoint;
import org.bytedeco.inferrax.QuantFormat;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.Affine;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/checkpoint.rs` struct Matrix (full field-for-field transpilation). */
public final class Matrix {
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `Option<&'a Packed>`. */ public Packed Packed;
 /** Rust field type: `Option<(QuantFormat, f32)>`. */ public Pair<QuantFormat, Float> Quant;
 /** Rust field type: `Option<NativeQuant<'a>>`. */ public NativeQuant NativeQuant;
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `&'a [u8]`. */ public byte[] Data;
 /** Rust field type: `Option<Affine<'a>>`. */ public Affine Affine;
 public Matrix(){}
 public Matrix(long p0, Packed p1, Pair<QuantFormat, Float> p2, NativeQuant p3, long p4, String p5, byte[] p6, Affine p7){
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
 public Packed GetPacked(){return Packed;} public void SetPacked(Packed v){this.Packed=v;}
 public Pair<QuantFormat, Float> GetQuant(){return Quant;} public void SetQuant(Pair<QuantFormat, Float> v){this.Quant=v;}
 public NativeQuant GetNativeQuant(){return NativeQuant;} public void SetNativeQuant(NativeQuant v){this.NativeQuant=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public byte[] GetData(){return Data;} public void SetData(byte[] v){this.Data=v;}
 public Affine GetAffine(){return Affine;} public void SetAffine(Affine v){this.Affine=v;}
}
