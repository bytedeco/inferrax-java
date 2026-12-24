package org.bytedeco.inferrax.surgecore.kv;
import java.math.BigInteger;
import org.bytedeco.inferrax.surgecore.engine.Stats;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `vendor/surgecore/src/kv/snapshot.rs` struct SnapshotIndex (full field-for-field transpilation). */
public final class SnapshotIndex {
 /** Rust field type: `i64`. */ public long NumSlots;
 /** Rust field type: `i64`. */ public long Offset;
 /** Rust field type: `Vec<(SnapKey, i64)>`. */ public Pair<java.math.BigInteger, Long>[] Ready;
 /** Rust field type: `Vec<(i64, SnapKey)>`. */ public Pair<Long, java.math.BigInteger>[] Pending;
 /** Rust field type: `Vec<i64>`. */ public long[] Free;
 /** Rust field type: `SnapStats`. */ public SnapStats Stats;
 public SnapshotIndex(){}
 public SnapshotIndex(long p0, long p1, Pair<java.math.BigInteger, Long>[] p2, Pair<Long, java.math.BigInteger>[] p3, long[] p4, SnapStats p5){
  this.NumSlots=p0;
  this.Offset=p1;
  this.Ready=p2;
  this.Pending=p3;
  this.Free=p4;
  this.Stats=p5;
 }
 public long GetNumSlots(){return NumSlots;} public void SetNumSlots(long v){this.NumSlots=v;}
 public long GetOffset(){return Offset;} public void SetOffset(long v){this.Offset=v;}
 public Pair<java.math.BigInteger, Long>[] GetReady(){return Ready;} public void SetReady(Pair<java.math.BigInteger, Long>[] v){this.Ready=v;}
 public Pair<Long, java.math.BigInteger>[] GetPending(){return Pending;} public void SetPending(Pair<Long, java.math.BigInteger>[] v){this.Pending=v;}
 public long[] GetFree(){return Free;} public void SetFree(long[] v){this.Free=v;}
 public SnapStats GetStats(){return Stats;} public void SetStats(SnapStats v){this.Stats=v;}
}
