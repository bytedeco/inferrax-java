package org.bytedeco.inferrax.structs.qwen;
/** Transpiled from Rust `src/qwen.rs` struct Projections (full field-for-field transpilation). */
public final class Projections {
 /** Rust field type: `Vec<f32>`. */ public float[] Qkv;
 /** Rust field type: `Vec<f32>`. */ public float[] Z;
 /** Rust field type: `Vec<f32>`. */ public float[] B;
 /** Rust field type: `Vec<f32>`. */ public float[] A;
 public Projections(){}
 public Projections(float[] p0,float[] p1,float[] p2,float[] p3){this.Qkv=p0;this.Z=p1;this.B=p2;this.A=p3;}
 public float[] GetQkv(){return Qkv;} public void SetQkv(float[] v){this.Qkv=v;}
 public float[] GetZ(){return Z;} public void SetZ(float[] v){this.Z=v;}
 public float[] GetB(){return B;} public void SetB(float[] v){this.B=v;}
 public float[] GetA(){return A;} public void SetA(float[] v){this.A=v;}
}
