package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct Entry (full field-for-field transpilation). */
public final class Entry {
 /** Rust field type: `usize`. */ public long Shard;
 /** Rust field type: `Range<usize>`. */ public long[] Range;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `Vec<usize>`. */ public long[] Shape;
 /** Rust field type: `OnceCell<Box<AffineLayout>>`. */ public Object Affine;
 /** Rust field type: `OnceCell<Box<NativeQuantLayout>>`. */ public Object NativeQuant;
 /** Rust field type: `OnceCell<Packed>`. */ public Object Packed;
 /** Rust field type: `OnceCell<(QuantFormat, f32)>`. */ public Object QuantMeta;
 /** Rust field type: `OnceCell<Box<[f32]>>`. */ public Object Decoded;
 public Entry(){}
 public Entry(long p0, long[] p1, String p2, long[] p3, Object p4, Object p5, Object p6, Object p7, Object p8){
  this.Shard=p0;
  this.Range=p1;
  this.Dtype=p2;
  this.Shape=p3;
  this.Affine=p4;
  this.NativeQuant=p5;
  this.Packed=p6;
  this.QuantMeta=p7;
  this.Decoded=p8;
 }
 public long GetShard(){return Shard;} public void SetShard(long v){this.Shard=v;}
 public long[] GetRange(){return Range;} public void SetRange(long[] v){this.Range=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public long[] GetShape(){return Shape;} public void SetShape(long[] v){this.Shape=v;}
 public Object GetAffine(){return Affine;} public void SetAffine(Object v){this.Affine=v;}
 public Object GetNativeQuant(){return NativeQuant;} public void SetNativeQuant(Object v){this.NativeQuant=v;}
 public Object GetPacked(){return Packed;} public void SetPacked(Object v){this.Packed=v;}
 public Object GetQuantMeta(){return QuantMeta;} public void SetQuantMeta(Object v){this.QuantMeta=v;}
 public Object GetDecoded(){return Decoded;} public void SetDecoded(Object v){this.Decoded=v;}
}
