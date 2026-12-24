package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.qwen4.Ple;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `src/linear/attention.rs` struct Route (full field-for-field transpilation). */
public final class Route {
 /** Rust field type: `SmallStates<'a>`. */ public SmallStates States;
 /** Rust field type: `RouteBinding<'a>`. */ public RouteBinding Binding;
 /** Rust field type: `Option<(&'a [String; 3], ResidentExperts<'a>)>`. */ public Pair<String[], ResidentExperts> Cache;
 /** Rust field type: `Option<Vec<f32>>`. */ public float[] Capture;
 /** Rust field type: `Option<PleRoute<'a>>`. */ public PleRoute Ple;
 public Route(){}
 public Route(SmallStates p0, RouteBinding p1, Pair<String[], ResidentExperts> p2, float[] p3, PleRoute p4){
  this.States=p0;
  this.Binding=p1;
  this.Cache=p2;
  this.Capture=p3;
  this.Ple=p4;
 }
 public SmallStates GetStates(){return States;} public void SetStates(SmallStates v){this.States=v;}
 public RouteBinding GetBinding(){return Binding;} public void SetBinding(RouteBinding v){this.Binding=v;}
 public Pair<String[], ResidentExperts> GetCache(){return Cache;} public void SetCache(Pair<String[], ResidentExperts> v){this.Cache=v;}
 public float[] GetCapture(){return Capture;} public void SetCapture(float[] v){this.Capture=v;}
 public PleRoute GetPle(){return Ple;} public void SetPle(PleRoute v){this.Ple=v;}
}
