package org.bytedeco.inferrax.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/verify.rs` struct VerifyBudget (full field-for-field transpilation). */
public final class VerifyBudget {
 /** Rust field type: `StepTimeTable`. */ public StepTimeTable Table;
 /** Rust field type: `f64`. */ public double Offset;
 /** Rust field type: `u32`. */ public int Samples;
 /** Rust field type: `f64`. */ public double Correction;
 /** Rust field type: `f64`. */ public double Alpha;
 /** Rust field type: `f64`. */ public double Relax;
 /** Rust field type: `Vec<f64>`. */ public double[] Prior;
 public VerifyBudget(){}
 public VerifyBudget(StepTimeTable p0, double p1, int p2, double p3, double p4, double p5, double[] p6){
  this.Table=p0;
  this.Offset=p1;
  this.Samples=p2;
  this.Correction=p3;
  this.Alpha=p4;
  this.Relax=p5;
  this.Prior=p6;
 }
 public StepTimeTable GetTable(){return Table;} public void SetTable(StepTimeTable v){this.Table=v;}
 public double GetOffset(){return Offset;} public void SetOffset(double v){this.Offset=v;}
 public int GetSamples(){return Samples;} public void SetSamples(int v){this.Samples=v;}
 public double GetCorrection(){return Correction;} public void SetCorrection(double v){this.Correction=v;}
 public double GetAlpha(){return Alpha;} public void SetAlpha(double v){this.Alpha=v;}
 public double GetRelax(){return Relax;} public void SetRelax(double v){this.Relax=v;}
 public double[] GetPrior(){return Prior;} public void SetPrior(double[] v){this.Prior=v;}
}
