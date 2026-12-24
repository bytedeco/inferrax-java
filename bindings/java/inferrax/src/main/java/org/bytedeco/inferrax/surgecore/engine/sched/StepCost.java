package org.bytedeco.inferrax.surgecore.engine.sched;
import org.bytedeco.inferrax.surgecore.engine.StepTimeTable;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/trim.rs` struct StepCost (full field-for-field transpilation). */
public final class StepCost {
 /** Rust field type: `StepTimeTable`. */ public StepTimeTable Table;
 public StepCost(){}
 public StepCost(StepTimeTable p0){
  this.Table=p0;
 }
 public StepTimeTable GetTable(){return Table;} public void SetTable(StepTimeTable v){this.Table=v;}
}
