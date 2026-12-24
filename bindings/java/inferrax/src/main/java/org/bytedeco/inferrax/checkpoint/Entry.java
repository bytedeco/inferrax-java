package org.bytedeco.inferrax.checkpoint;
import org.bytedeco.inferrax.Range;
import org.bytedeco.inferrax.lib.Shape;
import org.bytedeco.inferrax.linear.Affine;
import org.bytedeco.inferrax.QuantFormat;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/checkpoint.rs` struct Entry (full field-for-field transpilation). */
public final class Entry {
 /** Rust field type: `usize`. */ public long Shard;
 /** Rust field type: `Range<usize>`. */ public long[] Range;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `Vec<usize>`. */ public long[] Shape;
 /** Rust field type: `OnceCell<Box<AffineLayout>>`. */ public AffineLayout Affine;
 /** Rust field type: `OnceCell<Box<NativeQuantLayout>>`. */ public NativeQuantLayout NativeQuant;
 /** Rust field type: `OnceCell<Packed>`. */ public Packed Packed;
 /** Rust field type: `OnceCell<(QuantFormat, f32)>`. */ public Pair<QuantFormat, Float> QuantMeta;
 /** Rust field type: `OnceCell<Box<[f32]>>`. */ public float[] Decoded;
 public Entry(){}
 public Entry(long p0, long[] p1, String p2, long[] p3, AffineLayout p4, NativeQuantLayout p5, Packed p6, Pair<QuantFormat, Float> p7, float[] p8){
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
 public AffineLayout GetAffine(){return Affine;} public void SetAffine(AffineLayout v){this.Affine=v;}
 public NativeQuantLayout GetNativeQuant(){return NativeQuant;} public void SetNativeQuant(NativeQuantLayout v){this.NativeQuant=v;}
 public Packed GetPacked(){return Packed;} public void SetPacked(Packed v){this.Packed=v;}
 public Pair<QuantFormat, Float> GetQuantMeta(){return QuantMeta;} public void SetQuantMeta(Pair<QuantFormat, Float> v){this.QuantMeta=v;}
 public float[] GetDecoded(){return Decoded;} public void SetDecoded(float[] v){this.Decoded=v;}
}
