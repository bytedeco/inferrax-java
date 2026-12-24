package org.bytedeco.inferrax.surgecore.engine;
import java.util.List;
import java.util.Map;
/** Transpiled from Rust `vendor/surgecore/src/engine/async_spec.rs` struct Sim (full field-for-field transpilation). */
public final class Sim {
 /** Rust field type: `&'a Case`. */ public Case Case;
 /** Rust field type: `bool`. */ public boolean Async;
 /** Rust field type: `EngineCore`. */ public EngineCore Core;
 /** Rust field type: `HashMap<Handle, usize>`. */ public java.util.Map<Long, Long> Idx;
 /** Rust field type: `Vec<Dev>`. */ public Dev[] Dev;
 /** Rust field type: `HashMap<usize, usize>`. */ public java.util.Map<Long, Long> Inflight;
 /** Rust field type: `HashMap<u32, Vec<Option<(i64, i32)>>>`. */ public java.util.Map<Integer, java.util.List<org.bytedeco.inferrax.Pair<Long,Integer>>> Store;
 /** Rust field type: `Outcome`. */ public java.util.Map<Long, org.bytedeco.inferrax.Triple<java.util.List<Integer>, Byte, Integer>> Out;
 /** Rust field type: `Stats`. */ public Stats Stats;
 public Sim(){}
 public Sim(Case p0, boolean p1, EngineCore p2, java.util.Map<Long, Long> p3, Dev[] p4, java.util.Map<Long, Long> p5, java.util.Map<Integer, java.util.List<org.bytedeco.inferrax.Pair<Long,Integer>>> p6, java.util.Map<Long, org.bytedeco.inferrax.Triple<java.util.List<Integer>, Byte, Integer>> p7, Stats p8){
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
 public Case GetCase(){return Case;} public void SetCase(Case v){this.Case=v;}
 public boolean GetAsync(){return Async;} public void SetAsync(boolean v){this.Async=v;}
 public EngineCore GetCore(){return Core;} public void SetCore(EngineCore v){this.Core=v;}
 public java.util.Map<Long, Long> GetIdx(){return Idx;} public void SetIdx(java.util.Map<Long, Long> v){this.Idx=v;}
 public Dev[] GetDev(){return Dev;} public void SetDev(Dev[] v){this.Dev=v;}
 public java.util.Map<Long, Long> GetInflight(){return Inflight;} public void SetInflight(java.util.Map<Long, Long> v){this.Inflight=v;}
 public java.util.Map<Integer, java.util.List<org.bytedeco.inferrax.Pair<Long,Integer>>> GetStore(){return Store;} public void SetStore(java.util.Map<Integer, java.util.List<org.bytedeco.inferrax.Pair<Long,Integer>>> v){this.Store=v;}
 public java.util.Map<Long, org.bytedeco.inferrax.Triple<java.util.List<Integer>, Byte, Integer>> GetOut(){return Out;} public void SetOut(java.util.Map<Long, org.bytedeco.inferrax.Triple<java.util.List<Integer>, Byte, Integer>> v){this.Out=v;}
 public Stats GetStats(){return Stats;} public void SetStats(Stats v){this.Stats=v;}
}
