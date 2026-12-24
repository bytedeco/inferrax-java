package org.bytedeco.inferrax.transpiled;
import org.json.*;
import java.util.*;
public final class TranspiledScheduler extends org.bytedeco.inferrax.api.AbstractInferraxScheduler {
 private long handle;
 private TranspiledScheduler(long h){handle=h;}
 public static String StopJson(List<Integer> stop){ JSONArray a=new JSONArray(); if(stop!=null) for(int t:stop)a.put(t); return a.toString(); }
 public static TranspiledScheduler Create(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int prefixCap){
   long h=NativeInferraxJNI.nbInferraxSchedulerNew(vocab,StopJson(stop),ctx,maxSeq,budget,prefixCap);
   if(h==0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return new TranspiledScheduler(h); }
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
 @Override public void Close(){ if(handle!=0){NativeInferraxJNI.nbInferraxSchedulerDelete(handle); handle=0;} }
 public void close(){Close();}
}
