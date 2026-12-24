package org.bytedeco.inferrax.structs.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/record.rs` struct VarintReader (full field-for-field transpilation). */
public final class VarintReader {
 /** Rust field type: `&'a [u8]`. */ public Object Bytes;
 /** Rust field type: `usize`. */ public long Pos;
 public VarintReader(){}
 public VarintReader(Object p0, long p1){
  this.Bytes=p0;
  this.Pos=p1;
 }
 public Object GetBytes(){return Bytes;} public void SetBytes(Object v){this.Bytes=v;}
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
}
