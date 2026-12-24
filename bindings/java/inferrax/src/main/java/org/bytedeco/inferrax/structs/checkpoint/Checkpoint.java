package org.bytedeco.inferrax.structs.checkpoint;
/** Transpiled from Rust `src/checkpoint.rs` struct Checkpoint (full field-for-field transpilation). */
public final class Checkpoint {
 /** Rust field type: `PathBuf`. */ public String Dir;
 /** Rust field type: `Value`. */ public org.json.JSONObject Config;
 /** Rust field type: `Vec<u32>`. */ public int[] Eos;
 /** Rust field type: `RefCell<HashMap<(usize, usize, usize), Packed>>`. */ public java.util.Map<Object, Object> MmapMetal;
 /** Rust field type: `Vec<Mmap>`. */ public byte[][] Shards;
 /** Rust field type: `Vec<File>`. */ public Object[] Sources;
 /** Rust field type: `Option<RefCell<ExpertCache>>`. */ public Object Experts;
 /** Rust field type: `usize`. */ public long SharedBudget;
 /** Rust field type: `Cell<usize>`. */ public long SharedUsed;
 /** Rust field type: `u64`. */ public long SharedId;
 /** Rust field type: `u64`. */ public long SharedGeneration;
 /** Rust field type: `bool`. */ public boolean KvFp16;
 /** Rust field type: `Option<QuantFormat>`. */ public Object TargetQuant;
 /** Rust field type: `bool`. */ public boolean QuantLmHead;
 /** Rust field type: `ActQuantMode`. */ public Object ActQuant;
 /** Rust field type: `Vec<Entry>`. */ public Object[] Entries;
 /** Rust field type: `HashMap<String, usize>`. */ public java.util.Map<String, Long> EntryIndex;
 /** Rust field type: `Vec<String>`. */ public String[] EntryNames;
 /** Rust field type: `RefCell<HashMap<String, Rc<Packed>>>`. */ public java.util.Map<String, Object> AuxBuffers;
 /** Rust field type: `RefCell<Option<Rc<crate::qwen4::Qwen4Template>>>`. */ public Object Qwen4Template;
 /** Rust field type: `Option<Prism>`. */ public Object Prism;
 /** Rust field type: `OnceCell<Linear>`. */ public Object Gpu;
 public Checkpoint(){}
 public Checkpoint(String p0, org.json.JSONObject p1, int[] p2, java.util.Map<Object, Object> p3, byte[][] p4, Object[] p5, Object p6, long p7, long p8, long p9, long p10, boolean p11, Object p12, boolean p13, Object p14, Object[] p15, java.util.Map<String, Long> p16, String[] p17, java.util.Map<String, Object> p18, Object p19, Object p20, Object p21){
  this.Dir=p0;
  this.Config=p1;
  this.Eos=p2;
  this.MmapMetal=p3;
  this.Shards=p4;
  this.Sources=p5;
  this.Experts=p6;
  this.SharedBudget=p7;
  this.SharedUsed=p8;
  this.SharedId=p9;
  this.SharedGeneration=p10;
  this.KvFp16=p11;
  this.TargetQuant=p12;
  this.QuantLmHead=p13;
  this.ActQuant=p14;
  this.Entries=p15;
  this.EntryIndex=p16;
  this.EntryNames=p17;
  this.AuxBuffers=p18;
  this.Qwen4Template=p19;
  this.Prism=p20;
  this.Gpu=p21;
 }
 public String GetDir(){return Dir;} public void SetDir(String v){this.Dir=v;}
 public org.json.JSONObject GetConfig(){return Config;} public void SetConfig(org.json.JSONObject v){this.Config=v;}
 public int[] GetEos(){return Eos;} public void SetEos(int[] v){this.Eos=v;}
 public java.util.Map<Object, Object> GetMmapMetal(){return MmapMetal;} public void SetMmapMetal(java.util.Map<Object, Object> v){this.MmapMetal=v;}
 public byte[][] GetShards(){return Shards;} public void SetShards(byte[][] v){this.Shards=v;}
 public Object[] GetSources(){return Sources;} public void SetSources(Object[] v){this.Sources=v;}
 public Object GetExperts(){return Experts;} public void SetExperts(Object v){this.Experts=v;}
 public long GetSharedBudget(){return SharedBudget;} public void SetSharedBudget(long v){this.SharedBudget=v;}
 public long GetSharedUsed(){return SharedUsed;} public void SetSharedUsed(long v){this.SharedUsed=v;}
 public long GetSharedId(){return SharedId;} public void SetSharedId(long v){this.SharedId=v;}
 public long GetSharedGeneration(){return SharedGeneration;} public void SetSharedGeneration(long v){this.SharedGeneration=v;}
 public boolean GetKvFp16(){return KvFp16;} public void SetKvFp16(boolean v){this.KvFp16=v;}
 public Object GetTargetQuant(){return TargetQuant;} public void SetTargetQuant(Object v){this.TargetQuant=v;}
 public boolean GetQuantLmHead(){return QuantLmHead;} public void SetQuantLmHead(boolean v){this.QuantLmHead=v;}
 public Object GetActQuant(){return ActQuant;} public void SetActQuant(Object v){this.ActQuant=v;}
 public Object[] GetEntries(){return Entries;} public void SetEntries(Object[] v){this.Entries=v;}
 public java.util.Map<String, Long> GetEntryIndex(){return EntryIndex;} public void SetEntryIndex(java.util.Map<String, Long> v){this.EntryIndex=v;}
 public String[] GetEntryNames(){return EntryNames;} public void SetEntryNames(String[] v){this.EntryNames=v;}
 public java.util.Map<String, Object> GetAuxBuffers(){return AuxBuffers;} public void SetAuxBuffers(java.util.Map<String, Object> v){this.AuxBuffers=v;}
 public Object GetQwen4Template(){return Qwen4Template;} public void SetQwen4Template(Object v){this.Qwen4Template=v;}
 public Object GetPrism(){return Prism;} public void SetPrism(Object v){this.Prism=v;}
 public Object GetGpu(){return Gpu;} public void SetGpu(Object v){this.Gpu=v;}
}
