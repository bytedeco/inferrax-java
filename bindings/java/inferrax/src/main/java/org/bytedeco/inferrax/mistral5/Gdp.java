package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.decoder.State;
/** Transpiled from Rust `src/mistral5.rs` struct Gdp (full field-for-field transpilation). */
public final class Gdp {
 /** Rust field type: `Vec<f32>`. */ public float[] Conv;
 /** Rust field type: `Vec<f32>`. */ public float[] History;
 /** Rust field type: `Vec<f32>`. */ public float[] State;
 /** Rust field type: `Vec<f32>`. */ public float[] ALog;
 /** Rust field type: `Vec<f32>`. */ public float[] DtBias;
 /** Rust field type: `Vec<f32>`. */ public float[] ONorm;
 public Gdp(){}
 public Gdp(float[] p0, float[] p1, float[] p2, float[] p3, float[] p4, float[] p5){
  this.Conv=p0;
  this.History=p1;
  this.State=p2;
  this.ALog=p3;
  this.DtBias=p4;
  this.ONorm=p5;
 }
 public float[] GetConv(){return Conv;} public void SetConv(float[] v){this.Conv=v;}
 public float[] GetHistory(){return History;} public void SetHistory(float[] v){this.History=v;}
 public float[] GetState(){return State;} public void SetState(float[] v){this.State=v;}
 public float[] GetALog(){return ALog;} public void SetALog(float[] v){this.ALog=v;}
 public float[] GetDtBias(){return DtBias;} public void SetDtBias(float[] v){this.DtBias=v;}
 public float[] GetONorm(){return ONorm;} public void SetONorm(float[] v){this.ONorm=v;}
}
