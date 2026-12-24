package org.bytedeco.inferrax.experts;
import org.bytedeco.inferrax.Range;
import org.bytedeco.inferrax.Pair;
import org.bytedeco.inferrax.linear.ExpertBuffer;
/** Transpiled from Rust `src/experts.rs` struct Job (full field-for-field transpilation). */
public final class Job {
 /** Rust field type: `Vec<(usize, Range<usize>)>`. */ public Pair<Long, Range>[] Ranges;
 /** Rust field type: `usize`. */ public long Bytes;
 /** Rust field type: `Option<ExpertBuffer>`. */ public ExpertBuffer Storage;
 /** Rust field type: `usize`. */ public long LaneBytes;
 /** Rust field type: `mpsc::Sender<Loaded>`. */ public java.util.concurrent.BlockingQueue<org.bytedeco.inferrax.experts.Payload> Result;
 public Job(){}
 public Job(Pair<Long, Range>[] p0, long p1, ExpertBuffer p2, long p3, java.util.concurrent.BlockingQueue<org.bytedeco.inferrax.experts.Payload> p4){
  this.Ranges=p0;
  this.Bytes=p1;
  this.Storage=p2;
  this.LaneBytes=p3;
  this.Result=p4;
 }
 public Pair<Long, Range>[] GetRanges(){return Ranges;} public void SetRanges(Pair<Long, Range>[] v){this.Ranges=v;}
 public long GetBytes(){return Bytes;} public void SetBytes(long v){this.Bytes=v;}
 public ExpertBuffer GetStorage(){return Storage;} public void SetStorage(ExpertBuffer v){this.Storage=v;}
 public long GetLaneBytes(){return LaneBytes;} public void SetLaneBytes(long v){this.LaneBytes=v;}
 public java.util.concurrent.BlockingQueue<org.bytedeco.inferrax.experts.Payload> GetResult(){return Result;} public void SetResult(java.util.concurrent.BlockingQueue<org.bytedeco.inferrax.experts.Payload> v){this.Result=v;}
}
