package org.bytedeco.inferrax.structs.linear.prefill;
/** Transpiled from Rust `src/linear/prefill.rs` struct PrefillMoeTile (full field-for-field transpilation). */
public final class PrefillMoeTile {
 /** Rust field type: `u32`. */ public int ExpertId;
 /** Rust field type: `u32`. */ public int SlotStart;
 /** Rust field type: `u32`. */ public int Len;
 /** Rust field type: `u32`. */ public int Pad;
 public PrefillMoeTile(){}
 public PrefillMoeTile(int p0, int p1, int p2, int p3){
  this.ExpertId=p0;
  this.SlotStart=p1;
  this.Len=p2;
  this.Pad=p3;
 }
 public int GetExpertId(){return ExpertId;} public void SetExpertId(int v){this.ExpertId=v;}
 public int GetSlotStart(){return SlotStart;} public void SetSlotStart(int v){this.SlotStart=v;}
 public int GetLen(){return Len;} public void SetLen(int v){this.Len=v;}
 public int GetPad(){return Pad;} public void SetPad(int v){this.Pad=v;}
}
