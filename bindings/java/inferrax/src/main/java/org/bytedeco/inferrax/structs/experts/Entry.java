package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` struct Entry (full field-for-field transpilation). */
public final class Entry {
 /** Rust field type: `String`. */ public String Key;
 /** Rust field type: `usize`. */ public long Expert;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `Option<usize>`. */ public Long SlabId;
 /** Rust field type: `State`. */ public Object State;
 public Entry(){}
 public Entry(String p0, long p1, long p2, Long p3, Object p4){
  this.Key=p0;
  this.Expert=p1;
  this.Bytes=p2;
  this.SlabId=p3;
  this.State=p4;
 }
 public String GetKey(){return Key;} public void SetKey(String v){this.Key=v;}
 public long GetExpert(){return Expert;} public void SetExpert(long v){this.Expert=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public Long GetSlabId(){return SlabId;} public void SetSlabId(Long v){this.SlabId=v;}
 public Object GetState(){return State;} public void SetState(Object v){this.State=v;}
}
