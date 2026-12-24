package org.bytedeco.inferrax.surgecore.engine.sched;
import org.bytedeco.inferrax.surgecore.kv.Kind;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/schedule.rs` struct Entry (full field-for-field transpilation). */
public final class Entry {
 /** Rust field type: `Handle`. */ public long Handle;
 /** Rust field type: `i64`. */ public long Scheduled;
 /** Rust field type: `i64`. */ public long Computed;
 /** Rust field type: `u8`. */ public int Kind;
 /** Rust field type: `GroupPages`. */ public int[][] Pages;
 /** Rust field type: `Vec<i32>`. */ public int[] Drafts;
 public Entry(){}
 public Entry(long p0, long p1, long p2, int p3, int[][] p4, int[] p5){
  this.Handle=p0;
  this.Scheduled=p1;
  this.Computed=p2;
  this.Kind=p3;
  this.Pages=p4;
  this.Drafts=p5;
 }
 public long GetHandle(){return Handle;} public void SetHandle(long v){this.Handle=v;}
 public long GetScheduled(){return Scheduled;} public void SetScheduled(long v){this.Scheduled=v;}
 public long GetComputed(){return Computed;} public void SetComputed(long v){this.Computed=v;}
 public int GetKind(){return Kind;} public void SetKind(int v){this.Kind=v;}
 public int[][] GetPages(){return Pages;} public void SetPages(int[][] v){this.Pages=v;}
 public int[] GetDrafts(){return Drafts;} public void SetDrafts(int[] v){this.Drafts=v;}
}
