package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` struct Mistral5PromptSnap (full field-for-field transpilation). */
public final class Mistral5PromptSnap {
 /** Rust field type: `usize`. */ public long Pos;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public Object GdpBufs;
 /** Rust field type: `Option<Mistral5MtpSnap>`. */ public Object Mtp;
 public Mistral5PromptSnap(){}
 public Mistral5PromptSnap(long p0, Object p1, Object p2){
  this.Pos=p0;
  this.GdpBufs=p1;
  this.Mtp=p2;
 }
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
 public Object GetGdpBufs(){return GdpBufs;} public void SetGdpBufs(Object v){this.GdpBufs=v;}
 public Object GetMtp(){return Mtp;} public void SetMtp(Object v){this.Mtp=v;}
}
