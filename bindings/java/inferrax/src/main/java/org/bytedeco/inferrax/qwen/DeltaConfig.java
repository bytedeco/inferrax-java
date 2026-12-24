package org.bytedeco.inferrax.qwen;
/** Transpiled from Rust `src/qwen.rs` struct DeltaConfig (full field-for-field transpilation). */
public final class DeltaConfig {
 /** Rust field type: `DeltaDims`. */ public DeltaDims Dims;
 /** Rust field type: `usize`. */ public long Kernel;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `bool`. */ public boolean SigmoidGate;
 /** Rust field type: `usize`. */ public long MemorySize;
 public DeltaConfig(){}
 public DeltaConfig(DeltaDims p0, long p1, float p2, boolean p3, long p4){
  this.Dims=p0;
  this.Kernel=p1;
  this.Eps=p2;
  this.SigmoidGate=p3;
  this.MemorySize=p4;
 }
 public DeltaDims GetDims(){return Dims;} public void SetDims(DeltaDims v){this.Dims=v;}
 public long GetKernel(){return Kernel;} public void SetKernel(long v){this.Kernel=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public boolean GetSigmoidGate(){return SigmoidGate;} public void SetSigmoidGate(boolean v){this.SigmoidGate=v;}
 public long GetMemorySize(){return MemorySize;} public void SetMemorySize(long v){this.MemorySize=v;}
}
