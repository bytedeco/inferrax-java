package org.bytedeco.inferrax.structs.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct AddrsCache (full field-for-field transpilation). */
public final class AddrsCache {
 /** Rust field type: `u64`. */ public long Cid;
 /** Rust field type: `[u64; 3]`. */ public long[] Generation;
 /** Rust field type: `usize`. */ public long Complete;
 /** Rust field type: `Vec<[u64; 3]>`. */ public long[][] Addrs;
 /** Rust field type: `Option<std::rc::Rc<crate::linear::Packed>>`. */ public Object TableBuf;
 /** Rust field type: `Option<std::rc::Rc<[[u32; 3]; 256]>>`. */ public Object Slots;
 public AddrsCache(){}
 public AddrsCache(long p0, long[] p1, long p2, long[][] p3, Object p4, Object p5){
  this.Cid=p0;
  this.Generation=p1;
  this.Complete=p2;
  this.Addrs=p3;
  this.TableBuf=p4;
  this.Slots=p5;
 }
 public long GetCid(){return Cid;} public void SetCid(long v){this.Cid=v;}
 public long[] GetGeneration(){return Generation;} public void SetGeneration(long[] v){this.Generation=v;}
 public long GetComplete(){return Complete;} public void SetComplete(long v){this.Complete=v;}
 public long[][] GetAddrs(){return Addrs;} public void SetAddrs(long[][] v){this.Addrs=v;}
 public Object GetTableBuf(){return TableBuf;} public void SetTableBuf(Object v){this.TableBuf=v;}
 public Object GetSlots(){return Slots;} public void SetSlots(Object v){this.Slots=v;}
}
