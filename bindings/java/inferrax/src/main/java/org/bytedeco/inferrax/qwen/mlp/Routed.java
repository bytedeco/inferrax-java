package org.bytedeco.inferrax.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct Routed (full field-for-field transpilation). */
public final class Routed {
 /** Rust field type: `Routing`. */ public Routing Routing;
 /** Rust field type: `bool`. */ public boolean Stacked;
 /** Rust field type: `[String; 3]`. */ public String[] SwitchNames;
 /** Rust field type: `[String; 3]`. */ public String[] SharedNames;
 /** Rust field type: `std::cell::OnceCell<SharedMeta>`. */ public SharedMeta SharedMeta;
 /** Rust field type: `std::cell::RefCell<Option<AddrsCache>>`. */ public AddrsCache AddrsCache;
 public Routed(){}
 public Routed(Routing p0, boolean p1, String[] p2, String[] p3, SharedMeta p4, AddrsCache p5){
  this.Routing=p0;
  this.Stacked=p1;
  this.SwitchNames=p2;
  this.SharedNames=p3;
  this.SharedMeta=p4;
  this.AddrsCache=p5;
 }
 public Routing GetRouting(){return Routing;} public void SetRouting(Routing v){this.Routing=v;}
 public boolean GetStacked(){return Stacked;} public void SetStacked(boolean v){this.Stacked=v;}
 public String[] GetSwitchNames(){return SwitchNames;} public void SetSwitchNames(String[] v){this.SwitchNames=v;}
 public String[] GetSharedNames(){return SharedNames;} public void SetSharedNames(String[] v){this.SharedNames=v;}
 public SharedMeta GetSharedMeta(){return SharedMeta;} public void SetSharedMeta(SharedMeta v){this.SharedMeta=v;}
 public AddrsCache GetAddrsCache(){return AddrsCache;} public void SetAddrsCache(AddrsCache v){this.AddrsCache=v;}
}
