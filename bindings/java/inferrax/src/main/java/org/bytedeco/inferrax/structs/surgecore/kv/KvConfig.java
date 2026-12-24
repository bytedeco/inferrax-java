package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct KvConfig (full field-for-field transpilation). */
public final class KvConfig {
 /** Rust field type: `usize`. */ public long NumPages;
 /** Rust field type: `Vec<Group>`. */ public Object[] Groups;
 /** Rust field type: `i64`. */ public long MaxModelLen;
 /** Rust field type: `bool`. */ public boolean Caching;
 /** Rust field type: `bool`. */ public boolean Eagle;
 public KvConfig(){}
 public KvConfig(long p0, Object[] p1, long p2, boolean p3, boolean p4){
  this.NumPages=p0;
  this.Groups=p1;
  this.MaxModelLen=p2;
  this.Caching=p3;
  this.Eagle=p4;
 }
 public long GetNumPages(){return NumPages;} public void SetNumPages(long v){this.NumPages=v;}
 public Object[] GetGroups(){return Groups;} public void SetGroups(Object[] v){this.Groups=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public boolean GetCaching(){return Caching;} public void SetCaching(boolean v){this.Caching=v;}
 public boolean GetEagle(){return Eagle;} public void SetEagle(boolean v){this.Eagle=v;}
}
