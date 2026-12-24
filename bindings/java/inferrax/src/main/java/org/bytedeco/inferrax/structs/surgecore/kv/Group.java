package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/group.rs` struct Group (full field-for-field transpilation). */
public final class Group {
 /** Rust field type: `Kind`. */ public Object Kind;
 /** Rust field type: `i64`. */ public long PageSize;
 /** Rust field type: `i64`. */ public long TypeIndex;
 public Group(){}
 public Group(Object p0, long p1, long p2){
  this.Kind=p0;
  this.PageSize=p1;
  this.TypeIndex=p2;
 }
 public Object GetKind(){return Kind;} public void SetKind(Object v){this.Kind=v;}
 public long GetPageSize(){return PageSize;} public void SetPageSize(long v){this.PageSize=v;}
 public long GetTypeIndex(){return TypeIndex;} public void SetTypeIndex(long v){this.TypeIndex=v;}
}
