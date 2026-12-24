package org.bytedeco.inferrax.structs.qwen.resident;
/** Transpiled from Rust `src/qwen/resident.rs` struct Block (full field-for-field transpilation). */
public final class Block {
 /** Rust field type: `Rc<BlockTemplate>`. */ public Object Tpl;
 /** Rust field type: `State`. */ public Object State;
 public Block(){}
 public Block(Object p0, Object p1){
  this.Tpl=p0;
  this.State=p1;
 }
 public Object GetTpl(){return Tpl;} public void SetTpl(Object v){this.Tpl=v;}
 public Object GetState(){return State;} public void SetState(Object v){this.State=v;}
}
