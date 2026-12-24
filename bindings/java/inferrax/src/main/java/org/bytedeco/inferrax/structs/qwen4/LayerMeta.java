package org.bytedeco.inferrax.structs.qwen4;
/** Transpiled from Rust `src/qwen4.rs` struct LayerMeta (full field-for-field transpilation). */
public final class LayerMeta {
 /** Rust field type: `[String; 8]`. */ public String[] RouteNames;
 /** Rust field type: `[Option<usize>; 8]`. */ public Long[] RouteIds;
 /** Rust field type: `[String; 2]`. */ public String[] NormNames;
 /** Rust field type: `[Option<usize>; 2]`. */ public Long[] NormIds;
 /** Rust field type: `std::cell::RefCell<Option<(u64, u64, Rc<CachedRouteBindings>)>>`. */ public Object CachedBinding;
 public LayerMeta(){}
 public LayerMeta(String[] p0, Long[] p1, String[] p2, Long[] p3, Object p4){
  this.RouteNames=p0;
  this.RouteIds=p1;
  this.NormNames=p2;
  this.NormIds=p3;
  this.CachedBinding=p4;
 }
 public String[] GetRouteNames(){return RouteNames;} public void SetRouteNames(String[] v){this.RouteNames=v;}
 public Long[] GetRouteIds(){return RouteIds;} public void SetRouteIds(Long[] v){this.RouteIds=v;}
 public String[] GetNormNames(){return NormNames;} public void SetNormNames(String[] v){this.NormNames=v;}
 public Long[] GetNormIds(){return NormIds;} public void SetNormIds(Long[] v){this.NormIds=v;}
 public Object GetCachedBinding(){return CachedBinding;} public void SetCachedBinding(Object v){this.CachedBinding=v;}
}
