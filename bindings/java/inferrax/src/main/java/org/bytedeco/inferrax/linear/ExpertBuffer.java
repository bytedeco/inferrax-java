package org.bytedeco.inferrax.linear;
import org.bytedeco.inferrax.Triple;
/** Transpiled from Rust `src/linear.rs` struct ExpertBuffer (full field-for-field transpilation). */
public final class ExpertBuffer {
 /** Rust field type: `Packed`. */ public Packed Packed;
 /** Rust field type: `NonNull<u8>`. */ public byte Contents;
 /** Rust field type: `Option<(Arc<Slab>, usize, FreeSlabSlices)>`. */ public Triple<Slab, Long, Object> Slab;
 public ExpertBuffer(){}
 public ExpertBuffer(Packed p0, byte p1, Triple<Slab, Long, Object> p2){
  this.Packed=p0;
  this.Contents=p1;
  this.Slab=p2;
 }
 public Packed GetPacked(){return Packed;} public void SetPacked(Packed v){this.Packed=v;}
 public byte GetContents(){return Contents;} public void SetContents(byte v){this.Contents=v;}
 public Triple<Slab, Long, Object> GetSlab(){return Slab;} public void SetSlab(Triple<Slab, Long, Object> v){this.Slab=v;}
}
