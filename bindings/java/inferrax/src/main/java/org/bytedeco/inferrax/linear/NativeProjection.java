package org.bytedeco.inferrax.linear;
import org.bytedeco.inferrax.surgecore.engine.sched.Output;
/** Transpiled from Rust `src/linear.rs` struct NativeProjection (full field-for-field transpilation). */
public final class NativeProjection {
 /** Rust field type: `Layout`. */ public Layout Layout;
 /** Rust field type: `usize`. */ public long Rows;
 /** Rust field type: `*const f32`. */ public long X;
 /** Rust field type: `*const u8`. */ public long Data;
 /** Rust field type: `*const u8`. */ public long Scales;
 /** Rust field type: `*const u8`. */ public long Biases;
 /** Rust field type: `*mut f32`. */ public long Output;
 /** Rust field type: `*mut c_void`. */ public long Packed;
 /** Rust field type: `usize`. */ public long PackedOffset;
 public NativeProjection(){}
 public NativeProjection(Layout p0, long p1, long p2, long p3, long p4, long p5, long p6, long p7, long p8){
  this.Layout=p0;
  this.Rows=p1;
  this.X=p2;
  this.Data=p3;
  this.Scales=p4;
  this.Biases=p5;
  this.Output=p6;
  this.Packed=p7;
  this.PackedOffset=p8;
 }
 public Layout GetLayout(){return Layout;} public void SetLayout(Layout v){this.Layout=v;}
 public long GetRows(){return Rows;} public void SetRows(long v){this.Rows=v;}
 public long GetX(){return X;} public void SetX(long v){this.X=v;}
 public long GetData(){return Data;} public void SetData(long v){this.Data=v;}
 public long GetScales(){return Scales;} public void SetScales(long v){this.Scales=v;}
 public long GetBiases(){return Biases;} public void SetBiases(long v){this.Biases=v;}
 public long GetOutput(){return Output;} public void SetOutput(long v){this.Output=v;}
 public long GetPacked(){return Packed;} public void SetPacked(long v){this.Packed=v;}
 public long GetPackedOffset(){return PackedOffset;} public void SetPackedOffset(long v){this.PackedOffset=v;}
}
