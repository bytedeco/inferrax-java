package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct KvCore (full field-for-field transpilation). */
public final class KvCore {
 /** Rust field type: `Vec<Group>`. */ public Object[] Groups;
 /** Rust field type: `HitSearch`. */ public Object Search;
 /** Rust field type: `PagePool`. */ public Object Pool;
 /** Rust field type: `bool`. */ public boolean Caching;
 /** Rust field type: `bool`. */ public boolean Eagle;
 /** Rust field type: `i64`. */ public long MaxModelLen;
 /** Rust field type: `KeyHasher`. */ public Object Hasher;
 /** Rust field type: `Vec<Option<ReqKv>>`. */ public Object[] Reqs;
 /** Rust field type: `Vec<usize>`. */ public long[] FreeSlots;
 public KvCore(){}
 public KvCore(Object[] p0, Object p1, Object p2, boolean p3, boolean p4, long p5, Object p6, Object[] p7, long[] p8){
  this.Groups=p0;
  this.Search=p1;
  this.Pool=p2;
  this.Caching=p3;
  this.Eagle=p4;
  this.MaxModelLen=p5;
  this.Hasher=p6;
  this.Reqs=p7;
  this.FreeSlots=p8;
 }
 public Object[] GetGroups(){return Groups;} public void SetGroups(Object[] v){this.Groups=v;}
 public Object GetSearch(){return Search;} public void SetSearch(Object v){this.Search=v;}
 public Object GetPool(){return Pool;} public void SetPool(Object v){this.Pool=v;}
 public boolean GetCaching(){return Caching;} public void SetCaching(boolean v){this.Caching=v;}
 public boolean GetEagle(){return Eagle;} public void SetEagle(boolean v){this.Eagle=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public Object GetHasher(){return Hasher;} public void SetHasher(Object v){this.Hasher=v;}
 public Object[] GetReqs(){return Reqs;} public void SetReqs(Object[] v){this.Reqs=v;}
 public long[] GetFreeSlots(){return FreeSlots;} public void SetFreeSlots(long[] v){this.FreeSlots=v;}
}
