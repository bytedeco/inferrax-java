package org.bytedeco.inferrax.linear.swiglu;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/linear/swiglu.rs` struct Block (full field-for-field transpilation). */
public final class Block {
 /** Rust field type: `[NativeProjection; 3]`. */ public NativeProjection[] Jobs;
 /** Rust field type: `[*const f32; 8]`. */ public long[] Inputs;
 /** Rust field type: `[*mut f32; 8]`. */ public long[] Outputs;
 /** Rust field type: `usize`. */ public long Count;
 public Block(){}
 public Block(NativeProjection[] p0, long[] p1, long[] p2, long p3){
  this.Jobs=p0;
  this.Inputs=p1;
  this.Outputs=p2;
  this.Count=p3;
 }
 public NativeProjection[] GetJobs(){return Jobs;} public void SetJobs(NativeProjection[] v){this.Jobs=v;}
 public long[] GetInputs(){return Inputs;} public void SetInputs(long[] v){this.Inputs=v;}
 public long[] GetOutputs(){return Outputs;} public void SetOutputs(long[] v){this.Outputs=v;}
 public long GetCount(){return Count;} public void SetCount(long v){this.Count=v;}
}
