package org.bytedeco.inferrax.linear.attention.prefix;
import org.bytedeco.inferrax.linear.attention.Shape;
/** Transpiled from Rust `src/linear/attention/prefix.rs` struct DeltaRepair (full field-for-field transpilation). */
public final class DeltaRepair {
 /** Rust field type: `Shape`. */ public Shape Shape;
 /** Rust field type: `*mut c_void`. */ public long Source;
 /** Rust field type: `*mut c_void`. */ public long Memory;
 /** Rust field type: `DeltaLog`. */ public DeltaLog Log;
 /** Rust field type: `u32`. */ public int SrcQkSlot;
 public DeltaRepair(){}
 public DeltaRepair(Shape p0, long p1, long p2, DeltaLog p3, int p4){
  this.Shape=p0;
  this.Source=p1;
  this.Memory=p2;
  this.Log=p3;
  this.SrcQkSlot=p4;
 }
 public Shape GetShape(){return Shape;} public void SetShape(Shape v){this.Shape=v;}
 public long GetSource(){return Source;} public void SetSource(long v){this.Source=v;}
 public long GetMemory(){return Memory;} public void SetMemory(long v){this.Memory=v;}
 public DeltaLog GetLog(){return Log;} public void SetLog(DeltaLog v){this.Log=v;}
 public int GetSrcQkSlot(){return SrcQkSlot;} public void SetSrcQkSlot(int v){this.SrcQkSlot=v;}
}
