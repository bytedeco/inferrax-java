package org.bytedeco.inferrax.qwen.resident;
import org.bytedeco.inferrax.decoder.State;
/** Transpiled from Rust `src/qwen/resident.rs` struct Block (full field-for-field transpilation). */
public final class Block {
 /** Rust field type: `Rc<BlockTemplate>`. */ public BlockTemplate Tpl;
 /** Rust field type: `State`. */ public State State;
 public Block(){}
 public Block(BlockTemplate p0, State p1){
  this.Tpl=p0;
  this.State=p1;
 }
 public BlockTemplate GetTpl(){return Tpl;} public void SetTpl(BlockTemplate v){this.Tpl=v;}
 public State GetState(){return State;} public void SetState(State v){this.State=v;}
}
