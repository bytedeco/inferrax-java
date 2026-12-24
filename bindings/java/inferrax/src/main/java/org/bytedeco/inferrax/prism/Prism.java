package org.bytedeco.inferrax.prism;
import java.util.Map;
import org.bytedeco.inferrax.linear.swiglu.Block;
/** Transpiled from Rust `src/prism.rs` struct Prism (full field-for-field transpilation). */
public final class Prism {
 /** Rust field type: `usize`. */ public long Block;
 /** Rust field type: `HashMap<usize, Vec<f32>>`. */ public java.util.Map<Long, float[]> Signs;
 /** Rust field type: `HashMap<String, Transform>`. */ public java.util.Map<String, Object> Transforms;
 public Prism(){}
 public Prism(long p0, java.util.Map<Long, float[]> p1, java.util.Map<String, Object> p2){
  this.Block=p0;
  this.Signs=p1;
  this.Transforms=p2;
 }
 public long GetBlock(){return Block;} public void SetBlock(long v){this.Block=v;}
 public java.util.Map<Long, float[]> GetSigns(){return Signs;} public void SetSigns(java.util.Map<Long, float[]> v){this.Signs=v;}
 public java.util.Map<String, Object> GetTransforms(){return Transforms;} public void SetTransforms(java.util.Map<String, Object> v){this.Transforms=v;}
}
