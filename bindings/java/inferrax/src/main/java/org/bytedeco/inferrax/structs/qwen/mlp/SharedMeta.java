package org.bytedeco.inferrax.structs.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct SharedMeta (full field-for-field transpilation). */
public final class SharedMeta {
 /** Rust field type: `usize`. */ public long Hidden;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `[u64; 3]`. */ public long[] Addrs;
 /** Rust field type: `[*mut std::ffi::c_void; 3]`. */ public long[] Handles;
 public SharedMeta(){}
 public SharedMeta(long p0, int p1, long[] p2, long[] p3){
  this.Hidden=p0;
  this.Flags=p1;
  this.Addrs=p2;
  this.Handles=p3;
 }
 public long GetHidden(){return Hidden;} public void SetHidden(long v){this.Hidden=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public long[] GetAddrs(){return Addrs;} public void SetAddrs(long[] v){this.Addrs=v;}
 public long[] GetHandles(){return Handles;} public void SetHandles(long[] v){this.Handles=v;}
}
