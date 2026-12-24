package org.bytedeco.inferrax.qwen35;
import org.bytedeco.inferrax.linear.NativeProjection;
/** Transpiled from Rust `src/qwen35.rs` struct Q35LayerDesc (full field-for-field transpilation). */
public final class Q35LayerDesc {
 /** Rust field type: `u32`. */ public int IsLinear;
 /** Rust field type: `u32`. */ public int Pad0;
 /** Rust field type: `*mut c_void`. */ public long AuxBuf;
 /** Rust field type: `*mut *mut c_void`. */ public long StateBuf;
 /** Rust field type: `*mut u32`. */ public long QkSlot;
 /** Rust field type: `u32`. */ public int InputNormOff;
 /** Rust field type: `u32`. */ public int PostNormOff;
 /** Rust field type: `u32`. */ public int AttnWeightsOff;
 /** Rust field type: `u32`. */ public int Pad1;
 /** Rust field type: `NativeProjection`. */ public NativeProjection P0;
 /** Rust field type: `NativeProjection`. */ public NativeProjection P1;
 /** Rust field type: `NativeProjection`. */ public NativeProjection P2;
 /** Rust field type: `NativeProjection`. */ public NativeProjection P3;
 /** Rust field type: `NativeProjection`. */ public NativeProjection P4;
 /** Rust field type: `NativeProjection`. */ public NativeProjection GateProj;
 /** Rust field type: `NativeProjection`. */ public NativeProjection UpProj;
 /** Rust field type: `NativeProjection`. */ public NativeProjection DownProj;
 public Q35LayerDesc(){}
 public Q35LayerDesc(int p0, int p1, long p2, long p3, long p4, int p5, int p6, int p7, int p8, NativeProjection p9, NativeProjection p10, NativeProjection p11, NativeProjection p12, NativeProjection p13, NativeProjection p14, NativeProjection p15, NativeProjection p16){
  this.IsLinear=p0;
  this.Pad0=p1;
  this.AuxBuf=p2;
  this.StateBuf=p3;
  this.QkSlot=p4;
  this.InputNormOff=p5;
  this.PostNormOff=p6;
  this.AttnWeightsOff=p7;
  this.Pad1=p8;
  this.P0=p9;
  this.P1=p10;
  this.P2=p11;
  this.P3=p12;
  this.P4=p13;
  this.GateProj=p14;
  this.UpProj=p15;
  this.DownProj=p16;
 }
 public int GetIsLinear(){return IsLinear;} public void SetIsLinear(int v){this.IsLinear=v;}
 public int GetPad0(){return Pad0;} public void SetPad0(int v){this.Pad0=v;}
 public long GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(long v){this.AuxBuf=v;}
 public long GetStateBuf(){return StateBuf;} public void SetStateBuf(long v){this.StateBuf=v;}
 public long GetQkSlot(){return QkSlot;} public void SetQkSlot(long v){this.QkSlot=v;}
 public int GetInputNormOff(){return InputNormOff;} public void SetInputNormOff(int v){this.InputNormOff=v;}
 public int GetPostNormOff(){return PostNormOff;} public void SetPostNormOff(int v){this.PostNormOff=v;}
 public int GetAttnWeightsOff(){return AttnWeightsOff;} public void SetAttnWeightsOff(int v){this.AttnWeightsOff=v;}
 public int GetPad1(){return Pad1;} public void SetPad1(int v){this.Pad1=v;}
 public NativeProjection GetP0(){return P0;} public void SetP0(NativeProjection v){this.P0=v;}
 public NativeProjection GetP1(){return P1;} public void SetP1(NativeProjection v){this.P1=v;}
 public NativeProjection GetP2(){return P2;} public void SetP2(NativeProjection v){this.P2=v;}
 public NativeProjection GetP3(){return P3;} public void SetP3(NativeProjection v){this.P3=v;}
 public NativeProjection GetP4(){return P4;} public void SetP4(NativeProjection v){this.P4=v;}
 public NativeProjection GetGateProj(){return GateProj;} public void SetGateProj(NativeProjection v){this.GateProj=v;}
 public NativeProjection GetUpProj(){return UpProj;} public void SetUpProj(NativeProjection v){this.UpProj=v;}
 public NativeProjection GetDownProj(){return DownProj;} public void SetDownProj(NativeProjection v){this.DownProj=v;}
}
