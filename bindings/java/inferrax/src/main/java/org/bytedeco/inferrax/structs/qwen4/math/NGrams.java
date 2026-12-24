package org.bytedeco.inferrax.structs.qwen4.math;
/** Transpiled from Rust `src/qwen4/math.rs` struct NGrams (full field-for-field transpilation). */
public final class NGrams {
 /** Rust field type: `u32`. */ public int Eos;
 /** Rust field type: `Vec<u32>`. */ public int[] Previous;
 /** Rust field type: `Vec<i64>`. */ public long[] Multipliers;
 /** Rust field type: `Vec<i64>`. */ public long[] Sizes;
 /** Rust field type: `usize`. */ public long HeadsPerOrder;
 public NGrams(){}
 public NGrams(int p0, int[] p1, long[] p2, long[] p3, long p4){
  this.Eos=p0;
  this.Previous=p1;
  this.Multipliers=p2;
  this.Sizes=p3;
  this.HeadsPerOrder=p4;
 }
 public int GetEos(){return Eos;} public void SetEos(int v){this.Eos=v;}
 public int[] GetPrevious(){return Previous;} public void SetPrevious(int[] v){this.Previous=v;}
 public long[] GetMultipliers(){return Multipliers;} public void SetMultipliers(long[] v){this.Multipliers=v;}
 public long[] GetSizes(){return Sizes;} public void SetSizes(long[] v){this.Sizes=v;}
 public long GetHeadsPerOrder(){return HeadsPerOrder;} public void SetHeadsPerOrder(long v){this.HeadsPerOrder=v;}
}
