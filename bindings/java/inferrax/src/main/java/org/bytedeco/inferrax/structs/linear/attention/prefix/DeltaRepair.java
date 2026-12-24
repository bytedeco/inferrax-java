package org.bytedeco.inferrax.structs.linear.attention.prefix;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct DeltaRepair (full field-for-field transpilation). */
public final class DeltaRepair {
 /** Rust field type: `Shape`. */ public Object Shape;
 /** Rust field type: `*mut c_void`. */ public long Source;
 /** Rust field type: `*mut c_void`. */ public long Memory;
 /** Rust field type: `DeltaLog`. */ public Object Log;
 /** Rust field type: `u32`. */ public int SrcQkSlot;
 public DeltaRepair(){}
 public DeltaRepair(Object p0, long p1, long p2, Object p3, int p4){
  this.Shape=p0;
  this.Source=p1;
  this.Memory=p2;
  this.Log=p3;
  this.SrcQkSlot=p4;
 }
 public Object GetShape(){return Shape;} public void SetShape(Object v){this.Shape=v;}
 public long GetSource(){return Source;} public void SetSource(long v){this.Source=v;}
 public long GetMemory(){return Memory;} public void SetMemory(long v){this.Memory=v;}
 public Object GetLog(){return Log;} public void SetLog(Object v){this.Log=v;}
 public int GetSrcQkSlot(){return SrcQkSlot;} public void SetSrcQkSlot(int v){this.SrcQkSlot=v;}
}
