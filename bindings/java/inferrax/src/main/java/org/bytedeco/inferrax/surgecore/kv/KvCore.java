package org.bytedeco.inferrax.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/mod.rs` struct KvCore (full field-for-field transpilation). */
public final class KvCore {
 /** Rust field type: `Vec<Group>`. */ public Group[] Groups;
 /** Rust field type: `HitSearch`. */ public HitSearch Search;
 /** Rust field type: `PagePool`. */ public PagePool Pool;
 /** Rust field type: `bool`. */ public boolean Caching;
 /** Rust field type: `bool`. */ public boolean Eagle;
 /** Rust field type: `i64`. */ public long MaxModelLen;
 /** Rust field type: `KeyHasher`. */ public KeyHasher Hasher;
 /** Rust field type: `Vec<Option<ReqKv>>`. */ public ReqKv[] Reqs;
 /** Rust field type: `Vec<usize>`. */ public long[] FreeSlots;
 public KvCore(){}
 public KvCore(Group[] p0, HitSearch p1, PagePool p2, boolean p3, boolean p4, long p5, KeyHasher p6, ReqKv[] p7, long[] p8){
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
 public Group[] GetGroups(){return Groups;} public void SetGroups(Group[] v){this.Groups=v;}
 public HitSearch GetSearch(){return Search;} public void SetSearch(HitSearch v){this.Search=v;}
 public PagePool GetPool(){return Pool;} public void SetPool(PagePool v){this.Pool=v;}
 public boolean GetCaching(){return Caching;} public void SetCaching(boolean v){this.Caching=v;}
 public boolean GetEagle(){return Eagle;} public void SetEagle(boolean v){this.Eagle=v;}
 public long GetMaxModelLen(){return MaxModelLen;} public void SetMaxModelLen(long v){this.MaxModelLen=v;}
 public KeyHasher GetHasher(){return Hasher;} public void SetHasher(KeyHasher v){this.Hasher=v;}
 public ReqKv[] GetReqs(){return Reqs;} public void SetReqs(ReqKv[] v){this.Reqs=v;}
 public long[] GetFreeSlots(){return FreeSlots;} public void SetFreeSlots(long[] v){this.FreeSlots=v;}
}
