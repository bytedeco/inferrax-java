package org.bytedeco.inferrax.structs.vision;
/** Transpiled from Rust `src/vision.rs` struct EncodedImage (full field-for-field transpilation). */
public final class EncodedImage {
 /** Rust field type: `u64`. */ public long Hash;
 /** Rust field type: `[u32; 3]`. */ public int[] GridThw;
 /** Rust field type: `usize`. */ public long NTokens;
 /** Rust field type: `usize`. */ public long OutHidden;
 /** Rust field type: `Arc<Vec<f32>>`. */ public float[] Embeds;
 public EncodedImage(){}
 public EncodedImage(long p0, int[] p1, long p2, long p3, float[] p4){
  this.Hash=p0;
  this.GridThw=p1;
  this.NTokens=p2;
  this.OutHidden=p3;
  this.Embeds=p4;
 }
 public long GetHash(){return Hash;} public void SetHash(long v){this.Hash=v;}
 public int[] GetGridThw(){return GridThw;} public void SetGridThw(int[] v){this.GridThw=v;}
 public long GetNTokens(){return NTokens;} public void SetNTokens(long v){this.NTokens=v;}
 public long GetOutHidden(){return OutHidden;} public void SetOutHidden(long v){this.OutHidden=v;}
 public float[] GetEmbeds(){return Embeds;} public void SetEmbeds(float[] v){this.Embeds=v;}
}
