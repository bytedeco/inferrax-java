package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import java.util.*;
public final class ReplicaExperts extends AbstractInferraxExperts {
 public SlruHandle NewSlru(long budget){return new Slru(budget);}
 static final class E{long bytes;int segment;boolean delivered;}
 static final class Slru implements SlruHandle{
  final long budget; HashMap<Long,E> entries=new HashMap<>(); ArrayDeque<Long> q0=new ArrayDeque<>(),q1=new ArrayDeque<>();
  long hits,misses,evictions;
  Slru(long b){budget=Math.max(0,b);}
  long qb(ArrayDeque<Long> q){long s=0;for(long id:q){E e=entries.get(id);if(e!=null)s+=e.bytes;}return s;}
  void unlink(long id){E e=entries.get(id);if(e==null)return;(e.segment==1?q1:q0).remove(id);}
  void append(long id){E e=entries.get(id);if(e==null)return;(e.segment==1?q1:q0).addLast(id);}
  public void Insert(long id,long bytes){
   if(bytes<=0||bytes>budget){misses++;return;}
   if(entries.containsKey(id))return;
   misses++;
   while(qb(q0)+qb(q1)+bytes>budget){
    Long v=!q0.isEmpty()?q0.pollFirst():q1.pollFirst();
    if(v==null)break; entries.remove(v); evictions++;}
   if(qb(q0)+qb(q1)+bytes>budget)return;
   E e=new E();e.bytes=bytes;entries.put(id,e);append(id);}
  public void Touch(long id){
   E e=entries.get(id);if(e==null)return;
   if(e.delivered&&e.segment==1){hits++;unlink(id);append(id);return;}
   unlink(id);
   if(e.delivered){hits++;e.segment=1;}
   e.delivered=true;append(id);
   long target=budget-budget/4;
   while(qb(q1)>target&&q1.size()>1){Long d=q1.pollFirst();if(d==null)break;E de=entries.get(d);if(de!=null)de.segment=0;append(d);}}
  public void TouchScan(long id){
   E e=entries.get(id);if(e==null)return;
   if(e.delivered)hits++;
   if(e.segment==1){e.delivered=true;unlink(id);append(id);return;}
   long target=budget-budget/4,bytes=e.bytes;
   unlink(id);e.delivered=true;if(qb(q1)+bytes<=target)e.segment=1;append(id);}
  public boolean Contains(long id){return entries.containsKey(id);}
  public String StatsJson(){return "{\"hits\":"+hits+",\"misses\":"+misses+",\"evictions\":"+evictions+",\"resident_bytes\":"+(qb(q0)+qb(q1))+",\"probation_bytes\":"+qb(q0)+",\"protected_bytes\":"+qb(q1)+",\"entries\":"+entries.size()+",\"max_resident_experts\":512}";}
  public void Close(){entries.clear();q0.clear();q1.clear();}
 }
}
