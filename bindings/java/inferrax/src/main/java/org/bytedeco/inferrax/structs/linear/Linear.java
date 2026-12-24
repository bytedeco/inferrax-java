package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct Linear (full field-for-field transpilation). */
public final class Linear {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `std::cell::RefCell<attention::RoutedScratch>`. */ public Object Scratch;
 public Linear(){}
 public Linear(long p0, Object p1){
  this.Handle=p0;
  this.Scratch=p1;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public Object GetScratch(){return Scratch;} public void SetScratch(Object v){this.Scratch=v;}
}
