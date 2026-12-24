package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.decoder.State;
/** Transpiled from Rust `src/linear/attention.rs` struct SmallStates (full field-for-field transpilation). */
public final class SmallStates {
 /** Rust field type: `[Option<&'a mut State>; 8]`. */ public org.bytedeco.inferrax.linear.attention.State[] Items;
 /** Rust field type: `usize`. */ public long Len;
 public SmallStates(){}
 public SmallStates(org.bytedeco.inferrax.linear.attention.State[] p0, long p1){
  this.Items=p0;
  this.Len=p1;
 }
 public org.bytedeco.inferrax.linear.attention.State[] GetItems(){return Items;} public void SetItems(org.bytedeco.inferrax.linear.attention.State[] v){this.Items=v;}
 public long GetLen(){return Len;} public void SetLen(long v){this.Len=v;}
}
