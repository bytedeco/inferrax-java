package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.lib.Shape;
import org.bytedeco.inferrax.surgecore.engine.Ids;
/** Transpiled from Rust `src/linear/attention.rs` struct CachedExperts (full field-for-field transpilation). */
public final class CachedExperts {
 /** Rust field type: `[u32; 6]`. */ public int[] Shape;
 /** Rust field type: `*const u64`. */ public long Addrs;
 /** Rust field type: `*mut c_void`. */ public long TableBuf;
 /** Rust field type: `*const *mut c_void`. */ public long Resources;
 /** Rust field type: `usize`. */ public long ResourceCount;
 /** Rust field type: `*mut u32`. */ public long Ids;
 /** Rust field type: `*mut f32`. */ public long Scores;
 /** Rust field type: `bool`. */ public boolean Selected;
 /** Rust field type: `bool`. */ public boolean Completed;
 public CachedExperts(){}
 public CachedExperts(int[] p0, long p1, long p2, long p3, long p4, long p5, long p6, boolean p7, boolean p8){
  this.Shape=p0;
  this.Addrs=p1;
  this.TableBuf=p2;
  this.Resources=p3;
  this.ResourceCount=p4;
  this.Ids=p5;
  this.Scores=p6;
  this.Selected=p7;
  this.Completed=p8;
 }
 public int[] GetShape(){return Shape;} public void SetShape(int[] v){this.Shape=v;}
 public long GetAddrs(){return Addrs;} public void SetAddrs(long v){this.Addrs=v;}
 public long GetTableBuf(){return TableBuf;} public void SetTableBuf(long v){this.TableBuf=v;}
 public long GetResources(){return Resources;} public void SetResources(long v){this.Resources=v;}
 public long GetResourceCount(){return ResourceCount;} public void SetResourceCount(long v){this.ResourceCount=v;}
 public long GetIds(){return Ids;} public void SetIds(long v){this.Ids=v;}
 public long GetScores(){return Scores;} public void SetScores(long v){this.Scores=v;}
 public boolean GetSelected(){return Selected;} public void SetSelected(boolean v){this.Selected=v;}
 public boolean GetCompleted(){return Completed;} public void SetCompleted(boolean v){this.Completed=v;}
}
