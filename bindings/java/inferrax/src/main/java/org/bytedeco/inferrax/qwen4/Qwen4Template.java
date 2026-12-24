package org.bytedeco.inferrax.qwen4;
import org.bytedeco.inferrax.linear.attention.CachedFinalBindings;
import org.bytedeco.inferrax.mistral5.Layer;
/** Transpiled from Rust `src/qwen4.rs` struct Qwen4Template (full field-for-field transpilation). */
public final class Qwen4Template {
 /** Rust field type: `Vec<Layer>`. */ public Layer[] Layers;
 /** Rust field type: `&'static str`. */ public String EmbedBase;
 /** Rust field type: `&'static str`. */ public String FinalBase;
 /** Rust field type: `&'static str`. */ public String Head;
 /** Rust field type: `Option<usize>`. */ public Long EmbedId;
 /** Rust field type: `[Option<usize>; 3]`. */ public Long[] FinalIds;
 /** Rust field type: `Option<usize>`. */ public Long LmHeadId;
 /** Rust field type: `Rc<std::cell::Cell<Option<(u64, u64, bool, CachedFinalBindings)>>>`. */ public org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Boolean, org.bytedeco.inferrax.linear.attention.CachedFinalBindings>>> CachedFinal;
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `usize`. */ public long Limit;
 public Qwen4Template(){}
 public Qwen4Template(Layer[] p0, String p1, String p2, String p3, Long p4, Long[] p5, Long p6, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Boolean, org.bytedeco.inferrax.linear.attention.CachedFinalBindings>>> p7, long p8, float p9, long p10){
  this.Layers=p0;
  this.EmbedBase=p1;
  this.FinalBase=p2;
  this.Head=p3;
  this.EmbedId=p4;
  this.FinalIds=p5;
  this.LmHeadId=p6;
  this.CachedFinal=p7;
  this.Width=p8;
  this.Eps=p9;
  this.Limit=p10;
 }
 public Layer[] GetLayers(){return Layers;} public void SetLayers(Layer[] v){this.Layers=v;}
 public String GetEmbedBase(){return EmbedBase;} public void SetEmbedBase(String v){this.EmbedBase=v;}
 public String GetFinalBase(){return FinalBase;} public void SetFinalBase(String v){this.FinalBase=v;}
 public String GetHead(){return Head;} public void SetHead(String v){this.Head=v;}
 public Long GetEmbedId(){return EmbedId;} public void SetEmbedId(Long v){this.EmbedId=v;}
 public Long[] GetFinalIds(){return FinalIds;} public void SetFinalIds(Long[] v){this.FinalIds=v;}
 public Long GetLmHeadId(){return LmHeadId;} public void SetLmHeadId(Long v){this.LmHeadId=v;}
 public org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Boolean, org.bytedeco.inferrax.linear.attention.CachedFinalBindings>>> GetCachedFinal(){return CachedFinal;} public void SetCachedFinal(org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Boolean, org.bytedeco.inferrax.linear.attention.CachedFinalBindings>>> v){this.CachedFinal=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public long GetLimit(){return Limit;} public void SetLimit(long v){this.Limit=v;}
}
