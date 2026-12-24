package org.bytedeco.inferrax.linear;
import org.bytedeco.inferrax.surgecore.kv.Group;
/** Transpiled from Rust `src/linear.rs` struct Layout (full field-for-field transpilation). */
public final class Layout {
 /** Rust field type: `u32`. */ public int Cols;
 /** Rust field type: `u32`. */ public int Bits;
 /** Rust field type: `u32`. */ public int Group;
 /** Rust field type: `u32`. */ public int Format;
 /** Rust field type: `usize`. */ public long WeightStride;
 /** Rust field type: `usize`. */ public long ParamStride;
 /** Rust field type: `f32`. */ public float SiluScale;
 /** Rust field type: `u32`. */ public int LaneTile;
 /** Rust field type: `u32`. */ public int QuantFmt;
 /** Rust field type: `f32`. */ public float TensorScale;
 public Layout(){}
 public Layout(int p0, int p1, int p2, int p3, long p4, long p5, float p6, int p7, int p8, float p9){
  this.Cols=p0;
  this.Bits=p1;
  this.Group=p2;
  this.Format=p3;
  this.WeightStride=p4;
  this.ParamStride=p5;
  this.SiluScale=p6;
  this.LaneTile=p7;
  this.QuantFmt=p8;
  this.TensorScale=p9;
 }
 public int GetCols(){return Cols;} public void SetCols(int v){this.Cols=v;}
 public int GetBits(){return Bits;} public void SetBits(int v){this.Bits=v;}
 public int GetGroup(){return Group;} public void SetGroup(int v){this.Group=v;}
 public int GetFormat(){return Format;} public void SetFormat(int v){this.Format=v;}
 public long GetWeightStride(){return WeightStride;} public void SetWeightStride(long v){this.WeightStride=v;}
 public long GetParamStride(){return ParamStride;} public void SetParamStride(long v){this.ParamStride=v;}
 public float GetSiluScale(){return SiluScale;} public void SetSiluScale(float v){this.SiluScale=v;}
 public int GetLaneTile(){return LaneTile;} public void SetLaneTile(int v){this.LaneTile=v;}
 public int GetQuantFmt(){return QuantFmt;} public void SetQuantFmt(int v){this.QuantFmt=v;}
 public float GetTensorScale(){return TensorScale;} public void SetTensorScale(float v){this.TensorScale=v;}
}
