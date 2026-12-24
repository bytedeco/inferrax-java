package org.bytedeco.inferrax.qwen35;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/qwen35.rs` struct GpuQ35Layer (full field-for-field transpilation). */
public final class GpuQ35Layer {
 /** Rust field type: `bool`. */ public boolean IsLinear;
 /** Rust field type: `Rc<Packed>`. */ public Packed AuxBuf;
 /** Rust field type: `*mut c_void`. */ public long StateBuf;
 /** Rust field type: `u32`. */ public int QkSlot;
 /** Rust field type: `u32`. */ public int InputNormOff;
 /** Rust field type: `u32`. */ public int PostNormOff;
 /** Rust field type: `u32`. */ public int AttnWeightsOff;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> P0;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> P1;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> P2;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> P3;
 /** Rust field type: `Option<(usize, String)>`. */ public Pair<Long, String> P4;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> GateProj;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> UpProj;
 /** Rust field type: `(usize, String)`. */ public Pair<Long, String> DownProj;
 public GpuQ35Layer(){}
 public GpuQ35Layer(boolean p0, Packed p1, long p2, int p3, int p4, int p5, int p6, Pair<Long, String> p7, Pair<Long, String> p8, Pair<Long, String> p9, Pair<Long, String> p10, Pair<Long, String> p11, Pair<Long, String> p12, Pair<Long, String> p13, Pair<Long, String> p14){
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
 public Packed GetAuxBuf(){return AuxBuf;} public void SetAuxBuf(Packed v){this.AuxBuf=v;}
 public long GetStateBuf(){return StateBuf;} public void SetStateBuf(long v){this.StateBuf=v;}
 public int GetQkSlot(){return QkSlot;} public void SetQkSlot(int v){this.QkSlot=v;}
 public int GetInputNormOff(){return InputNormOff;} public void SetInputNormOff(int v){this.InputNormOff=v;}
 public int GetPostNormOff(){return PostNormOff;} public void SetPostNormOff(int v){this.PostNormOff=v;}
 public int GetAttnWeightsOff(){return AttnWeightsOff;} public void SetAttnWeightsOff(int v){this.AttnWeightsOff=v;}
 public Pair<Long, String> GetP0(){return P0;} public void SetP0(Pair<Long, String> v){this.P0=v;}
 public Pair<Long, String> GetP1(){return P1;} public void SetP1(Pair<Long, String> v){this.P1=v;}
 public Pair<Long, String> GetP2(){return P2;} public void SetP2(Pair<Long, String> v){this.P2=v;}
 public Pair<Long, String> GetP3(){return P3;} public void SetP3(Pair<Long, String> v){this.P3=v;}
 public Pair<Long, String> GetP4(){return P4;} public void SetP4(Pair<Long, String> v){this.P4=v;}
 public Pair<Long, String> GetGateProj(){return GateProj;} public void SetGateProj(Pair<Long, String> v){this.GateProj=v;}
 public Pair<Long, String> GetUpProj(){return UpProj;} public void SetUpProj(Pair<Long, String> v){this.UpProj=v;}
 public Pair<Long, String> GetDownProj(){return DownProj;} public void SetDownProj(Pair<Long, String> v){this.DownProj=v;}
}
