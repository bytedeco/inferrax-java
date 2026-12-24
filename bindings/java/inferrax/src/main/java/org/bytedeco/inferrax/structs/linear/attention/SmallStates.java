package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` struct SmallStates (full field-for-field transpilation). */
public final class SmallStates {
 /** Rust field type: `[Option<&'a mut State>; 8]`. */ public Object[] Items;
 /** Rust field type: `usize`. */ public long Len;
 public SmallStates(){}
 public SmallStates(Object[] p0, long p1){
  this.Items=p0;
  this.Len=p1;
 }
 public Object[] GetItems(){return Items;} public void SetItems(Object[] v){this.Items=v;}
 public long GetLen(){return Len;} public void SetLen(long v){this.Len=v;}
}
