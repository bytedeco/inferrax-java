package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct PrefixEntry (full field-for-field transpilation). */
public final class PrefixEntry {
 /** Rust field type: `Vec<u32>`. */ public int[] Tokens;
 /** Rust field type: `Vec<ImageSpanKey>`. */ public Object[] ImageKeys;
 /** Rust field type: `Decoder<'a>`. */ public Object Decoder;
 /** Rust field type: `Option<dflash2::Session>`. */ public Object Dflash;
 /** Rust field type: `Vec<crate::decoder::PromptSnapshot>`. */ public Object[] Snapshots;
 public PrefixEntry(){}
 public PrefixEntry(int[] p0, Object[] p1, Object p2, Object p3, Object[] p4){
  this.Tokens=p0;
  this.ImageKeys=p1;
  this.Decoder=p2;
  this.Dflash=p3;
  this.Snapshots=p4;
 }
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
 public Object[] GetImageKeys(){return ImageKeys;} public void SetImageKeys(Object[] v){this.ImageKeys=v;}
 public Object GetDecoder(){return Decoder;} public void SetDecoder(Object v){this.Decoder=v;}
 public Object GetDflash(){return Dflash;} public void SetDflash(Object v){this.Dflash=v;}
 public Object[] GetSnapshots(){return Snapshots;} public void SetSnapshots(Object[] v){this.Snapshots=v;}
}
