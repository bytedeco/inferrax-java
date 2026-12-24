package org.bytedeco.inferrax.ui;
import org.bytedeco.inferrax.surgecore.engine.sched.TokenBudget;
/** Transpiled from Rust `src/ui.rs` struct DashboardMeta (full field-for-field transpilation). */
public final class DashboardMeta {
 /** Rust field type: `String`. */ public String Addr;
 /** Rust field type: `String`. */ public String ModelName;
 /** Rust field type: `String`. */ public String Template;
 /** Rust field type: `String`. */ public String Thinking;
 /** Rust field type: `String`. */ public String WeightsFmt;
 /** Rust field type: `String`. */ public String ActQuant;
 /** Rust field type: `usize`. */ public long MaxModelLen;
 /** Rust field type: `usize`. */ public long Concurrency;
 /** Rust field type: `usize`. */ public long TokenBudget;
 /** Rust field type: `String`. */ public String SpecLabel;
 /** Rust field type: `String`. */ public String KvFmt;
 /** Rust field type: `usize`. */ public long ExpertBudgetBytes;
 /** Rust field type: `u64`. */ public long TotalRamBytes;
 public DashboardMeta(){}
 public DashboardMeta(String p0, String p1, String p2, String p3, String p4, String p5, long p6, long p7, long p8, String p9, String p10, long p11, long p12){
  this.Addr=p0;
  this.ModelName=p1;
  this.Template=p2;
  this.Thinking=p3;
  this.WeightsFmt=p4;
  this.ActQuant=p5;
  this.MaxModelLen=p6;
  this.Concurrency=p7;
  this.TokenBudget=p8;
  this.SpecLabel=p9;
  this.KvFmt=p10;
  this.ExpertBudgetBytes=p11;
  this.TotalRamBytes=p12;
 }
 public String GetAddr(){return Addr;} public void SetAddr(String v){this.Addr=v;}
 public String GetModelName(){return ModelName;} public void SetModelName(String v){this.ModelName=v;}
 public String GetTemplate(){return Template;} public void SetTemplate(String v){this.Template=v;}
 public String GetThinking(){return Thinking;} public void SetThinking(String v){this.Thinking=v;}
 public String GetWeightsFmt(){return WeightsFmt;} public void SetWeightsFmt(String v){this.WeightsFmt=v;}
 public String GetActQuant(){return ActQuant;} public void SetActQuant(String v){this.ActQuant=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public long GetConcurrency(){return Concurrency;} public void SetConcurrency(long v){this.Concurrency=v;}
 public long GetTokenBudget(){return TokenBudget;} public void SetTokenBudget(long v){this.TokenBudget=v;}
 public String GetSpecLabel(){return SpecLabel;} public void SetSpecLabel(String v){this.SpecLabel=v;}
 public String GetKvFmt(){return KvFmt;} public void SetKvFmt(String v){this.KvFmt=v;}
 public long GetExpertBudgetBytes(){return ExpertBudgetBytes;} public void SetExpertBudgetBytes(long v){this.ExpertBudgetBytes=v;}
 public long GetTotalRamBytes(){return TotalRamBytes;} public void SetTotalRamBytes(long v){this.TotalRamBytes=v;}
}
