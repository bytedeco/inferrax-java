package org.bytedeco.inferrax.surgecore.engine;
import java.util.Map;
/** Transpiled from Rust `vendor/surgecore/src/engine/golden.rs` struct Ids (full field-for-field transpilation). */
public final class Ids {
 /** Rust field type: `BTreeMap<Handle, i64>`. */ public Map<Long, Long> F0;
 public Ids(){}
 public Ids(Map<Long, Long> p0){
  this.F0=p0;
 }
 public Map<Long, Long> GetF0(){return F0;} public void SetF0(Map<Long, Long> v){this.F0=v;}
}
