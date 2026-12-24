package org.bytedeco.inferrax.structs.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct Routed (full field-for-field transpilation). */
public final class Routed {
 /** Rust field type: `Routing`. */ public Object Routing;
 /** Rust field type: `bool`. */ public boolean Stacked;
 /** Rust field type: `[String; 3]`. */ public String[] SwitchNames;
 /** Rust field type: `[String; 3]`. */ public String[] SharedNames;
 /** Rust field type: `std::cell::OnceCell<SharedMeta>`. */ public Object SharedMeta;
 /** Rust field type: `std::cell::RefCell<Option<AddrsCache>>`. */ public Object AddrsCache;
 public Routed(){}
 public Routed(Object p0, boolean p1, String[] p2, String[] p3, Object p4, Object p5){
  this.Routing=p0;
  this.Stacked=p1;
  this.SwitchNames=p2;
  this.SharedNames=p3;
  this.SharedMeta=p4;
  this.AddrsCache=p5;
 }
 public Object GetRouting(){return Routing;} public void SetRouting(Object v){this.Routing=v;}
 public boolean GetStacked(){return Stacked;} public void SetStacked(boolean v){this.Stacked=v;}
 public String[] GetSwitchNames(){return SwitchNames;} public void SetSwitchNames(String[] v){this.SwitchNames=v;}
 public String[] GetSharedNames(){return SharedNames;} public void SetSharedNames(String[] v){this.SharedNames=v;}
 public Object GetSharedMeta(){return SharedMeta;} public void SetSharedMeta(Object v){this.SharedMeta=v;}
 public Object GetAddrsCache(){return AddrsCache;} public void SetAddrsCache(Object v){this.AddrsCache=v;}
}
