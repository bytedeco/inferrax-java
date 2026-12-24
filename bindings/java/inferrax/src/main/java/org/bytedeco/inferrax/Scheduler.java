package org.bytedeco.inferrax;
import java.util.List;
import java.util.Map;
import org.bytedeco.inferrax.checkpoint.Entry;
import org.bytedeco.inferrax.scheduler.Event;
import org.bytedeco.inferrax.surgecore.engine.Plan;
import org.json.*;
import java.util.*;
public final class Scheduler extends org.bytedeco.inferrax.core.AbstractInferraxScheduler {
 private long handle;
 private Scheduler(long h){handle=h;}
 public static String StopJson(List<Integer> stop){ JSONArray a=new JSONArray(); if(stop!=null) for(int t:stop)a.put(t); return a.toString(); }
 public static Scheduler Create(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int prefixCap){
   long h=NativeInferraxJNI.nbInferraxSchedulerNew(vocab,StopJson(stop),ctx,maxSeq,budget,prefixCap);
   if(h==0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return new Scheduler(h); }
 private void check(){ if(handle==0) throw new IllegalStateException("closed"); }
 public int Submit(String id,int[] toks,int maxNew){
   check(); long r=NativeInferraxJNI.nbInferraxSchedulerSubmit(handle,id,toks,toks.length,maxNew);
   if(r<0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return (int)r; }
 public long[] SubmitWithCache(String id,int[] toks,int maxNew){ check(); long[] o=new long[3]; int rc=NativeInferraxJNI.nbInferraxSchedulerSubmitWithCache(handle,id,toks,toks.length,maxNew,o); if(rc<0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public List<Feed> Plan(){
   check(); String j=NativeInferraxJNI.nbInferraxSchedulerPlan(handle);
   JSONObject o=new JSONObject(j); if(o.has("error")) throw new IllegalStateException(o.optString("error"));
   List<Feed> out=new ArrayList<>(); JSONArray feeds=o.optJSONArray("feeds");
   if(feeds!=null) for(int i=0;i<feeds.length();i++){ JSONObject f=feeds.getJSONObject(i); JSONArray t=f.optJSONArray("tokens"); int[] a=new int[t==null?0:t.length()]; for(int k=0;k<a.length;k++)a[k]=t.getInt(k); out.add(new Feed(f.getString("id"),a,f.optBoolean("emit",false))); }
   return out; }
 public List<Event> Commit(Map<String,Integer> next){
   check(); JSONObject m=new JSONObject(); for(Map.Entry<String,Integer> e:next.entrySet()) m.put(e.getKey(),e.getValue());
   String j=NativeInferraxJNI.nbInferraxSchedulerCommit(handle,m.toString());
   JSONObject o=new JSONObject(j); if(o.has("error")) throw new IllegalStateException(o.optString("error"));
   List<Event> out=new ArrayList<>(); JSONArray ev=o.optJSONArray("events");
   if(ev!=null) for(int i=0;i<ev.length();i++){ JSONObject e=ev.getJSONObject(i); Integer tok=e.isNull("token")?null:e.optInt("token"); String err=e.isNull("error")?null:e.optString("error"); out.add(new Event(e.getString("id"),tok,e.optBoolean("finished",false),err)); }
   return out; }
 public boolean Cancel(String id){check(); int rc=NativeInferraxJNI.nbInferraxSchedulerCancel(handle,id); if(rc!=0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return true;}
 public boolean IsEmpty(){check(); return NativeInferraxJNI.nbInferraxSchedulerIsEmpty(handle)==1;}
 public String StatsJson(){check(); return NativeInferraxJNI.nbInferraxSchedulerStatsJson(handle);}
  public void SetPrefixCapacity(int c){check(); NativeInferraxJNI.nbInferraxSchedulerSetPrefixCapacity(handle,c);}
 public void ClearPrefix(){check(); NativeInferraxJNI.nbInferraxSchedulerClearPrefix(handle);}

 public int MultimodalLcp(int[] ta,long[] ka,int[] tb,long[] kb){
  check(); int r=NativeInferraxJNI.nbInferraxSchedulerMultimodalLcp(ta,ta.length,tb,tb.length,ka,ka.length,kb,kb.length);
  if(r<0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return r;
 }
 public long[] TrimSnapshots(long[] pos,long maxKeep){
  check(); long[] out=new long[Math.max(1,pos.length)]; int r=NativeInferraxJNI.nbInferraxSchedulerTrimSnapshots(pos,pos.length,maxKeep,out,out.length);
  if(r<0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return java.util.Arrays.copyOf(out,r);
 }
 public long[] SelectPrefillCheckpoints(long[] raw,long cachedLen,long promptLen){
  check(); long[] out=new long[Math.max(1,raw.length+16)]; int r=NativeInferraxJNI.nbInferraxSchedulerSelectCheckpoints(raw,raw.length,cachedLen,promptLen,out,out.length);
  if(r<0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return java.util.Arrays.copyOf(out,r);
 }
 public void ValidateOptions(long maxSeq,long tokenBudget,long lookahead,boolean hasDflash,long maxDrafts){
  check(); int r=NativeInferraxJNI.nbInferraxSchedulerValidateOptions(maxSeq,tokenBudget,lookahead,hasDflash?1:0,maxDrafts);
  if(r!=0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError());
 }
 public int[] LookaheadCounters(int[] ids,int[] digits,long cap){
  check(); int capInt=(int)Math.min(Integer.MAX_VALUE,Math.max(0,cap));
  int[] out=new int[Math.max(1,capInt)];
  int r=NativeInferraxJNI.nbInferraxLookaheadCounters(ids,ids.length,digits,cap,out,out.length);
  if(r==-2) return null;
  if(r<0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError());
  return java.util.Arrays.copyOf(out,r);
 }
 @Override public void Close(){ if(handle!=0){NativeInferraxJNI.nbInferraxSchedulerDelete(handle); handle=0;} }
 public void close(){Close();}
}
