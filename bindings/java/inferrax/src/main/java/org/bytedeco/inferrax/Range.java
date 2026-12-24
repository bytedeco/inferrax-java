package org.bytedeco.inferrax;
/** Rust core::ops::Range<usize> as [start,end). */
public final class Range{
 public long Start; public long End;
 public Range(){}
 public Range(long s,long e){Start=s;End=e;}
 public long GetStart(){return Start;} public void SetStart(long v){Start=v;}
 public long GetEnd(){return End;} public void SetEnd(long v){End=v;}
 public boolean Contains(long v){return v>=Start&&v<End;}
 public long Len(){return End-Start;}
}
