package org.bytedeco.inferrax.linear;
import org.bytedeco.inferrax.surgecore.kv.Group;
/** Transpiled from Rust `src/linear.rs` struct Affine (full field-for-field transpilation). */
public final class Affine {
 /** Rust field type: `usize`. */ public long Bits;
 /** Rust field type: `usize`. */ public long Group;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `&'a [u8]`. */ public byte[] Scales;
 /** Rust field type: `&'a [u8]`. */ public byte[] Biases;
 public Affine(){}
 public Affine(long p0, long p1, String p2, byte[] p3, byte[] p4){
  this.Bits=p0;
  this.Group=p1;
  this.Dtype=p2;
  this.Scales=p3;
  this.Biases=p4;
 }
 public long GetBits(){return Bits;} public void SetBits(long v){this.Bits=v;}
 public long GetGroup(){return Group;} public void SetGroup(long v){this.Group=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public byte[] GetScales(){return Scales;} public void SetScales(byte[] v){this.Scales=v;}
 public byte[] GetBiases(){return Biases;} public void SetBiases(byte[] v){this.Biases=v;}
}
