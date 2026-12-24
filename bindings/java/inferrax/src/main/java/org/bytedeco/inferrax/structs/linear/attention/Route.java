package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct Route (full field-for-field transpilation). */
public final class Route {
 /** Rust field type: `SmallStates<'a>`. */ public Object States;
 /** Rust field type: `RouteBinding<'a>`. */ public Object Binding;
 /** Rust field type: `Option<(&'a [String; 3], ResidentExperts<'a>)>`. */ public Object Cache;
 /** Rust field type: `Option<Vec<f32>>`. */ public float[] Capture;
 /** Rust field type: `Option<PleRoute<'a>>`. */ public Object Ple;
 public Route(){}
 public Route(Object p0, Object p1, Object p2, float[] p3, Object p4){
  this.States=p0;
  this.Binding=p1;
  this.Cache=p2;
  this.Capture=p3;
  this.Ple=p4;
 }
 public Object GetStates(){return States;} public void SetStates(Object v){this.States=v;}
 public Object GetBinding(){return Binding;} public void SetBinding(Object v){this.Binding=v;}
 public Object GetCache(){return Cache;} public void SetCache(Object v){this.Cache=v;}
 public float[] GetCapture(){return Capture;} public void SetCapture(float[] v){this.Capture=v;}
 public Object GetPle(){return Ple;} public void SetPle(Object v){this.Ple=v;}
}
