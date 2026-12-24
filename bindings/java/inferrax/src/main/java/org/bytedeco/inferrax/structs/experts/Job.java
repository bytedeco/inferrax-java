package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` struct Job (full field-for-field transpilation). */
public final class Job {
 /** Rust field type: `Vec<(usize, Range<usize>)>`. */ public Object[] Ranges;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `Option<ExpertBuffer>`. */ public Object Storage;
 /** Rust field type: `usize`. */ public long LaneBytes;
 /** Rust field type: `mpsc::Sender<Loaded>`. */ public Object Result;
 public Job(){}
 public Job(Object[] p0, long p1, Object p2, long p3, Object p4){
  this.Ranges=p0;
  this.Bytes=p1;
  this.Storage=p2;
  this.LaneBytes=p3;
  this.Result=p4;
 }
 public Object[] GetRanges(){return Ranges;} public void SetRanges(Object[] v){this.Ranges=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public Object GetStorage(){return Storage;} public void SetStorage(Object v){this.Storage=v;}
 public long GetLaneBytes(){return LaneBytes;} public void SetLaneBytes(long v){this.LaneBytes=v;}
 public Object GetResult(){return Result;} public void SetResult(Object v){this.Result=v;}
}
