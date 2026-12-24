package org.bytedeco.inferrax.experts;
import java.util.List;
import java.util.Map;
import org.bytedeco.inferrax.checkpoint.Entry;
import org.bytedeco.inferrax.surgecore.engine.sched.Queue;
import org.bytedeco.inferrax.linear.Slab;
/** Transpiled from Rust `src/experts.rs` struct ExpertCache (full field-for-field transpilation). */
public final class ExpertCache {
 /** Rust field type: `u64`. */ public long Id;
 /** Rust field type: `HashMap<String, u64>`. */ public java.util.Map<String, Long> KeyGenerations;
 /** Rust field type: `HashMap<String, HashMap<usize, usize>>`. */ public java.util.Map<String, java.util.Map<Long, Long>> Index;
 /** Rust field type: `HashMap<String, Box<[(u64, u32); MAX_RESIDENT_EXPERTS]>>`. */ public java.util.Map<String, Object[]> ReadyAddrs;
 /** Rust field type: `HashMap<String, Box<[u32; MAX_RESIDENT_EXPERTS]>>`. */ public java.util.Map<String, int[]> ReadySlots;
 /** Rust field type: `Vec<Option<Entry>>`. */ public Entry[] Entries;
 /** Rust field type: `Vec<LruNode>`. */ public LruNode[] Lru;
 /** Rust field type: `Vec<usize>`. */ public long[] Free;
 /** Rust field type: `[Queue; 2]`. */ public Queue[] Queues;
 /** Rust field type: `usize`. */ public long Budget;
 /** Rust field type: `usize`. */ public long Reserved;
 /** Rust field type: `usize`. */ public long FileCount;
 /** Rust field type: `Option<mpsc::SyncSender<Job>>`. */ public java.util.concurrent.BlockingQueue<Job> Sender;
 /** Rust field type: `Vec<JoinHandle<()>>`. */ public Thread[] Workers;
 /** Rust field type: `Arc<Shared>`. */ public Shared Shared;
 /** Rust field type: `ExpertStats`. */ public ExpertStats Counters;
 /** Rust field type: `usize`. */ public long ResumeAtHit;
 /** Rust field type: `usize`. */ public long SlabBytes;
 /** Rust field type: `Vec<Arc<Slab>>`. */ public Slab[] Slabs;
 /** Rust field type: `Vec<*mut c_void>`. */ public long[] SlabHandles;
 /** Rust field type: `Vec<usize>`. */ public long[] SlabCursors;
 /** Rust field type: `Vec<usize>`. */ public long[] SlabLive;
 /** Rust field type: `HashMap<usize, Vec<(usize, usize)>>`. */ public java.util.Map<Long, Object[]> FreeSlices;
 /** Rust field type: `FreeSlabSlices`. */ public java.util.List<long[]> FreeReturn;
 /** Rust field type: `bool`. */ public boolean HasUnslabbed;
 public ExpertCache(){}
 public ExpertCache(long p0, java.util.Map<String, Long> p1, java.util.Map<String, java.util.Map<Long, Long>> p2, java.util.Map<String, Object[]> p3, java.util.Map<String, int[]> p4, Entry[] p5, LruNode[] p6, long[] p7, Queue[] p8, long p9, long p10, long p11, java.util.concurrent.BlockingQueue<Job> p12, Thread[] p13, Shared p14, ExpertStats p15, long p16, long p17, Slab[] p18, long[] p19, long[] p20, long[] p21, java.util.Map<Long, Object[]> p22, java.util.List<long[]> p23, boolean p24){
  this.Id=p0;
  this.KeyGenerations=p1;
  this.Index=p2;
  this.ReadyAddrs=p3;
  this.ReadySlots=p4;
  this.Entries=p5;
  this.Lru=p6;
  this.Free=p7;
  this.Queues=p8;
  this.Budget=p9;
  this.Reserved=p10;
  this.FileCount=p11;
  this.Sender=p12;
  this.Workers=p13;
  this.Shared=p14;
  this.Counters=p15;
  this.ResumeAtHit=p16;
  this.SlabBytes=p17;
  this.Slabs=p18;
  this.SlabHandles=p19;
  this.SlabCursors=p20;
  this.SlabLive=p21;
  this.FreeSlices=p22;
  this.FreeReturn=p23;
  this.HasUnslabbed=p24;
 }
 public long GetId(){return Id;} public void SetId(long v){this.Id=v;}
 public java.util.Map<String, Long> GetKeyGenerations(){return KeyGenerations;} public void SetKeyGenerations(java.util.Map<String, Long> v){this.KeyGenerations=v;}
 public java.util.Map<String, java.util.Map<Long, Long>> GetIndex(){return Index;} public void SetIndex(java.util.Map<String, java.util.Map<Long, Long>> v){this.Index=v;}
 public java.util.Map<String, Object[]> GetReadyAddrs(){return ReadyAddrs;} public void SetReadyAddrs(java.util.Map<String, Object[]> v){this.ReadyAddrs=v;}
 public java.util.Map<String, int[]> GetReadySlots(){return ReadySlots;} public void SetReadySlots(java.util.Map<String, int[]> v){this.ReadySlots=v;}
 public Entry[] GetEntries(){return Entries;} public void SetEntries(Entry[] v){this.Entries=v;}
 public LruNode[] GetLru(){return Lru;} public void SetLru(LruNode[] v){this.Lru=v;}
 public long[] GetFree(){return Free;} public void SetFree(long[] v){this.Free=v;}
 public Queue[] GetQueues(){return Queues;} public void SetQueues(Queue[] v){this.Queues=v;}
 public long GetBudget(){return Budget;} public void SetBudget(long v){this.Budget=v;}
 public long GetReserved(){return Reserved;} public void SetReserved(long v){this.Reserved=v;}
 public long GetFileCount(){return FileCount;} public void SetFileCount(long v){this.FileCount=v;}
 public java.util.concurrent.BlockingQueue<Job> GetSender(){return Sender;} public void SetSender(java.util.concurrent.BlockingQueue<Job> v){this.Sender=v;}
 public Thread[] GetWorkers(){return Workers;} public void SetWorkers(Thread[] v){this.Workers=v;}
 public Shared GetShared(){return Shared;} public void SetShared(Shared v){this.Shared=v;}
 public ExpertStats GetCounters(){return Counters;} public void SetCounters(ExpertStats v){this.Counters=v;}
 public long GetResumeAtHit(){return ResumeAtHit;} public void SetResumeAtHit(long v){this.ResumeAtHit=v;}
 public long GetSlabBytes(){return SlabBytes;} public void SetSlabBytes(long v){this.SlabBytes=v;}
 public Slab[] GetSlabs(){return Slabs;} public void SetSlabs(Slab[] v){this.Slabs=v;}
 public long[] GetSlabHandles(){return SlabHandles;} public void SetSlabHandles(long[] v){this.SlabHandles=v;}
 public long[] GetSlabCursors(){return SlabCursors;} public void SetSlabCursors(long[] v){this.SlabCursors=v;}
 public long[] GetSlabLive(){return SlabLive;} public void SetSlabLive(long[] v){this.SlabLive=v;}
 public java.util.Map<Long, Object[]> GetFreeSlices(){return FreeSlices;} public void SetFreeSlices(java.util.Map<Long, Object[]> v){this.FreeSlices=v;}
 public java.util.List<long[]> GetFreeReturn(){return FreeReturn;} public void SetFreeReturn(java.util.List<long[]> v){this.FreeReturn=v;}
 public boolean GetHasUnslabbed(){return HasUnslabbed;} public void SetHasUnslabbed(boolean v){this.HasUnslabbed=v;}
}
