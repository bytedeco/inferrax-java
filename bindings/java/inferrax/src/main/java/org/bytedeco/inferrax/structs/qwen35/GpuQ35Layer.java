package org.bytedeco.inferrax.structs.qwen35;
/** Transpiled from Rust `src/qwen35.rs` struct GpuQ35Layer (full field-for-field transpilation). */
public final class GpuQ35Layer {
 /** Rust field type: `bool`. */ public boolean IsLinear;
 /** Rust field type: `Rc<Packed>`. */ public Object AuxBuf;
 /** Rust field type: `*mut c_void`. */ public long StateBuf;
 /** Rust field type: `u32`. */ public int QkSlot;
 /** Rust field type: `u32`. */ public int InputNormOff;
 /** Rust field type: `u32`. */ public int PostNormOff;
 /** Rust field type: `u32`. */ public int AttnWeightsOff;
 /** Rust field type: `(usize, String)`. */ public Object P0;
 /** Rust field type: `(usize, String)`. */ public Object P1;
 /** Rust field type: `(usize, String)`. */ public Object P2;
 /** Rust field type: `(usize, String)`. */ public Object P3;
 /** Rust field type: `Option<(usize, String)>`. */ public Object P4;
 /** Rust field type: `(usize, String)`. */ public Object GateProj;
 /** Rust field type: `(usize, String)`. */ public Object UpProj;
 /** Rust field type: `(usize, String)`. */ public Object DownProj;
 public GpuQ35Layer(){}
 public GpuQ35Layer(boolean p0, Object p1, long p2, int p3, int p4, int p5, int p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14){
  this.IsLinear=p0;
  this.AuxBuf=p1;
  this.StateBuf=p2;
  this.QkSlot=p3;
  this.InputNormOff=p4;
  this.PostNormOff=p5;
  this.AttnWeightsOff=p6;
  this.P0=p7;
  this.P1=p8;
  this.P2=p9;
  this.P3=p10;
  this.P4=p11;
  this.GateProj=p12;
  this.UpProj=p13;
  this.DownProj=p14;
 }
 public boolean GetIsLinear(){return IsLinear;} public void SetIsLinear(boolean v){this.IsLinear=v;}
 public Object GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(Object v){this.AuxBuf=v;}
 public long GetStateBuf(){return StateBuf;} public void SetStateBuf(long v){this.StateBuf=v;}
 public int GetQkSlot(){return QkSlot;} public void SetQkSlot(int v){this.QkSlot=v;}
 public int GetInputNormOff(){return InputNormOff;} public void SetInputNormOff(int v){this.InputNormOff=v;}
 public int GetPostNormOff(){return PostNormOff;} public void SetPostNormOff(int v){this.PostNormOff=v;}
 public int GetAttnWeightsOff(){return AttnWeightsOff;} public void SetAttnWeightsOff(int v){this.AttnWeightsOff=v;}
 public Object GetP0(){return P0;} public void SetP0(Object v){this.P0=v;}
 public Object GetP1(){return P1;} public void SetP1(Object v){this.P1=v;}
 public Object GetP2(){return P2;} public void SetP2(Object v){this.P2=v;}
 public Object GetP3(){return P3;} public void SetP3(Object v){this.P3=v;}
 public Object GetP4(){return P4;} public void SetP4(Object v){this.P4=v;}
 public Object GetGateProj(){return GateProj;} public void SetGateProj(Object v){this.GateProj=v;}
 public Object GetUpProj(){return UpProj;} public void SetUpProj(Object v){this.UpProj=v;}
 public Object GetDownProj(){return DownProj;} public void SetDownProj(Object v){this.DownProj=v;}
}
