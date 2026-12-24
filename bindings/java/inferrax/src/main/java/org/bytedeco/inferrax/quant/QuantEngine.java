package org.bytedeco.inferrax.quant;
import org.bytedeco.inferrax.linear.Linear;
/** Transpiled from Rust `src/quant.rs` struct QuantEngine (full field-for-field transpilation). */
public final class QuantEngine {
 /** Rust field type: `Linear`. */ public Linear Linear;
 public QuantEngine(){}
 public QuantEngine(Linear p0){
  this.Linear=p0;
 }
 public Linear GetLinear(){return Linear;} public void SetLinear(Linear v){this.Linear=v;}
}
