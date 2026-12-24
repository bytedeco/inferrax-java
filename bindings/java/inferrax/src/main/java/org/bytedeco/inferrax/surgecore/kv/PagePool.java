package org.bytedeco.inferrax.surgecore.kv;
import java.math.BigInteger;
import java.util.Map;
import org.bytedeco.inferrax.Pair;
/** Transpiled from Rust `vendor/surgecore/src/kv/pool.rs` struct PagePool (full field-for-field transpilation). */
public final class PagePool {
 /** Rust field type: `usize`. */ public long NumPages;
 /** Rust field type: `bool`. */ public boolean Caching;
 /** Rust field type: `Vec<u32>`. */ public int[] RefCnt;
 /** Rust field type: `Vec<Option<(PageKey, u32)>>`. */ public Pair<java.math.BigInteger, Integer>[] Key;
 /** Rust field type: `Vec<u32>`. */ public int[] Prev;
 /** Rust field type: `Vec<u32>`. */ public int[] Next;
 /** Rust field type: `usize`. */ public long NumFree;
 /** Rust field type: `HashMap<(PageKey, u32), Vec<u32>>`. */ public java.util.Map<Pair<java.math.BigInteger, Integer>, int[]> Map;
 public PagePool(){}
 public PagePool(long p0, boolean p1, int[] p2, Pair<java.math.BigInteger, Integer>[] p3, int[] p4, int[] p5, long p6, java.util.Map<Pair<java.math.BigInteger, Integer>, int[]> p7){
  this.NumPages=p0;
  this.Caching=p1;
  this.RefCnt=p2;
  this.Key=p3;
  this.Prev=p4;
  this.Next=p5;
  this.NumFree=p6;
  this.Map=p7;
 }
 public long GetNumPages(){return NumPages;} public void SetNumPages(long v){this.NumPages=v;}
 public boolean GetCaching(){return Caching;} public void SetCaching(boolean v){this.Caching=v;}
 public int[] GetRefCnt(){return RefCnt;} public void SetRefCnt(int[] v){this.RefCnt=v;}
 public Pair<java.math.BigInteger, Integer>[] GetKey(){return Key;} public void SetKey(Pair<java.math.BigInteger, Integer>[] v){this.Key=v;}
 public int[] GetPrev(){return Prev;} public void SetPrev(int[] v){this.Prev=v;}
 public int[] GetNext(){return Next;} public void SetNext(int[] v){this.Next=v;}
 public long GetNumFree(){return NumFree;} public void SetNumFree(long v){this.NumFree=v;}
 public java.util.Map<Pair<java.math.BigInteger, Integer>, int[]> GetMap(){return Map;} public void SetMap(java.util.Map<Pair<java.math.BigInteger, Integer>, int[]> v){this.Map=v;}
}
