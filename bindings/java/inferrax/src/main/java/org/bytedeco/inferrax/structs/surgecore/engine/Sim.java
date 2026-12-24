package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct Sim (full field-for-field transpilation). */
public final class Sim {
 /** Rust field type: `&'a Case`. */ public Object Case;
 /** Rust field type: `bool`. */ public boolean Async;
 /** Rust field type: `EngineCore`. */ public Object Core;
 /** Rust field type: `HashMap<Handle, usize>`. */ public java.util.Map<Object, Long> Idx;
 /** Rust field type: `Vec<Dev>`. */ public Object[] Dev;
 /** Rust field type: `HashMap<usize, usize>`. */ public java.util.Map<Long, Long> Inflight;
 /** Rust field type: `HashMap<u32, Vec<Option<(i64, i32)>>>`. */ public java.util.Map<Integer, Object[]> Store;
 /** Rust field type: `Outcome`. */ public Object Out;
 /** Rust field type: `Stats`. */ public Object Stats;
 public Sim(){}
 public Sim(Object p0, boolean p1, Object p2, java.util.Map<Object, Long> p3, Object[] p4, java.util.Map<Long, Long> p5, java.util.Map<Integer, Object[]> p6, Object p7, Object p8){
  this.Case=p0;
  this.Async=p1;
  this.Core=p2;
  this.Idx=p3;
  this.Dev=p4;
  this.Inflight=p5;
  this.Store=p6;
  this.Out=p7;
  this.Stats=p8;
 }
 public Object GetCase(){return Case;} public void SetCase(Object v){this.Case=v;}
 public boolean GetAsync(){return Async;} public void SetAsync(boolean v){this.Async=v;}
 public Object GetCore(){return Core;} public void SetCore(Object v){this.Core=v;}
 public java.util.Map<Object, Long> GetIdx(){return Idx;} public void SetIdx(java.util.Map<Object, Long> v){this.Idx=v;}
 public Object[] GetDev(){return Dev;} public void SetDev(Object[] v){this.Dev=v;}
 public java.util.Map<Long, Long> GetInflight(){return Inflight;} public void SetInflight(java.util.Map<Long, Long> v){this.Inflight=v;}
 public java.util.Map<Integer, Object[]> GetStore(){return Store;} public void SetStore(java.util.Map<Integer, Object[]> v){this.Store=v;}
 public Object GetOut(){return Out;} public void SetOut(Object v){this.Out=v;}
 public Object GetStats(){return Stats;} public void SetStats(Object v){this.Stats=v;}
}
