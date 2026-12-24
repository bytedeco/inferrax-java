package org.bytedeco.inferrax.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/group.rs` struct Group (full field-for-field transpilation). */
public final class Group {
 /** Rust field type: `Kind`. */ public Kind Kind;
 /** Rust field type: `i64`. */ public long PageSize;
 /** Rust field type: `i64`. */ public long TypeIndex;
 public Group(){}
 public Group(Kind p0, long p1, long p2){
  this.Kind=p0;
  this.PageSize=p1;
  this.TypeIndex=p2;
 }
 public Kind GetKind(){return Kind;} public void SetKind(Kind v){this.Kind=v;}
 public long GetPageSize(){return PageSize;} public void SetPageSize(long v){this.PageSize=v;}
 public long GetTypeIndex(){return TypeIndex;} public void SetTypeIndex(long v){this.TypeIndex=v;}
}
