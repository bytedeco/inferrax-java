package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct AffineLayout (full field-for-field transpilation). */
public final class AffineLayout {
 /** Rust field type: `usize`. */ public long Bits;
 /** Rust field type: `usize`. */ public long Group;
 /** Rust field type: `Dtype`. */ public String Dtype;
 /** Rust field type: `(usize, Range<usize>)`. */ public Object Scales;
 /** Rust field type: `(usize, Range<usize>)`. */ public Object Biases;
 public AffineLayout(){}
 public AffineLayout(long p0, long p1, String p2, Object p3, Object p4){
  this.Bits=p0;
  this.Group=p1;
  this.Dtype=p2;
  this.Scales=p3;
  this.Biases=p4;
 }
 public long GetBits(){return Bits;} public void SetBits(long v){this.Bits=v;}
 public long GetGroup(){return Group;} public void SetGroup(long v){this.Group=v;}
 public String GetDtype(){return Dtype;} public void SetDtype(String v){this.Dtype=v;}
 public Object GetScales(){return Scales;} public void SetScales(Object v){this.Scales=v;}
 public Object GetBiases(){return Biases;} public void SetBiases(Object v){this.Biases=v;}
}
