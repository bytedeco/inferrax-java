package org.bytedeco.inferrax.linear;
import org.bytedeco.inferrax.linear.attention.RoutedScratch;
/** Transpiled from Rust `src/linear.rs` struct Linear (full field-for-field transpilation). */
public final class Linear {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `std::cell::RefCell<attention::RoutedScratch>`. */ public org.bytedeco.inferrax.linear.attention.RoutedScratch Scratch;
 public Linear(){}
 public Linear(long p0, org.bytedeco.inferrax.linear.attention.RoutedScratch p1){
  this.Handle=p0;
  this.Scratch=p1;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public org.bytedeco.inferrax.linear.attention.RoutedScratch GetScratch(){return Scratch;} public void SetScratch(org.bytedeco.inferrax.linear.attention.RoutedScratch v){this.Scratch=v;}
}
