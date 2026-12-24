package org.bytedeco.inferrax.structs.scheduler;
/** Transpiled from Rust `src/scheduler.rs` struct Scheduler (full field-for-field transpilation). */
public final class Scheduler {
 /** Rust field type: `&'a Checkpoint`. */ public Object Checkpoint;
 /** Rust field type: `EngineCore`. */ public Object Core;
 /** Rust field type: `HashMap<Handle, Sequence<'a>>`. */ public java.util.Map<Object, Object> Sequences;
 /** Rust field type: `HashMap<String, Handle>`. */ public java.util.Map<String, Object> Ids;
 /** Rust field type: `Vec<Event>`. */ public Object[] Pending;
 /** Rust field type: `Vec<i32>`. */ public int[] StopIds;
 /** Rust field type: `u32`. */ public int Vocab;
 /** Rust field type: `usize`. */ public long MaxSequences;
 /** Rust field type: `Option<usize>`. */ public Long MaxModelLenOverride;
 /** Rust field type: `usize`. */ public long ContextLimit;
 /** Rust field type: `Option<[i32; 10]>`. */ public int[] Digits;
 /** Rust field type: `Option<&'a DFlash2>`. */ public Object Dflash;
 /** Rust field type: `bool`. */ public boolean BuiltinMtp;
 /** Rust field type: `DraftStats`. */ public Object DraftStats;
 /** Rust field type: `usize`. */ public long PrefixCacheCap;
 /** Rust field type: `VecDeque<PrefixEntry<'a>>`. */ public Object[] PrefixCache;
 /** Rust field type: `usize`. */ public long PrefixHits;
 /** Rust field type: `usize`. */ public long PrefixMisses;
 /** Rust field type: `usize`. */ public long PrefixTokensRead;
 /** Rust field type: `String`. */ public String Head;
 /** Rust field type: `Option<String>`. */ public String Failure;
 public Scheduler(){}
 public Scheduler(Object p0, Object p1, java.util.Map<Object, Object> p2, java.util.Map<String, Object> p3, Object[] p4, int[] p5, int p6, long p7, Long p8, long p9, int[] p10, Object p11, boolean p12, Object p13, long p14, Object[] p15, long p16, long p17, long p18, String p19, String p20){
  this.Checkpoint=p0;
  this.Core=p1;
  this.Sequences=p2;
  this.Ids=p3;
  this.Pending=p4;
  this.StopIds=p5;
  this.Vocab=p6;
  this.MaxSequences=p7;
  this.MaxModelLenOverride=p8;
  this.ContextLimit=p9;
  this.Digits=p10;
  this.Dflash=p11;
  this.BuiltinMtp=p12;
  this.DraftStats=p13;
  this.PrefixCacheCap=p14;
  this.PrefixCache=p15;
  this.PrefixHits=p16;
  this.PrefixMisses=p17;
  this.PrefixTokensRead=p18;
  this.Head=p19;
  this.Failure=p20;
 }
 public Object GetCheckpoint(){return Checkpoint;} public void SetCheckpoint(Object v){this.Checkpoint=v;}
 public Object GetCore(){return Core;} public void SetCore(Object v){this.Core=v;}
 public java.util.Map<Object, Object> GetSequences(){return Sequences;} public void SetSequences(java.util.Map<Object, Object> v){this.Sequences=v;}
 public java.util.Map<String, Object> GetIds(){return Ids;} public void SetIds(java.util.Map<String, Object> v){this.Ids=v;}
 public Object[] GetPending(){return Pending;} public void SetPending(Object[] v){this.Pending=v;}
 public int[] GetStopIds(){return StopIds;} public void SetStopIds(int[] v){this.StopIds=v;}
 public int GetVocab(){return Vocab;} public void SetVocab(int v){this.Vocab=v;}
 public long GetMaxSequences(){return MaxSequences;} public void SetMaxSequences(long v){this.MaxSequences=v;}
 public Long GetMaxModelLenOverride(){return MaxModelLenOverride;} public void SetMaxModelLenOverride(Long v){this.MaxModelLenOverride=v;}
 public long GetContextLimit(){return ContextLimit;} public void SetContextLimit(long v){this.ContextLimit=v;}
 public int[] GetDigits(){return Digits;} public void SetDigits(int[] v){this.Digits=v;}
 public Object GetDflash(){return Dflash;} public void SetDflash(Object v){this.Dflash=v;}
 public boolean GetBuiltinMtp(){return BuiltinMtp;} public void SetBuiltinMtp(boolean v){this.BuiltinMtp=v;}
 public Object GetDraftStats(){return DraftStats;} public void SetDraftStats(Object v){this.DraftStats=v;}
 public long GetPrefixCacheCap(){return PrefixCacheCap;} public void SetPrefixCacheCap(long v){this.PrefixCacheCap=v;}
 public Object[] GetPrefixCache(){return PrefixCache;} public void SetPrefixCache(Object[] v){this.PrefixCache=v;}
 public long GetPrefixHits(){return PrefixHits;} public void SetPrefixHits(long v){this.PrefixHits=v;}
 public long GetPrefixMisses(){return PrefixMisses;} public void SetPrefixMisses(long v){this.PrefixMisses=v;}
 public long GetPrefixTokensRead(){return PrefixTokensRead;} public void SetPrefixTokensRead(long v){this.PrefixTokensRead=v;}
 public String GetHead(){return Head;} public void SetHead(String v){this.Head=v;}
 public String GetFailure(){return Failure;} public void SetFailure(String v){this.Failure=v;}
}
