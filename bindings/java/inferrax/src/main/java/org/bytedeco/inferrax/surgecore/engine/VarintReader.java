package org.bytedeco.inferrax.surgecore.engine;
/** Transpiled from Rust `vendor/surgecore/src/engine/record.rs` struct VarintReader (full field-for-field transpilation). */
public final class VarintReader {
 /** Rust field type: `&'a [u8]`. */ public byte[] Bytes;
 /** Rust field type: `usize`. */ public long Pos;
 public VarintReader(){}
 public VarintReader(byte[] p0, long p1){
  this.Bytes=p0;
  this.Pos=p1;
 }
 public byte[] GetBytes(){return Bytes;} public void SetBytes(byte[] v){this.Bytes=v;}
 public long GetPos(){return Pos;} public void SetPos(long v){this.Pos=v;}
}
