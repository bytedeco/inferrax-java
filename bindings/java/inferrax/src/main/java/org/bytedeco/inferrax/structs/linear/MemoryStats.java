package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct MemoryStats (full field-for-field transpilation). */
public final class MemoryStats {
 /** Rust field type: `u64`. */ public long PhysFootprintBytes;
 /** Rust field type: `u64`. */ public long PhysFootprintPeakBytes;
 /** Rust field type: `u64`. */ public long RssPeakBytes;
 /** Rust field type: `u64`. */ public long MetalAllocatedBytes;
 public MemoryStats(){}
 public MemoryStats(long p0, long p1, long p2, long p3){
  this.PhysFootprintBytes=p0;
  this.PhysFootprintPeakBytes=p1;
  this.RssPeakBytes=p2;
  this.MetalAllocatedBytes=p3;
 }
 public long GetPhysFootprintBytes(){return PhysFootprintBytes;} public void SetPhysFootprintBytes(long v){this.PhysFootprintBytes=v;}
 public long GetPhysFootprintPeakBytes(){return PhysFootprintPeakBytes;} public void SetPhysFootprintPeakBytes(long v){this.PhysFootprintPeakBytes=v;}
 public long GetRssPeakBytes(){return RssPeakBytes;} public void SetRssPeakBytes(long v){this.RssPeakBytes=v;}
 public long GetMetalAllocatedBytes(){return MetalAllocatedBytes;} public void SetMetalAllocatedBytes(long v){this.MetalAllocatedBytes=v;}
}
