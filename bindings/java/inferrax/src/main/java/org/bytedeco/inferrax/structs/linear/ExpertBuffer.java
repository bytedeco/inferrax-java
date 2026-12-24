package org.bytedeco.inferrax.structs.linear;
/** Transpiled from Rust `src/linear.rs` struct ExpertBuffer (full field-for-field transpilation). */
public final class ExpertBuffer {
 /** Rust field type: `Packed`. */ public Object Packed;
 /** Rust field type: `NonNull<u8>`. */ public Object Contents;
 /** Rust field type: `Option<(Arc<Slab>, usize, FreeSlabSlices)>`. */ public Object Slab;
 public ExpertBuffer(){}
 public ExpertBuffer(Object p0, Object p1, Object p2){
  this.Packed=p0;
  this.Contents=p1;
  this.Slab=p2;
 }
 public Object GetPacked(){return Packed;} public void SetPacked(Object v){this.Packed=v;}
 public Object GetContents(){return Contents;} public void SetContents(Object v){this.Contents=v;}
 public Object GetSlab(){return Slab;} public void SetSlab(Object v){this.Slab=v;}
}
