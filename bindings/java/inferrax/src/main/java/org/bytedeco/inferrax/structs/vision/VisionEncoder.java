package org.bytedeco.inferrax.structs.vision;
/** Transpiled from Rust `src/vision.rs` struct VisionEncoder (full field-for-field transpilation). */
public final class VisionEncoder {
 /** Rust field type: `VisionConfig`. */ public Object Cfg;
 /** Rust field type: `Option<(Vec<u8>, u32)>`. */ public Object PatchWReordered;
 /** Rust field type: `Option<Vec<f32>>`. */ public float[] PosEmbedF32;
 /** Rust field type: `VecDeque<((u64, usize), EncodedImage)>`. */ public Object[] Cache;
 /** Rust field type: `usize`. */ public long CacheCap;
 public VisionEncoder(){}
 public VisionEncoder(Object p0, Object p1, float[] p2, Object[] p3, long p4){
  this.Cfg=p0;
  this.PatchWReordered=p1;
  this.PosEmbedF32=p2;
  this.Cache=p3;
  this.CacheCap=p4;
 }
 public Object GetCfg(){return Cfg;} public void SetCfg(Object v){this.Cfg=v;}
 public Object GetPatchWReordered(){return PatchWReordered;} public void SetPatchWReordered(Object v){this.PatchWReordered=v;}
 public float[] GetPosEmbedF32(){return PosEmbedF32;} public void SetPosEmbedF32(float[] v){this.PosEmbedF32=v;}
 public Object[] GetCache(){return Cache;} public void SetCache(Object[] v){this.Cache=v;}
 public long GetCacheCap(){return CacheCap;} public void SetCacheCap(long v){this.CacheCap=v;}
}
