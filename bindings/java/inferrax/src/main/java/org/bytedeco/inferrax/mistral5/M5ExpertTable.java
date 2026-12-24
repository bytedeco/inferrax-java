package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/mistral5.rs` struct M5ExpertTable (full field-for-field transpilation). */
public final class M5ExpertTable {
 /** Rust field type: `[String; 2]`. */ public String[] SwitchNames;
 /** Rust field type: `u32`. */ public int PlaneBytes;
 /** Rust field type: `u64`. */ public long CachedCid;
 /** Rust field type: `[u64; 2]`. */ public long[] CachedGen;
 /** Rust field type: `Packed`. */ public Packed TableBuf;
 public M5ExpertTable(){}
 public M5ExpertTable(String[] p0, int p1, long p2, long[] p3, Packed p4){
  this.SwitchNames=p0;
  this.PlaneBytes=p1;
  this.CachedCid=p2;
  this.CachedGen=p3;
  this.TableBuf=p4;
 }
 public String[] GetSwitchNames(){return SwitchNames;} public void SetSwitchNames(String[] v){this.SwitchNames=v;}
 public int GetPlaneBytes(){return PlaneBytes;} public void SetPlaneBytes(int v){this.PlaneBytes=v;}
 public long GetCachedCid(){return CachedCid;} public void SetCachedCid(long v){this.CachedCid=v;}
 public long[] GetCachedGen(){return CachedGen;} public void SetCachedGen(long[] v){this.CachedGen=v;}
 public Packed GetTableBuf(){return TableBuf;} public void SetTableBuf(Packed v){this.TableBuf=v;}
}
