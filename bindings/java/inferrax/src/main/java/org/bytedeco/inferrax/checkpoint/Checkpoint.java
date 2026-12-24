package org.bytedeco.inferrax.checkpoint;
import java.util.Map;
import org.bytedeco.inferrax.experts.Entry;
import org.bytedeco.inferrax.linear.Packed;
import org.bytedeco.inferrax.mistral5.Config;
import java.io.File;
import org.bytedeco.inferrax.QuantFormat;
import org.bytedeco.inferrax.experts.ExpertCache;
import org.bytedeco.inferrax.linear.Linear;
import org.bytedeco.inferrax.prism.Prism;
import org.bytedeco.inferrax.quant.ActQuantMode;
import org.bytedeco.inferrax.qwen4.Qwen4Template;
/** Transpiled from Rust `src/checkpoint.rs` struct Checkpoint (full field-for-field transpilation). */
public final class Checkpoint {
 /** Rust field type: `PathBuf`. */ public String Dir;
 /** Rust field type: `Value`. */ public org.json.JSONObject Config;
 /** Rust field type: `Vec<u32>`. */ public int[] Eos;
 /** Rust field type: `RefCell<HashMap<(usize, usize, usize), Packed>>`. */ public java.util.Map<org.bytedeco.inferrax.Triple<Long,Long,Long>, org.bytedeco.inferrax.linear.Packed> MmapMetal;
 /** Rust field type: `Vec<Mmap>`. */ public byte[][] Shards;
 /** Rust field type: `Vec<File>`. */ public File[] Sources;
 /** Rust field type: `Option<RefCell<ExpertCache>>`. */ public ExpertCache Experts;
 /** Rust field type: `usize`. */ public long SharedBudget;
 /** Rust field type: `Cell<usize>`. */ public long SharedUsed;
 /** Rust field type: `u64`. */ public long SharedId;
 /** Rust field type: `u64`. */ public long SharedGeneration;
 /** Rust field type: `bool`. */ public boolean KvFp16;
 /** Rust field type: `Option<QuantFormat>`. */ public QuantFormat TargetQuant;
 /** Rust field type: `bool`. */ public boolean QuantLmHead;
 /** Rust field type: `ActQuantMode`. */ public ActQuantMode ActQuant;
 /** Rust field type: `Vec<Entry>`. */ public Entry[] Entries;
 /** Rust field type: `HashMap<String, usize>`. */ public java.util.Map<String, Long> EntryIndex;
 /** Rust field type: `Vec<String>`. */ public String[] EntryNames;
 /** Rust field type: `RefCell<HashMap<String, Rc<Packed>>>`. */ public java.util.Map<String, org.bytedeco.inferrax.linear.Packed> AuxBuffers;
 /** Rust field type: `RefCell<Option<Rc<crate::qwen4::Qwen4Template>>>`. */ public Qwen4Template Qwen4Template;
 /** Rust field type: `Option<Prism>`. */ public Prism Prism;
 /** Rust field type: `OnceCell<Linear>`. */ public Linear Gpu;
 public Checkpoint(){}
 public Checkpoint(String p0, org.json.JSONObject p1, int[] p2, java.util.Map<org.bytedeco.inferrax.Triple<Long,Long,Long>, org.bytedeco.inferrax.linear.Packed> p3, byte[][] p4, File[] p5, ExpertCache p6, long p7, long p8, long p9, long p10, boolean p11, QuantFormat p12, boolean p13, ActQuantMode p14, Entry[] p15, java.util.Map<String, Long> p16, String[] p17, java.util.Map<String, org.bytedeco.inferrax.linear.Packed> p18, Qwen4Template p19, Prism p20, Linear p21){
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
 public java.util.Map<org.bytedeco.inferrax.Triple<Long,Long,Long>, org.bytedeco.inferrax.linear.Packed> GetMmapMetal(){return MmapMetal;} public void SetMmapMetal(java.util.Map<org.bytedeco.inferrax.Triple<Long,Long,Long>, org.bytedeco.inferrax.linear.Packed> v){this.MmapMetal=v;}
 public byte[][] GetShards(){return Shards;} public void SetShards(byte[][] v){this.Shards=v;}
 public File[] GetSources(){return Sources;} public void SetSources(File[] v){this.Sources=v;}
 public ExpertCache GetExperts(){return Experts;} public void SetExperts(ExpertCache v){this.Experts=v;}
 public long GetSharedBudget(){return SharedBudget;} public void SetSharedBudget(long v){this.SharedBudget=v;}
 public long GetSharedUsed(){return SharedUsed;} public void SetSharedUsed(long v){this.SharedUsed=v;}
 public long GetSharedId(){return SharedId;} public void SetSharedId(long v){this.SharedId=v;}
 public long GetSharedGeneration(){return SharedGeneration;} public void SetSharedGeneration(long v){this.SharedGeneration=v;}
 public boolean GetKvFp16(){return KvFp16;} public void SetKvFp16(boolean v){this.KvFp16=v;}
 public QuantFormat GetTargetQuant(){return TargetQuant;} public void SetTargetQuant(QuantFormat v){this.TargetQuant=v;}
 public boolean GetQuantLmHead(){return QuantLmHead;} public void SetQuantLmHead(boolean v){this.QuantLmHead=v;}
 public ActQuantMode GetActQuant(){return ActQuant;} public void SetActQuant(ActQuantMode v){this.ActQuant=v;}
 public Entry[] GetEntries(){return Entries;} public void SetEntries(Entry[] v){this.Entries=v;}
 public java.util.Map<String, Long> GetEntryIndex(){return EntryIndex;} public void SetEntryIndex(java.util.Map<String, Long> v){this.EntryIndex=v;}
 public String[] GetEntryNames(){return EntryNames;} public void SetEntryNames(String[] v){this.EntryNames=v;}
 public java.util.Map<String, org.bytedeco.inferrax.linear.Packed> GetAuxBuffers(){return AuxBuffers;} public void SetAuxBuffers(java.util.Map<String, org.bytedeco.inferrax.linear.Packed> v){this.AuxBuffers=v;}
 public Qwen4Template GetQwen4Template(){return Qwen4Template;} public void SetQwen4Template(Qwen4Template v){this.Qwen4Template=v;}
 public Prism GetPrism(){return Prism;} public void SetPrism(Prism v){this.Prism=v;}
 public Linear GetGpu(){return Gpu;} public void SetGpu(Linear v){this.Gpu=v;}
}
