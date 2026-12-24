package org.bytedeco.inferrax.structs.linear.prefill;
/** Transpiled from Rust `src/linear/prefill.rs` struct PrefillFinalDesc (full field-for-field transpilation). */
public final class PrefillFinalDesc {
 /** Rust field type: `*mut c_void`. */ public long NormBuf;
 /** Rust field type: `NativeProjection`. */ public Object HcDown;
 /** Rust field type: `NativeProjection`. */ public Object HcUp;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `u32`. */ public int StartTok;
 /** Rust field type: `u32`. */ public int Count;
 public PrefillFinalDesc(){}
 public PrefillFinalDesc(long p0, Object p1, Object p2, float p3, int p4, int p5){
  this.NormBuf=p0;
  this.HcDown=p1;
  this.HcUp=p2;
  this.Eps=p3;
  this.StartTok=p4;
  this.Count=p5;
 }
 public long GetNormBuf(){return NormBuf;} public void SetNormBuf(long v){this.NormBuf=v;}
 public Object GetHcDown(){return HcDown;} public void SetHcDown(Object v){this.HcDown=v;}
 public Object GetHcUp(){return HcUp;} public void SetHcUp(Object v){this.HcUp=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public int GetStartTok(){return StartTok;} public void SetStartTok(int v){this.StartTok=v;}
 public int GetCount(){return Count;} public void SetCount(int v){this.Count=v;}
}
