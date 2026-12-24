package org.bytedeco.inferrax.structs.lib;
/** Transpiled from Rust `src/lib.rs` struct MetalMoe (full field-for-field transpilation). */
public final class MetalMoe {
 /** Rust field type: `NonNull<c_void>`. */ public long Handle;
 /** Rust field type: `usize`. */ public long Width;
 public MetalMoe(){}
 public MetalMoe(long p0, long p1){
  this.Handle=p0;
  this.Width=p1;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public long GetWidth(){return Width;} public void SetWidth(long v){this.Width=v;}
}
