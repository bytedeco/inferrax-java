package org.bytedeco.linear;
import org.bytedeco.linear.attention.RoutedScratch;
/** Transpiled from Rust `src/linear.rs` struct Linear (full field-for-field transpilation). */
public final class Linear {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `std::cell::RefCell<attention::RoutedScratch>`. */ public org.bytedeco.linear.attention.RoutedScratch Scratch;
 public Linear(){}
 public Linear(long p0, org.bytedeco.linear.attention.RoutedScratch p1){
  this.Handle=p0;
  this.Scratch=p1;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public org.bytedeco.linear.attention.RoutedScratch GetScratch(){return Scratch;} public void SetScratch(org.bytedeco.linear.attention.RoutedScratch v){this.Scratch=v;}
}
