package org.bytedeco.inferrax.scheduler;
import org.bytedeco.inferrax.surgecore.kv.Tokens;
import org.bytedeco.inferrax.decoder.Decoder;
import org.bytedeco.inferrax.decoder.PromptSnapshot;
import org.bytedeco.inferrax.dflash2.Session;
import org.bytedeco.inferrax.vision.ImageSpanKey;
/** Transpiled from Rust `src/scheduler.rs` struct PrefixEntry (full field-for-field transpilation). */
public final class PrefixEntry {
 /** Rust field type: `Vec<u32>`. */ public int[] Tokens;
 /** Rust field type: `Vec<ImageSpanKey>`. */ public ImageSpanKey[] ImageKeys;
 /** Rust field type: `Decoder<'a>`. */ public Decoder Decoder;
 /** Rust field type: `Option<dflash2::Session>`. */ public Session Dflash;
 /** Rust field type: `Vec<crate::decoder::PromptSnapshot>`. */ public PromptSnapshot[] Snapshots;
 public PrefixEntry(){}
 public PrefixEntry(int[] p0, ImageSpanKey[] p1, Decoder p2, Session p3, PromptSnapshot[] p4){
  this.Tokens=p0;
  this.ImageKeys=p1;
  this.Decoder=p2;
  this.Dflash=p3;
  this.Snapshots=p4;
 }
 public int[] GetTokens(){return Tokens;} public void SetTokens(int[] v){this.Tokens=v;}
 public ImageSpanKey[] GetImageKeys(){return ImageKeys;} public void SetImageKeys(ImageSpanKey[] v){this.ImageKeys=v;}
 public Decoder GetDecoder(){return Decoder;} public void SetDecoder(Decoder v){this.Decoder=v;}
 public Session GetDflash(){return Dflash;} public void SetDflash(Session v){this.Dflash=v;}
 public PromptSnapshot[] GetSnapshots(){return Snapshots;} public void SetSnapshots(PromptSnapshot[] v){this.Snapshots=v;}
}
