package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.surgecore.kv.Tokens;
/** Transpiled from Rust `src/linear/attention.rs` struct FinalTail (full field-for-field transpilation). */
public final class FinalTail {
 /** Rust field type: `*const NativeProjection`. */ public long Down;
 /** Rust field type: `*const NativeProjection`. */ public long Up;
 /** Rust field type: `*const f32`. */ public long Norm;
 /** Rust field type: `*mut c_void`. */ public long NormBuf;
 /** Rust field type: `*const NativeProjection`. */ public long LmHead;
 /** Rust field type: `*mut u32`. */ public long Tokens;
 /** Rust field type: `*mut f32`. */ public long Hidden;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `bool`. */ public boolean HeadLastOnly;
 /** Rust field type: `bool`. */ public boolean NeedHidden;
 /** Rust field type: `bool`. */ public boolean Completed;
 /** Rust field type: `bool`. */ public boolean HeadCompleted;
 public FinalTail(){}
 public FinalTail(long p0, long p1, long p2, long p3, long p4, long p5, long p6, float p7, boolean p8, boolean p9, boolean p10, boolean p11){
  this.Down=p0;
  this.Up=p1;
  this.Norm=p2;
  this.NormBuf=p3;
  this.LmHead=p4;
  this.Tokens=p5;
  this.Hidden=p6;
  this.Eps=p7;
  this.HeadLastOnly=p8;
  this.NeedHidden=p9;
  this.Completed=p10;
  this.HeadCompleted=p11;
 }
 public long GetDown(){return Down;} public void SetDown(long v){this.Down=v;}
 public long GetUp(){return Up;} public void SetUp(long v){this.Up=v;}
 public long GetNorm(){return Norm;} public void SetNorm(long v){this.Norm=v;}
 public long GetNormBuf(){return NormBuf;} public void SetNormBuf(long v){this.NormBuf=v;}
 public long GetLmHead(){return LmHead;} public void SetLmHead(long v){this.LmHead=v;}
 public long GetTokens(){return Tokens;} public void SetTokens(long v){this.Tokens=v;}
 public long GetHidden(){return Hidden;} public void SetHidden(long v){this.Hidden=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public boolean GetHeadLastOnly(){return HeadLastOnly;} public void SetHeadLastOnly(boolean v){this.HeadLastOnly=v;}
 public boolean GetNeedHidden(){return NeedHidden;} public void SetNeedHidden(boolean v){this.NeedHidden=v;}
 public boolean GetCompleted(){return Completed;} public void SetCompleted(boolean v){this.Completed=v;}
 public boolean GetHeadCompleted(){return HeadCompleted;} public void SetHeadCompleted(boolean v){this.HeadCompleted=v;}
}
