package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.BufferSnapshot;
/** Transpiled from Rust `src/mistral5.rs` struct Mistral5PromptSnap (full field-for-field transpilation). */
public final class Mistral5PromptSnap {
 /** Rust field type: `usize`. */ public long Pos;
 /** Rust field type: `Option<crate::linear::BufferSnapshot>`. */ public BufferSnapshot GdpBufs;
 /** Rust field type: `Option<Mistral5MtpSnap>`. */ public Mistral5MtpSnap Mtp;
 public Mistral5PromptSnap(){}
 public Mistral5PromptSnap(long p0, BufferSnapshot p1, Mistral5MtpSnap p2){
  this.Pos=p0;
  this.GdpBufs=p1;
  this.Mtp=p2;
 }
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
 public BufferSnapshot GetGdpBufs(){return GdpBufs;} public void SetGdpBufs(BufferSnapshot v){this.GdpBufs=v;}
 public Mistral5MtpSnap GetMtp(){return Mtp;} public void SetMtp(Mistral5MtpSnap v){this.Mtp=v;}
}
