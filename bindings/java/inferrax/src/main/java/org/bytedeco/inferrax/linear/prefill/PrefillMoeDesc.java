package org.bytedeco.inferrax.linear.prefill;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/linear/prefill.rs` struct PrefillMoeDesc (full field-for-field transpilation). */
public final class PrefillMoeDesc {
 /** Rust field type: `u32`. */ public int Width;
 /** Rust field type: `u32`. */ public int Hidden;
 /** Rust field type: `u32`. */ public int TopK;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `[NativeProjection; 3]`. */ public NativeProjection[] SharedJobs;
 /** Rust field type: `*const PrefillMoeWave`. */ public long Waves;
 /** Rust field type: `usize`. */ public long NumWaves;
 public PrefillMoeDesc(){}
 public PrefillMoeDesc(int p0, int p1, int p2, int p3, NativeProjection[] p4, long p5, long p6){
  this.Width=p0;
  this.Hidden=p1;
  this.TopK=p2;
  this.Flags=p3;
  this.SharedJobs=p4;
  this.Waves=p5;
  this.NumWaves=p6;
 }
 public int GetWidth(){return Width;} public void SetWidth(int v){this.Width=v;}
 public int GetHidden(){return Hidden;} public void SetHidden(int v){this.Hidden=v;}
 public int GetTopK(){return TopK;} public void SetTopK(int v){this.TopK=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public NativeProjection[] GetSharedJobs(){return SharedJobs;} public void SetSharedJobs(NativeProjection[] v){this.SharedJobs=v;}
 public long GetWaves(){return Waves;} public void SetWaves(long v){this.Waves=v;}
 public long GetNumWaves(){return NumWaves;} public void SetNumWaves(long v){this.NumWaves=v;}
}
