package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct Shape (full field-for-field transpilation). */
public final class Shape {
 /** Rust field type: `u32`. */ public int Nk;
 /** Rust field type: `u32`. */ public int Heads;
 /** Rust field type: `u32`. */ public int Dk;
 /** Rust field type: `u32`. */ public int Dv;
 /** Rust field type: `u32`. */ public int Conv;
 /** Rust field type: `u32`. */ public int Gate;
 /** Rust field type: `u32`. */ public int Rotary;
 /** Rust field type: `u32`. */ public int Pos;
 /** Rust field type: `f32`. */ public float Eps;
 /** Rust field type: `f32`. */ public float Theta;
 /** Rust field type: `f32`. */ public float Offset;
 /** Rust field type: `i32`. */ public int RopeDelta;
 public Shape(){}
 public Shape(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, float p8, float p9, float p10, int p11){
  this.Nk=p0;
  this.Heads=p1;
  this.Dk=p2;
  this.Dv=p3;
  this.Conv=p4;
  this.Gate=p5;
  this.Rotary=p6;
  this.Pos=p7;
  this.Eps=p8;
  this.Theta=p9;
  this.Offset=p10;
  this.RopeDelta=p11;
 }
 public int GetNk(){return Nk;} public void SetNk(int v){this.Nk=v;}
 public int GetHeads(){return Heads;} public void SetHeads(int v){this.Heads=v;}
 public int GetDk(){return Dk;} public void SetDk(int v){this.Dk=v;}
 public int GetDv(){return Dv;} public void SetDv(int v){this.Dv=v;}
 public int GetConv(){return Conv;} public void SetConv(int v){this.Conv=v;}
 public int GetGate(){return Gate;} public void SetGate(int v){this.Gate=v;}
 public int GetRotary(){return Rotary;} public void SetRotary(int v){this.Rotary=v;}
 public int GetPos(){return Pos;} public void SetPos(int v){this.Pos=v;}
 public float GetEps(){return Eps;} public void SetEps(float v){this.Eps=v;}
 public float GetTheta(){return Theta;} public void SetTheta(float v){this.Theta=v;}
 public float GetOffset(){return Offset;} public void SetOffset(float v){this.Offset=v;}
 public int GetRopeDelta(){return RopeDelta;} public void SetRopeDelta(int v){this.RopeDelta=v;}
}
