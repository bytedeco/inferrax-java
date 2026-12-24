package org.bytedeco.inferrax.scheduler;
import org.bytedeco.inferrax.decoder.Decoder;
import org.bytedeco.inferrax.decoder.PromptSnapshot;
import org.bytedeco.inferrax.dflash2.Session;
import org.bytedeco.inferrax.vision.ImageSpanKey;
import org.bytedeco.inferrax.vision.PromptMultimodal;
/** Transpiled from Rust `src/scheduler.rs` struct Sequence (full field-for-field transpilation). */
public final class Sequence {
 /** Rust field type: `String`. */ public String Id;
 /** Rust field type: `Option<Decoder<'a>>`. */ public Decoder Decoder;
 /** Rust field type: `Option<dflash2::Session>`. */ public Session Dflash;
 /** Rust field type: `usize`. */ public long PrefixOffset;
 /** Rust field type: `usize`. */ public long PromptLen;
 /** Rust field type: `usize`. */ public long Computed;
 /** Rust field type: `Vec<u32>`. */ public int[] FedTokens;
 /** Rust field type: `Vec<ImageSpanKey>`. */ public ImageSpanKey[] ImageKeys;
 /** Rust field type: `Option<Arc<PromptMultimodal>>`. */ public PromptMultimodal Multimodal;
 /** Rust field type: `Vec<crate::decoder::PromptSnapshot>`. */ public PromptSnapshot[] Snapshots;
 /** Rust field type: `Vec<usize>`. */ public long[] PendingCheckpoints;
 /** Rust field type: `usize`. */ public long ResumeDrafting;
 /** Rust field type: `f32`. */ public float MtpAccEwma;
 public Sequence(){}
 public Sequence(String p0, Decoder p1, Session p2, long p3, long p4, long p5, int[] p6, ImageSpanKey[] p7, PromptMultimodal p8, PromptSnapshot[] p9, long[] p10, long p11, float p12){
  this.Id=p0;
  this.Decoder=p1;
  this.Dflash=p2;
  this.PrefixOffset=p3;
  this.PromptLen=p4;
  this.Computed=p5;
  this.FedTokens=p6;
  this.ImageKeys=p7;
  this.Multimodal=p8;
  this.Snapshots=p9;
  this.PendingCheckpoints=p10;
  this.ResumeDrafting=p11;
  this.MtpAccEwma=p12;
 }
 public String GetId(){return Id;} public void SetId(String v){this.Id=v;}
 public Decoder GetDecoder(){return Decoder;} public void SetDecoder(Decoder v){this.Decoder=v;}
 public Session GetDflash(){return Dflash;} public void SetDflash(Session v){this.Dflash=v;}
 public long GetPrefixOffset(){return PrefixOffset;} public void SetPrefixOffset(long v){this.PrefixOffset=v;}
 public long GetPromptLen(){return PromptLen;} public void SetPromptLen(long v){this.PromptLen=v;}
 public long GetComputed(){return Computed;} public void SetComputed(long v){this.Computed=v;}
 public int[] GetFedTokens(){return FedTokens;} public void SetFedTokens(int[] v){this.FedTokens=v;}
 public ImageSpanKey[] GetImageKeys(){return ImageKeys;} public void SetImageKeys(ImageSpanKey[] v){this.ImageKeys=v;}
 public PromptMultimodal GetMultimodal(){return Multimodal;} public void SetMultimodal(PromptMultimodal v){this.Multimodal=v;}
 public PromptSnapshot[] GetSnapshots(){return Snapshots;} public void SetSnapshots(PromptSnapshot[] v){this.Snapshots=v;}
 public long[] GetPendingCheckpoints(){return PendingCheckpoints;} public void SetPendingCheckpoints(long[] v){this.PendingCheckpoints=v;}
 public long GetResumeDrafting(){return ResumeDrafting;} public void SetResumeDrafting(long v){this.ResumeDrafting=v;}
 public float GetMtpAccEwma(){return MtpAccEwma;} public void SetMtpAccEwma(float v){this.MtpAccEwma=v;}
}
