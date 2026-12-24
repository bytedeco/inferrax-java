package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` struct LruNode (full field-for-field transpilation). */
public final class LruNode {
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `u32`. */ public int Prev;
 /** Rust field type: `u32`. */ public int Next;
 /** Rust field type: `u8`. */ public int Segment;
 /** Rust field type: `bool`. */ public boolean Delivered;
 public LruNode(){}
 public LruNode(long p0, int p1, int p2, int p3, boolean p4){
  this.Bytes=p0;
  this.Prev=p1;
  this.Next=p2;
  this.Segment=p3;
  this.Delivered=p4;
 }
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public int GetPrev(){return Prev;} public void SetPrev(int v){this.Prev=v;}
 public int GetNext(){return Next;} public void SetNext(int v){this.Next=v;}
 public int GetSegment(){return Segment;} public void SetSegment(int v){this.Segment=v;}
 public boolean GetDelivered(){return Delivered;} public void SetDelivered(boolean v){this.Delivered=v;}
}
