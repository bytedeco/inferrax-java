package org.bytedeco.inferrax.vision;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `src/vision.rs` struct VisionEncoder (full field-for-field transpilation). */
public final class VisionEncoder {
 /** Rust field type: `VisionConfig`. */ public VisionConfig Cfg;
 /** Rust field type: `Option<(Vec<u8>, u32)>`. */ public Pair<byte[], Integer> PatchWReordered;
 /** Rust field type: `Option<Vec<f32>>`. */ public float[] PosEmbedF32;
 /** Rust field type: `VecDeque<((u64, usize), EncodedImage)>`. */ public Pair<Pair<Long, Long>, EncodedImage>[] Cache;
 /** Rust field type: `usize`. */ public long CacheCap;
 public VisionEncoder(){}
 public VisionEncoder(VisionConfig p0, Pair<byte[], Integer> p1, float[] p2, Pair<Pair<Long, Long>, EncodedImage>[] p3, long p4){
  this.Cfg=p0;
  this.PatchWReordered=p1;
  this.PosEmbedF32=p2;
  this.Cache=p3;
  this.CacheCap=p4;
 }
 public VisionConfig GetCfg(){return Cfg;} public void SetCfg(VisionConfig v){this.Cfg=v;}
 public Pair<byte[], Integer> GetPatchWReordered(){return PatchWReordered;} public void SetPatchWReordered(Pair<byte[], Integer> v){this.PatchWReordered=v;}
 public float[] GetPosEmbedF32(){return PosEmbedF32;} public void SetPosEmbedF32(float[] v){this.PosEmbedF32=v;}
 public Pair<Pair<Long, Long>, EncodedImage>[] GetCache(){return Cache;} public void SetCache(Pair<Pair<Long, Long>, EncodedImage>[] v){this.Cache=v;}
 public long GetCacheCap(){return CacheCap;} public void SetCacheCap(long v){this.CacheCap=v;}
}
