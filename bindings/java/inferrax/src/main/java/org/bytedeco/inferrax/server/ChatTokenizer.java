package org.bytedeco.inferrax.server;
import org.bytedeco.inferrax.surgecore.kv.Kind;
/** Transpiled from Rust `src/server.rs` struct ChatTokenizer (full field-for-field transpilation). */
public final class ChatTokenizer {
 /** Rust field type: `Tokenizer`. */ public org.bytedeco.tokenizers.Tokenizer Tokenizer;
 /** Rust field type: `TemplateKind`. */ public TemplateKind Kind;
 /** Rust field type: `Vec<u32>`. */ public int[] EosIds;
 /** Rust field type: `Option<u32>`. */ public Integer ImStart;
 /** Rust field type: `Option<u32>`. */ public Integer ImEnd;
 /** Rust field type: `Option<u32>`. */ public Integer ThinkOpen;
 /** Rust field type: `Option<u32>`. */ public Integer ThinkClose;
 /** Rust field type: `Option<u32>`. */ public Integer Bos;
 /** Rust field type: `Option<u32>`. */ public Integer Eos;
 /** Rust field type: `Option<u32>`. */ public Integer InstOpen;
 /** Rust field type: `Option<u32>`. */ public Integer InstClose;
 /** Rust field type: `Option<u32>`. */ public Integer MistralThinkOpen;
 /** Rust field type: `Option<u32>`. */ public Integer MistralThinkClose;
 /** Rust field type: `Option<u32>`. */ public Integer MistralSysOpen;
 /** Rust field type: `Option<u32>`. */ public Integer MistralSysClose;
 /** Rust field type: `Option<u32>`. */ public Integer MistralSettingsOpen;
 /** Rust field type: `Option<u32>`. */ public Integer MistralSettingsClose;
 /** Rust field type: `Option<u32>`. */ public Integer MistralArgs;
 /** Rust field type: `Option<u32>`. */ public Integer MistralToolsOpen;
 /** Rust field type: `Option<u32>`. */ public Integer MistralToolsClose;
 /** Rust field type: `Option<u32>`. */ public Integer MistralToolCalls;
 /** Rust field type: `Option<u32>`. */ public Integer MistralToolResultsOpen;
 /** Rust field type: `Option<u32>`. */ public Integer MistralToolResultsClose;
 public ChatTokenizer(){}
 public ChatTokenizer(org.bytedeco.tokenizers.Tokenizer p0, TemplateKind p1, int[] p2, Integer p3, Integer p4, Integer p5, Integer p6, Integer p7, Integer p8, Integer p9, Integer p10, Integer p11, Integer p12, Integer p13, Integer p14, Integer p15, Integer p16, Integer p17, Integer p18, Integer p19, Integer p20, Integer p21, Integer p22){
  this.Tokenizer=p0;
  this.Kind=p1;
  this.EosIds=p2;
  this.ImStart=p3;
  this.ImEnd=p4;
  this.ThinkOpen=p5;
  this.ThinkClose=p6;
  this.Bos=p7;
  this.Eos=p8;
  this.InstOpen=p9;
  this.InstClose=p10;
  this.MistralThinkOpen=p11;
  this.MistralThinkClose=p12;
  this.MistralSysOpen=p13;
  this.MistralSysClose=p14;
  this.MistralSettingsOpen=p15;
  this.MistralSettingsClose=p16;
  this.MistralArgs=p17;
  this.MistralToolsOpen=p18;
  this.MistralToolsClose=p19;
  this.MistralToolCalls=p20;
  this.MistralToolResultsOpen=p21;
  this.MistralToolResultsClose=p22;
 }
 public org.bytedeco.tokenizers.Tokenizer GetTokenizer(){return Tokenizer;} public void SetTokenizer(org.bytedeco.tokenizers.Tokenizer v){this.Tokenizer=v;}
 public TemplateKind GetKind(){return Kind;} public void SetKind(TemplateKind v){this.Kind=v;}
 public int[] GetEosIds(){return EosIds;} public void SetEosIds(int[] v){this.EosIds=v;}
 public Integer GetImStart(){return ImStart;} public void SetImStart(Integer v){this.ImStart=v;}
 public Integer GetImEnd(){return ImEnd;} public void SetImEnd(Integer v){this.ImEnd=v;}
 public Integer GetThinkOpen(){return ThinkOpen;} public void SetThinkOpen(Integer v){this.ThinkOpen=v;}
 public Integer GetThinkClose(){return ThinkClose;} public void SetThinkClose(Integer v){this.ThinkClose=v;}
 public Integer GetBos(){return Bos;} public void SetBos(Integer v){this.Bos=v;}
 public Integer GetEos(){return Eos;} public void SetEos(Integer v){this.Eos=v;}
 public Integer GetInstOpen(){return InstOpen;} public void SetInstOpen(Integer v){this.InstOpen=v;}
 public Integer GetInstClose(){return InstClose;} public void SetInstClose(Integer v){this.InstClose=v;}
 public Integer GetMistralThinkOpen(){return MistralThinkOpen;} public void SetMistralThinkOpen(Integer v){this.MistralThinkOpen=v;}
 public Integer GetMistralThinkClose(){return MistralThinkClose;} public void SetMistralThinkClose(Integer v){this.MistralThinkClose=v;}
 public Integer GetMistralSysOpen(){return MistralSysOpen;} public void SetMistralSysOpen(Integer v){this.MistralSysOpen=v;}
 public Integer GetMistralSysClose(){return MistralSysClose;} public void SetMistralSysClose(Integer v){this.MistralSysClose=v;}
 public Integer GetMistralSettingsOpen(){return MistralSettingsOpen;} public void SetMistralSettingsOpen(Integer v){this.MistralSettingsOpen=v;}
 public Integer GetMistralSettingsClose(){return MistralSettingsClose;} public void SetMistralSettingsClose(Integer v){this.MistralSettingsClose=v;}
 public Integer GetMistralArgs(){return MistralArgs;} public void SetMistralArgs(Integer v){this.MistralArgs=v;}
 public Integer GetMistralToolsOpen(){return MistralToolsOpen;} public void SetMistralToolsOpen(Integer v){this.MistralToolsOpen=v;}
 public Integer GetMistralToolsClose(){return MistralToolsClose;} public void SetMistralToolsClose(Integer v){this.MistralToolsClose=v;}
 public Integer GetMistralToolCalls(){return MistralToolCalls;} public void SetMistralToolCalls(Integer v){this.MistralToolCalls=v;}
 public Integer GetMistralToolResultsOpen(){return MistralToolResultsOpen;} public void SetMistralToolResultsOpen(Integer v){this.MistralToolResultsOpen=v;}
 public Integer GetMistralToolResultsClose(){return MistralToolResultsClose;} public void SetMistralToolResultsClose(Integer v){this.MistralToolResultsClose=v;}
}
