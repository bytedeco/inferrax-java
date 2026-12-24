package org.bytedeco.inferrax.qwen35;
import org.bytedeco.inferrax.mistral5.Layer;
/** Transpiled from Rust `src/qwen35.rs` struct Qwen35 (full field-for-field transpilation). */
public final class Qwen35 {
 /** Rust field type: `&'static str`. */ public String Model;
 /** Rust field type: `String`. */ public String Head;
 /** Rust field type: `Vec<Layer>`. */ public Layer[] Layers;
 /** Rust field type: `Option<GpuQwen35>`. */ public GpuQwen35 Gpu;
 /** Rust field type: `f32`. */ public float Offset;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `usize`. */ public long Width;
 /** Rust field type: `i32`. */ public int RopeDelta;
 public Qwen35(){}
 public Qwen35(String p0, String p1, Layer[] p2, GpuQwen35 p3, float p4, float p5, long p6, int p7){
  this.Model=p0;
  this.Head=p1;
  this.Layers=p2;
  this.Gpu=p3;
  this.Offset=p4;
  this.Eps=p5;
  this.Width=p6;
  this.RopeDelta=p7;
 }
 public String GetModel(){return Model;} public void SetModel(String v){this.Model=v;}
 public String GetHead(){return Head;} public void SetHead(String v){this.Head=v;}
 public Layer[] GetLayers(){return Layers;} public void SetLayers(Layer[] v){this.Layers=v;}
 public GpuQwen35 GetGpu(){return Gpu;} public void SetGpu(GpuQwen35 v){this.Gpu=v;}
 public float GetOffset(){return Offset;} public void SetOffset(float v){this.Offset=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
}
