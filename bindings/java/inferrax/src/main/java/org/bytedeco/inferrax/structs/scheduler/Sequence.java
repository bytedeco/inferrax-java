package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct Sequence (full field-for-field transpilation). */
public final class Sequence {
 /** Rust field type: `String`. */ public String Id;
 /** Rust field type: `Option<Decoder<'a>>`. */ public Object Decoder;
 /** Rust field type: `Option<dflash2::Session>`. */ public Object Dflash;
 /** Rust field type: `usize`. */ public long PrefixOffset;
 /** Rust field type: `usize`. */ public long PromptLen;
 /** Rust field type: `usize`. */ public long Computed;
 /** Rust field type: `Vec<u32>`. */ public int[] FedTokens;
 /** Rust field type: `Vec<ImageSpanKey>`. */ public Object[] ImageKeys;
 /** Rust field type: `Option<Arc<PromptMultimodal>>`. */ public Object Multimodal;
 /** Rust field type: `Vec<crate::decoder::PromptSnapshot>`. */ public Object[] Snapshots;
 /** Rust field type: `Vec<usize>`. */ public long[] PendingCheckpoints;
 /** Rust field type: `usize`. */ public long ResumeDrafting;
 /** Rust field type: `f32`. */ public float MtpAccEwma;
 public Sequence(){}
 public Sequence(String p0, Object p1, Object p2, long p3, long p4, long p5, int[] p6, Object[] p7, Object p8, Object[] p9, long[] p10, long p11, float p12){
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
 public Object GetDecoder(){return Decoder;} public void SetDecoder(Object v){this.Decoder=v;}
 public Object GetDflash(){return Dflash;} public void SetDflash(Object v){this.Dflash=v;}
 public long GetPrefixOffset(){return PrefixOffset;} public void SetPrefixOffset(long v){this.PrefixOffset=v;}
 public long GetPromptLen(){return PromptLen;} public void SetPromptLen(long v){this.PromptLen=v;}
 public long GetComputed(){return Computed;} public void SetComputed(long v){this.Computed=v;}
 public int[] GetFedTokens(){return FedTokens;} public void SetFedTokens(int[] v){this.FedTokens=v;}
 public Object[] GetImageKeys(){return ImageKeys;} public void SetImageKeys(Object[] v){this.ImageKeys=v;}
 public Object GetMultimodal(){return Multimodal;} public void SetMultimodal(Object v){this.Multimodal=v;}
 public Object[] GetSnapshots(){return Snapshots;} public void SetSnapshots(Object[] v){this.Snapshots=v;}
 public long[] GetPendingCheckpoints(){return PendingCheckpoints;} public void SetPendingCheckpoints(long[] v){this.PendingCheckpoints=v;}
 public long GetResumeDrafting(){return ResumeDrafting;} public void SetResumeDrafting(long v){this.ResumeDrafting=v;}
 public float GetMtpAccEwma(){return MtpAccEwma;} public void SetMtpAccEwma(float v){this.MtpAccEwma=v;}
}
