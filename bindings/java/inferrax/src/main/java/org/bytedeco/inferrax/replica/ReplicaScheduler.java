package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.transpiled.TranspiledScheduler;
import org.bytedeco.inferrax.api.IInferraxScheduler;
import org.json.*;
import java.util.*;
public final class ReplicaScheduler extends org.bytedeco.inferrax.api.AbstractInferraxScheduler {
 private static final class Seq{String id;List<Integer> tokens;int promptLen,fed,emitted,maxNew; Seq(String i,List<Integer>t,int f,int m){id=i;tokens=new ArrayList<>(t);promptLen=t.size();fed=f;emitted=0;maxNew=Math.max(0,m);}}
 private static final class Row{String id;List<Integer> chunk;boolean emit;}
 private final int vocab,ctx,maxSeq,budget; private int cap;
 private final Set<Integer> stopSet; private final Deque<Seq> waiting=new ArrayDeque<>(); private final List<Seq> running=new ArrayList<>(); private final List<String> pending=new ArrayList<>(); private final Deque<List<Integer>> cache=new ArrayDeque<>();
 private long hits,misses,readTokens; private String poisoned=""; private List<Row> planRows; private int lastMissLcp=0,lastMissCachedLen=0;
 private ReplicaScheduler(int v,List<Integer> st,long ctx,int ms,int bud,int cap){vocab=v;stopSet=new HashSet<>(st);this.ctx=(int)Math.max(0,ctx);maxSeq=ms;budget=bud;this.cap=Math.max(0,cap);}
 public static ReplicaScheduler Create(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int cap){
  if(vocab<=0||maxSeq<=0||budget<=0) throw new IllegalArgumentException("max_sequences must be between 1 and i32::MAX - 1");
  List<Integer> f=new ArrayList<>(); if(stop!=null)for(int t:stop)if(t>=0&&t<vocab)f.add(t);
  return new ReplicaScheduler(vocab,f,ctx,maxSeq,budget,cap); }
 private void checkPoison(){ if(!poisoned.isEmpty()) throw new IllegalStateException("scheduler invalid after internal failure: "+poisoned); }
 private static int lcp(List<Integer>a,List<Integer>b){int n=Math.min(a.size(),b.size());int i=0;while(i<n&&a.get(i).equals(b.get(i)))i++;return i;}
 private void cacheInsert(List<Integer> toks){
  if(cap>0&&!toks.isEmpty()){ cache.removeIf(e->e.equals(toks)); while(cache.size()>=cap)cache.pollFirst(); if(cap>0)cache.addLast(new ArrayList<>(toks)); } }
 public int Submit(String id,int[] toksArr,int maxNew){
  checkPoison();
  for(Seq q:waiting)if(q.id.equals(id))throw new IllegalArgumentException("duplicate request id: "+id);
  for(Seq q:running)if(q.id.equals(id))throw new IllegalArgumentException("duplicate request id: "+id);
  for(String p:pending)if(p.contains("\"id\":"+JSONObject.quote(id)))throw new IllegalArgumentException("duplicate request id: "+id);
  List<Integer> tv=new ArrayList<>(); for(int t:toksArr){ if(t>=vocab)throw new IllegalArgumentException("token "+t+" outside vocabulary of size "+vocab); tv.add(t); }
  int cachedLen=0;
  if(cap>0&&!tv.isEmpty()&&maxNew>0){
   int bestIdx=-1,bestLen=-1; int idx=0;
   for(List<Integer> e:cache){ if(!e.isEmpty()){int l=lcp(tv,e); if(l==e.size()&&e.size()<tv.size()&&e.size()>bestLen){bestIdx=idx;bestLen=e.size();}} idx++; }
   if(bestIdx>=0){ List<Integer> ent=null; int k=0; for(List<Integer> e:cache){ if(k++==bestIdx){ent=e;break;} } if(ent!=null){cache.remove(ent);cachedLen=ent.size();hits++;readTokens+=ent.size();} }
   if(cachedLen==0)misses++;
  }
  lastMissLcp=0; lastMissCachedLen=0; if(cachedLen==0&&cap>0){ for(List<Integer> e:cache){ int l=lcp(tv,e); if(l>lastMissLcp||(l==lastMissLcp&&l>0&&e.size()>lastMissCachedLen)){lastMissLcp=l; lastMissCachedLen=e.size();} } }
  waiting.addLast(new Seq(id,tv,cachedLen,maxNew)); return cachedLen;
 }
 public long[] SubmitWithCache(String id,int[] toks,int maxNew){ int c=Submit(id,toks,maxNew); return new long[]{c,lastMissLcp,lastMissCachedLen}; }
 public java.util.List<org.bytedeco.inferrax.api.IInferraxScheduler.Feed> Plan(){
  checkPoison();
  if(planRows==null){
   while(running.size()<maxSeq&&!waiting.isEmpty())running.add(waiting.pollFirst());
   int left=budget; planRows=new ArrayList<>();
   for(Seq seq:running){ int remain=Math.max(0,seq.tokens.size()-seq.fed); int take=Math.min(left,remain); List<Integer> chunk=new ArrayList<>(seq.tokens.subList(seq.fed,seq.fed+take)); left-=take; boolean emit=(seq.fed+take==seq.tokens.size()&&seq.emitted<seq.maxNew&&(take>0||seq.tokens.isEmpty())); Row r=new Row(); r.id=seq.id;r.chunk=chunk;r.emit=emit; planRows.add(r); }
  }
  List<org.bytedeco.inferrax.api.IInferraxScheduler.Feed> out=new ArrayList<>(); for(Row r:planRows){int[] a=r.chunk.stream().mapToInt(Integer::intValue).toArray(); out.add(new org.bytedeco.inferrax.api.IInferraxScheduler.Feed(r.id,a,r.emit));} return out;
 }
 public java.util.List<org.bytedeco.inferrax.api.IInferraxScheduler.Event> Commit(Map<String,Integer> next){
  checkPoison();
  if(planRows==null){ poisoned="commit without plan"; throw new IllegalStateException(poisoned); }
  List<Row> rows=planRows; planRows=null;
  try{
   List<org.bytedeco.inferrax.api.IInferraxScheduler.Event> events=new ArrayList<>();
   for(String p:pending){ JSONObject o=new JSONObject(p); events.add(ev(o)); } pending.clear();
   for(Row row:rows){
    int pos=-1; for(int i=0;i<running.size();i++)if(running.get(i).id.equals(row.id))pos=i;
    if(pos<0)throw new IllegalStateException("planned sequence disappeared");
    Seq seq=running.get(pos); seq.fed+=row.chunk.size();
    if(row.emit){
     Integer nt=next.get(row.id); if(nt==null)throw new IllegalStateException("missing next token for "+row.id);
     seq.emitted++; boolean fin=stopSet.contains(nt)||seq.emitted>=seq.maxNew;
     events.add(new org.bytedeco.inferrax.api.IInferraxScheduler.Event(seq.id,nt,fin,null));
     if(fin){ cacheInsert(new ArrayList<>(seq.tokens.subList(0,Math.min(seq.fed,seq.tokens.size())))); running.remove(pos); continue; }
     else seq.tokens.add(nt);
    }
   }
   return events;
  }catch(RuntimeException e){ if(poisoned.isEmpty())poisoned=e.getMessage(); planRows=null; throw e; }
 }
 private static org.bytedeco.inferrax.api.IInferraxScheduler.Event ev(JSONObject o){ Integer tok=o.isNull("token")?null:o.optInt("token"); String err=o.isNull("error")?null:o.optString("error"); return new org.bytedeco.inferrax.api.IInferraxScheduler.Event(o.getString("id"),tok,o.optBoolean("finished",false),err); }
 public boolean Cancel(String id){
  checkPoison(); Seq found=null;
  for(Seq q:waiting)if(q.id.equals(id)){found=q;break;} if(found!=null)waiting.remove(found);
  if(found==null){ for(Seq q:running)if(q.id.equals(id)){found=q;break;} if(found!=null)running.remove(found); }
  if(found==null)throw new IllegalArgumentException("unknown request id: "+id);
  if(found.fed>0)cacheInsert(new ArrayList<>(found.tokens.subList(0,Math.min(found.fed,found.tokens.size()))));
  planRows=null; JSONObject o=new JSONObject(); o.put("id",id); o.put("token",JSONObject.NULL); o.put("finished",true); o.put("error","cancelled"); pending.add(o.toString()); return true;
 }
 public boolean IsEmpty(){return waiting.isEmpty()&&running.isEmpty()&&pending.isEmpty();}
 public String StatsJson(){ JSONObject o=new JSONObject(); o.put("capacity",cap);o.put("entries",cache.size());o.put("hits",hits);o.put("misses",misses);o.put("cached_tokens_read",readTokens);o.put("max_model_len",ctx);o.put("max_sequences",maxSeq); return o.toString(); }
  public void SetPrefixCapacity(int c){cap=Math.max(0,c); while(cache.size()>cap)cache.pollFirst();}
 public void ClearPrefix(){cache.clear();}
 @Override public void Close(){waiting.clear();running.clear();} public void close(){Close();}
}
