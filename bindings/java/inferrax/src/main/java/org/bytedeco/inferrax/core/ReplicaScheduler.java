package org.bytedeco.inferrax.core;
import java.util.List;
import java.util.Map;
import org.bytedeco.inferrax.dflash2.DFlash2;
import org.bytedeco.inferrax.scheduler.Event;
import org.bytedeco.inferrax.surgecore.engine.Plan;
import org.bytedeco.inferrax.Scheduler;
import org.bytedeco.inferrax.core.IInferraxScheduler;
import org.json.*;
import java.util.*;
public final class ReplicaScheduler extends org.bytedeco.inferrax.core.AbstractInferraxScheduler {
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
 public static ReplicaScheduler Stateless(){ return new ReplicaScheduler(1,List.of(),0,1,1,0); }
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
 public java.util.List<org.bytedeco.inferrax.core.IInferraxScheduler.Feed> Plan(){
  checkPoison();
  if(planRows==null){
   while(running.size()<maxSeq&&!waiting.isEmpty())running.add(waiting.pollFirst());
   int left=budget; planRows=new ArrayList<>();
   for(Seq seq:running){ int remain=Math.max(0,seq.tokens.size()-seq.fed); int take=Math.min(left,remain); List<Integer> chunk=new ArrayList<>(seq.tokens.subList(seq.fed,seq.fed+take)); left-=take; boolean emit=(seq.fed+take==seq.tokens.size()&&seq.emitted<seq.maxNew&&(take>0||seq.tokens.isEmpty())); Row r=new Row(); r.id=seq.id;r.chunk=chunk;r.emit=emit; planRows.add(r); }
  }
  List<org.bytedeco.inferrax.core.IInferraxScheduler.Feed> out=new ArrayList<>(); for(Row r:planRows){int[] a=r.chunk.stream().mapToInt(Integer::intValue).toArray(); out.add(new org.bytedeco.inferrax.core.IInferraxScheduler.Feed(r.id,a,r.emit));} return out;
 }
 public java.util.List<org.bytedeco.inferrax.core.IInferraxScheduler.Event> Commit(Map<String,Integer> next){
  checkPoison();
  if(planRows==null){ poisoned="commit without plan"; throw new IllegalStateException(poisoned); }
  List<Row> rows=planRows; planRows=null;
  try{
   List<org.bytedeco.inferrax.core.IInferraxScheduler.Event> events=new ArrayList<>();
   for(String p:pending){ JSONObject o=new JSONObject(p); events.add(ev(o)); } pending.clear();
   for(Row row:rows){
    int pos=-1; for(int i=0;i<running.size();i++)if(running.get(i).id.equals(row.id))pos=i;
    if(pos<0)throw new IllegalStateException("planned sequence disappeared");
    Seq seq=running.get(pos); seq.fed+=row.chunk.size();
    if(row.emit){
     Integer nt=next.get(row.id); if(nt==null)throw new IllegalStateException("missing next token for "+row.id);
     seq.emitted++; boolean fin=stopSet.contains(nt)||seq.emitted>=seq.maxNew;
     events.add(new org.bytedeco.inferrax.core.IInferraxScheduler.Event(seq.id,nt,fin,null));
     if(fin){ cacheInsert(new ArrayList<>(seq.tokens.subList(0,Math.min(seq.fed,seq.tokens.size())))); running.remove(pos); continue; }
     else seq.tokens.add(nt);
    }
   }
   return events;
  }catch(RuntimeException e){ if(poisoned.isEmpty())poisoned=e.getMessage(); planRows=null; throw e; }
 }
 private static org.bytedeco.inferrax.core.IInferraxScheduler.Event ev(JSONObject o){ Integer tok=o.isNull("token")?null:o.optInt("token"); String err=o.isNull("error")?null:o.optString("error"); return new org.bytedeco.inferrax.core.IInferraxScheduler.Event(o.getString("id"),tok,o.optBoolean("finished",false),err); }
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

 // scheduler.rs multimodal_lcp (keys flattened [start,nTokens,hash])
 public int MultimodalLcp(int[] ta,long[] ka,int[] tb,long[] kb){
  if(ka.length%3!=0||kb.length%3!=0) throw new IllegalArgumentException("invalid image span keys");
  int lcp=0; while(lcp<Math.min(ta.length,tb.length)&&ta[lcp]==tb[lcp]) lcp++;
  java.util.List<long[]> ak=new java.util.ArrayList<>(),bk=new java.util.ArrayList<>();
  for(int i=0;i+2<ka.length;i+=3) if(ka[i]<lcp) ak.add(new long[]{ka[i],ka[i+1],ka[i+2]});
  for(int i=0;i+2<kb.length;i+=3) if(kb[i]<lcp) bk.add(new long[]{kb[i],kb[i+1],kb[i+2]});
  if(ak.isEmpty()&&bk.isEmpty()) return lcp;
  int ia=0,ib=0;
  while(true){
   long[] a=ia<ak.size()?ak.get(ia++):null; long[] b=ib<bk.size()?bk.get(ib++):null;
   if(a!=null&&b!=null){ if(!java.util.Arrays.equals(a,b)){ lcp=(int)Math.min(lcp,Math.min(a[0],b[0])); break; } if(a[0]+a[1]>lcp){ lcp=(int)a[0]; break; } }
   else if(a!=null){ lcp=(int)Math.min(lcp,a[0]); break; }
   else if(b!=null){ lcp=(int)Math.min(lcp,b[0]); break; }
   else break;
  }
  return lcp;
 }
 public long[] TrimSnapshots(long[] posIn,long maxKeep){
  java.util.List<Long> v=new java.util.ArrayList<>(); for(long x:posIn)v.add(x);
  if(maxKeep<=0) return new long[0];
  if(v.size()<=maxKeep){ long[] o=new long[v.size()]; for(int i=0;i<o.length;i++)o[i]=v.get(i); return o; }
  if(maxKeep==1) return new long[]{v.get(v.size()-1)};
  long first=v.remove(0); long keepTail=maxKeep-1; int dropN=(int)Math.max(0,v.size()-keepTail);
  for(int i=0;i<dropN;i++) v.remove(0);
  v.add(0,first);
  long[] o=new long[v.size()]; for(int i=0;i<o.length;i++)o[i]=v.get(i); return o;
 }
 public long[] SelectPrefillCheckpoints(long[] rawIn,long cachedLen,long promptLen){
  if(promptLen<=cachedLen+2) return new long[0];
  long minGap=promptLen-cachedLen>=1024?256:1;
  java.util.TreeSet<Long> semSet=new java.util.TreeSet<>(); for(long cp:rawIn) if(cp>cachedLen&&cp<promptLen) semSet.add(cp);
  java.util.List<Long> cands=new java.util.ArrayList<>(semSet);
  Long firstSem=cands.isEmpty()?null:cands.get(0);
  Long lastSem=null; if(!cands.isEmpty()&&promptLen-cands.get(cands.size()-1)>=4) lastSem=cands.get(cands.size()-1);
  long periodicStart=firstSem!=null?firstSem:cachedLen;
  if(promptLen-periodicStart>=8192){
   long pp=((periodicStart/4096)+1)*4096;
   while(pp+1024<promptLen){ boolean near=false; for(long c:cands) if(Math.abs(c-pp)<1024)near=true; if(!near)cands.add(pp); pp+=4096; }
  }
  java.util.Collections.sort(cands); cands=new java.util.ArrayList<>(new java.util.TreeSet<>(cands));
  if(cands.isEmpty()) return new long[0];
  java.util.List<Long> spaced=new java.util.ArrayList<>();
  for(long cp:cands){
   boolean anchor=(firstSem!=null&&cp==firstSem)||(lastSem!=null&&cp==lastSem);
   if(!anchor&&promptLen-cachedLen>=1024){ if(cp-cachedLen<minGap||promptLen-cp<minGap) continue; }
   if(spaced.isEmpty()||anchor||cp-spaced.get(spaced.size()-1)>=minGap) spaced.add(cp);
  }
  java.util.List<Long> outv;
  if(spaced.size()>5){
   long first=firstSem!=null?firstSem:spaced.get(0); long mid=spaced.get(spaced.size()/2);
   java.util.List<Long> tail=spaced.subList(spaced.size()-3,spaced.size());
   outv=new java.util.ArrayList<>(); outv.add(first);
   if(mid>first&&mid<tail.get(0)) outv.add(mid);
   for(long t:tail) if(t>outv.get(outv.size()-1)) outv.add(t);
  } else outv=spaced;
  long[] o=new long[outv.size()]; for(int i=0;i<o.length;i++)o[i]=outv.get(i); return o;
 }
 public void ValidateOptions(long maxSeq,long tokenBudget,long lookahead,boolean hasDflash,long maxDrafts){
  if(maxSeq==0||maxSeq>=Integer.MAX_VALUE) throw new IllegalArgumentException("max_sequences must be between 1 and i32::MAX - 1");
  if(tokenBudget==0||tokenBudget>Integer.MAX_VALUE) throw new IllegalArgumentException("token_budget must be between 1 and i32::MAX");
  if(hasDflash&&(lookahead==0||lookahead>maxDrafts)) throw new IllegalArgumentException("DFlash2 max_drafts must be between 1 and "+maxDrafts);
 }
 public int[] LookaheadCounters(int[] idsIn,int[] digits,long cap){
  if(digits==null||digits.length!=10) throw new IllegalArgumentException("invalid digit ids");
  if(cap<0) throw new IllegalArgumentException("invalid lookahead cap");
  java.util.List<Integer> ids=new java.util.ArrayList<>(); for(int v:idsIn)ids.add(v);
  java.util.function.IntPredicate isDigit=t->{for(int d:digits)if(d==t)return true;return false;};
  int end=-1; for(int i=0;i<Math.min(33,ids.size());i++){ if(isDigit.test(ids.get(ids.size()-1-i))){end=i;break;} }
  if(end<0||end==0) return null;
  java.util.List<Integer> sep=new java.util.ArrayList<>(ids.subList(ids.size()-end,ids.size()));
  long[] values=new long[3];
  java.util.List<Integer> cur=new java.util.ArrayList<>(ids);
  for(int vi=0;vi<3;vi++){
   if(cur.size()<sep.size()||!cur.subList(cur.size()-sep.size(),cur.size()).equals(sep)) return null;
   cur=new java.util.ArrayList<>(cur.subList(0,cur.size()-sep.size()));
   int len=0; for(int i=cur.size()-1;i>=0&&len<20;i--){ if(isDigit.test(cur.get(i)))len++;else break; }
   if(!(len>=1&&len<=19)) return null;
   java.util.List<Integer> field=cur.subList(cur.size()-len,cur.size());
   if(len>1&&field.get(0)==digits[0]) return null;
   long val=0;
   for(int id:field){ int dig=-1; for(int d=0;d<10;d++)if(digits[d]==id)dig=d; if(dig<0)return null; try{val=Math.addExact(Math.multiplyExact(val,10L),(long)dig);}catch(ArithmeticException e){return null;} }
   values[vi]=val;
   cur=new java.util.ArrayList<>(cur.subList(0,cur.size()-len));
  }
  long last=values[0],middle=values[1],first=values[2]; long step=last-middle;
  if(step!=middle-first||step==0) return null;
  java.util.List<Integer> outv=new java.util.ArrayList<>();
  while(outv.size()<cap){
   long next; try{next=Math.addExact(last,step);}catch(ArithmeticException e){break;}
   if(next<0)break;
   String fs=Long.toString(next);
   java.util.List<Integer> chain=new java.util.ArrayList<>(); for(int i=0;i<fs.length();i++)chain.add(digits[fs.charAt(i)-'0']); chain.addAll(sep);
   int take=(int)Math.min(cap-outv.size(),chain.size()); outv.addAll(chain.subList(0,take)); last=next;
  }
  int[] o=new int[outv.size()]; for(int i=0;i<o.length;i++)o[i]=outv.get(i); return o;
 }
 @Override public void Close(){waiting.clear();running.clear();} public void close(){Close();}
}
