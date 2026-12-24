package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/snapshot.rs` struct SnapshotIndex (full field-for-field transpilation). */
public final class SnapshotIndex {
 /** Rust field type: `i64`. */ public long NumSlots;
 /** Rust field type: `i64`. */ public long Offset;
 /** Rust field type: `Vec<(SnapKey, i64)>`. */ public Object[] Ready;
 /** Rust field type: `Vec<(i64, SnapKey)>`. */ public Object[] Pending;
 /** Rust field type: `Vec<i64>`. */ public long[] Free;
 /** Rust field type: `SnapStats`. */ public Object Stats;
 public SnapshotIndex(){}
 public SnapshotIndex(long p0, long p1, Object[] p2, Object[] p3, long[] p4, Object p5){
  this.NumSlots=p0;
  this.Offset=p1;
  this.Ready=p2;
  this.Pending=p3;
  this.Free=p4;
  this.Stats=p5;
 }
 public long GetNumSlots(){return NumSlots;} public void SetNumSlots(long v){this.NumSlots=v;}
 public long GetOffset(){return Offset;} public void SetOffset(long v){this.Offset=v;}
 public Object[] GetReady(){return Ready;} public void SetReady(Object[] v){this.Ready=v;}
 public Object[] GetPending(){return Pending;} public void SetPending(Object[] v){this.Pending=v;}
 public long[] GetFree(){return Free;} public void SetFree(long[] v){this.Free=v;}
 public Object GetStats(){return Stats;} public void SetStats(Object v){this.Stats=v;}
}
