package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` struct Queue (full field-for-field transpilation). */
public final class Queue {
 /** Rust field type: `u32`. */ public int Head;
 /** Rust field type: `u32`. */ public int Tail;
 /** Rust field type: `usize`. */ public long Bytes;
 public Queue(){}
 public Queue(int p0, int p1, long p2){
  this.Head=p0;
  this.Tail=p1;
  this.Bytes=p2;
 }
 public int GetHead(){return Head;} public void SetHead(int v){this.Head=v;}
 public int GetTail(){return Tail;} public void SetTail(int v){this.Tail=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
}
