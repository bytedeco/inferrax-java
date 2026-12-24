package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/request.rs` struct RequestTable (full field-for-field transpilation). */
public final class RequestTable {
 /** Rust field type: `Vec<Option<Request>>`. */ public Object[] Slots;
 /** Rust field type: `Vec<u32>`. */ public int[] Gens;
 /** Rust field type: `Vec<u32>`. */ public int[] Free;
 /** Rust field type: `usize`. */ public long Live;
 public RequestTable(){}
 public RequestTable(Object[] p0, int[] p1, int[] p2, long p3){
  this.Slots=p0;
  this.Gens=p1;
  this.Free=p2;
  this.Live=p3;
 }
 public Object[] GetSlots(){return Slots;} public void SetSlots(Object[] v){this.Slots=v;}
 public int[] GetGens(){return Gens;} public void SetGens(int[] v){this.Gens=v;}
 public int[] GetFree(){return Free;} public void SetFree(int[] v){this.Free=v;}
 public long GetLive(){return Live;} public void SetLive(long v){this.Live=v;}
}
