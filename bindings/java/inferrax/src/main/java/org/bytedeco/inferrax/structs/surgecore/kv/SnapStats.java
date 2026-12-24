package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/snapshot.rs` struct SnapStats (full field-for-field transpilation). */
public final class SnapStats {
 /** Rust field type: `u64`. */ public long Restores;
 /** Rust field type: `u64`. */ public long Saves;
 /** Rust field type: `u64`. */ public long KeyedSaves;
 /** Rust field type: `u64`. */ public long Evictions;
 /** Rust field type: `u64`. */ public long Cancels;
 public SnapStats(){}
 public SnapStats(long p0, long p1, long p2, long p3, long p4){
  this.Restores=p0;
  this.Saves=p1;
  this.KeyedSaves=p2;
  this.Evictions=p3;
  this.Cancels=p4;
 }
 public long GetRestores(){return Restores;} public void SetRestores(long v){this.Restores=v;}
 public long GetSaves(){return Saves;} public void SetSaves(long v){this.Saves=v;}
 public long GetKeyedSaves(){return KeyedSaves;} public void SetKeyedSaves(long v){this.KeyedSaves=v;}
 public long GetEvictions(){return Evictions;} public void SetEvictions(long v){this.Evictions=v;}
 public long GetCancels(){return Cancels;} public void SetCancels(long v){this.Cancels=v;}
}
