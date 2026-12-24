package org.bytedeco.inferrax.structs.qwen.resident;
/** Transpiled from Rust `src/qwen/resident.rs` struct BlockTemplate (full field-for-field transpilation). */
public final class BlockTemplate {
 /** Rust field type: `Vec<String>`. */ public String[] Names;
 /** Rust field type: `Vec<Option<usize>>`. */ public Long[] WeightIds;
 /** Rust field type: `String`. */ public String WeightsKey;
 /** Rust field type: `Shape`. */ public Object Shape;
 /** Rust field type: `QsaShape`. */ public Object Qsa;
 /** Rust field type: `Rc<Vec<f32>>`. */ public float[] Weights;
 /** Rust field type: `usize`. */ public long Span;
 public BlockTemplate(){}
 public BlockTemplate(String[] p0, Long[] p1, String p2, Object p3, Object p4, float[] p5, long p6){
  this.Names=p0;
  this.WeightIds=p1;
  this.WeightsKey=p2;
  this.Shape=p3;
  this.Qsa=p4;
  this.Weights=p5;
  this.Span=p6;
 }
 public String[] GetNames(){return Names;} public void SetNames(String[] v){this.Names=v;}
 public Long[] GetWeightIds(){return WeightIds;} public void SetWeightIds(Long[] v){this.WeightIds=v;}
 public String GetWeightsKey(){return WeightsKey;} public void SetWeightsKey(String v){this.WeightsKey=v;}
 public Object GetShape(){return Shape;} public void SetShape(Object v){this.Shape=v;}
 public Object GetQsa(){return Qsa;} public void SetQsa(Object v){this.Qsa=v;}
 public float[] GetWeights(){return Weights;} public void SetWeights(float[] v){this.Weights=v;}
 public long GetSpan(){return Span;} public void SetSpan(long v){this.Span=v;}
}
