package org.bytedeco.core;
import java.util.List;
import org.bytedeco.linear.Layout;
import org.bytedeco.QuantFormat;
import org.bytedeco.qwen4.Qwen4;
import org.bytedeco.qwen4.math.ShortConv;
public final class ReplicaCodecs {
 private ReplicaCodecs(){}
 public static float Bf16ToF32(int bits){ return Float.intBitsToFloat((bits&0xffff)<<16); }
 public static int F32ToBf16(float v){ int bits=Float.floatToRawIntBits(v); int lsb=(bits>>>16)&1; return ((bits+0x7fff+lsb)>>>16)&0xffff; }
 public static int F32ToF16(float v){
   int bits=Float.floatToRawIntBits(v); int sign=(bits>>>16)&0x8000; int exp=(bits>>>23)&0xff; int mant=bits&0x7fffff;
   if(exp==255) return sign|0x7c00|(mant!=0?0x0200:0);
   int e=exp-127+15;
   if(e>=31) return sign|0x7bff;
   if(e<=0){ if(e<-10) return sign; int m=(mant|0x800000)>>(1-e); int rounded=(m+0x1000+((m>>>13)&1))>>>13; return sign|rounded; }
   int rounded=mant+0x1000+((mant>>>13)&1);
   if(rounded>=0x800000){ int e2=e+1; if(e2>=31) return sign|0x7bff; return sign|((e2&0xffff)<<10); }
   return sign|((e&0xffff)<<10)|((rounded>>>13)&0xffff);
 }
 public static float F16ToF32(int bits){
   int sign=((bits&0x8000)<<16); int exp=(bits>>>10)&0x1f; int mant=bits&0x3ff;
   if(exp==0){ if(mant==0) return Float.intBitsToFloat(sign); float val=(float)((double)mant*Math.pow(2.0,-24)); return sign!=0?-val:val; }
   if(exp==31) return Float.intBitsToFloat(sign|0x7f800000|(mant<<13));
   return Float.intBitsToFloat(sign|(((exp-15+127)&0xffff)<<23)|(mant<<13));
 }
 public static int F32ToUe8m0Ceil(float scale){
   if(!(scale>0)||!Float.isFinite(scale)) return 1;
   int bits=Float.floatToRawIntBits(scale); int e=(bits>>>23)&0xff; if((bits&0x7fffff)!=0)e++;
   return Math.max(1,Math.min(254,e));
 }
 public static float Ue8m0ToF32(int e){ if(e==0) return 5.8774718e-39f; return Float.intBitsToFloat((e&0xff)<<23); }
 private static final float[] FP4={0f,0.5f,1f,1.5f,2f,3f,4f,6f,-0f,-0.5f,-1f,-1.5f,-2f,-3f,-4f,-6f};
 public static float Fp4E2m1ToF32(int c){return FP4[c&15];}
 public static int F32ToFp4E2m1(float x){
   int sign=x<0?8:0; float a=Math.abs(x); int mag;
   if(a<0.25f)mag=0; else if(a<=0.75f)mag=(a==0.25f?0:a==0.75f?2:1);
   else if(a<1.25f)mag=2; else if(a<=1.75f)mag=(a==1.25f?2:a==1.75f?4:3);
   else if(a<2.5f)mag=4; else if(a<=3.5f)mag=(a==2.5f?4:a==3.5f?6:5);
   else if(a<5f)mag=6; else mag=7; return sign|mag;
 }
 public static float Fp8E4m3ToF32(int code){
   int s=(code>>>7)&1; int e=(code>>>3)&15; int m=code&7;
   if(e==15&&m==7) return Float.NaN;
   float v = e==0 ? (m/8f)*(float)Math.pow(2,-6) : (1+m/8f)*(float)Math.pow(2,e-7);
   return s!=0?-v:v;
 }
 private static final float[] FP8POS=buildPos();
 private static float[] buildPos(){ float[] t=new float[127]; for(int i=0;i<127;i++){int e=i>>>3;int m=i&7;int p=e==0?-6:e-7;float sc=Float.intBitsToFloat((p+127)<<23); t[i]=e==0?(m*0.125f)*sc:(1+m*0.125f)*sc;} return t; }
 public static int F32ToFp8E4m3(float x){
   int sign=x<0?0x80:0; float a=Math.abs(x);
   if(a>=448f) return sign|0x7e; if(a==0) return sign;
   int lo=0,hi=126; while(lo<hi){int mid=(lo+hi)>>>1; if(FP8POS[mid]<a)lo=mid+1; else hi=mid;}
   int best=lo; if(lo>0){float dlo=Math.abs(a-FP8POS[lo]); float dp=Math.abs(a-FP8POS[lo-1]); if(dp<dlo||(dp==dlo&&((lo-1)&1)==0))best=lo-1;}
   return sign|best;
 }
 public static long[] Layout(org.bytedeco.QuantFormat f,int rows,int cols){ var l=ReplicaQuantMatrix.LayoutOf(f,rows,cols); return new long[]{l.dataBytes(),l.scalesOffset(),l.scalesBytes(),l.biasesOffset(),l.biasesBytes(),l.totalBytes()}; }
 public static int GreedyToken(float[] logits){
   if(logits==null||logits.length==0) throw new IllegalArgumentException("invalid vocabulary size");
   final int LANES=16; float best=Float.NEGATIVE_INFINITY;
   // replicate chunked peak logic semantics: global max, first index (score: non-finite -> +inf in Rust score(), but final best must be finite)
   // Rust: score maps non-finite to +INF for peaks, then best = max(peaks,tail scored). If any NaN/Inf -> best INF -> error "non-finite logit".
   float b=Float.NEGATIVE_INFINITY;
   for(float v:logits){ float s=Float.isFinite(v)?v:Float.POSITIVE_INFINITY; if(s>b)b=s; }
   if(!Float.isFinite(b)) throw new IllegalArgumentException("non-finite logit");
   best=b;
   for(int i=0;i<logits.length;i++) if(Float.isFinite(logits[i])&&logits[i]==best) return i;
   throw new IllegalArgumentException("finite maximum exists");
 }
 static float roundClamp(float v,float lo,float hi){ float r=rustRound(v); return Math.max(lo,Math.min(hi,r)); }
 static float rustRound(float v){ // Rust f32::round = half away from zero
   if(v>=0) return (float)Math.floor(v+0.5f); else return (float)Math.ceil(v-0.5f); }
 public static float[] MoeReference(int width,int hidden,int experts,int topK,float[] router,byte[] packed,float[] scales,float[] input){
   if(width<=0||hidden<=0||experts<=0||topK<=0||topK>experts) throw new IllegalArgumentException("invalid MoE shape width="+width+" hidden="+hidden+" experts="+experts+" top_k="+topK);
   if(width%32!=0||hidden%32!=0) throw new IllegalArgumentException("width and hidden must be positive multiples of 32");
   int ml=width*hidden;
   if(router.length!=experts*width) throw new IllegalArgumentException("router len "+router.length+" != "+experts*width);
   if(packed.length!=experts*3*ml/2) throw new IllegalArgumentException("packed len "+packed.length+" != "+experts*3*ml/2);
   if(scales.length!=experts*3*(ml/32)) throw new IllegalArgumentException("scales len "+scales.length+" != "+experts*3*(ml/32));
   if(input.length!=width) throw new IllegalArgumentException("input len "+input.length+" != width "+width);
   checkFinite(router); checkFinite(scales); checkFinite(input);
   // ranked
   // simpler: arrays
   int[] ex=new int[experts]; float[] lg=new float[experts];
   for(int e=0;e<experts;e++){ ex[e]=e; float s=0; for(int i=0;i<width;i++) s+=router[e*width+i]*input[i]; lg[e]=s; }
   // sort descending logit, tie lower expert first (sort_unstable_by with explicit tie)
   for(int i=0;i<experts;i++) for(int j=i+1;j<experts;j++) if(lg[j]>lg[i]||(lg[j]==lg[i]&&ex[j]<ex[i])){int te=ex[i];ex[i]=ex[j];ex[j]=te; float tf=lg[i];lg[i]=lg[j];lg[j]=tf;}
   float maxL=lg[0]; float den=0; float[] nums=new float[topK]; int[] sel=new int[topK];
   for(int i=0;i<topK;i++){sel[i]=ex[i]; nums[i]=(float)Math.exp(lg[i]-maxL); den+=nums[i];}
   float[] out=new float[width];
   for(int si=0;si<topK;si++){ int e=sel[si]; float rw=nums[si]/den;
     int gateBase=e*3*ml, upBase=gateBase+ml, downBase=upBase+ml;
     float[] active=new float[hidden];
     for(int hh=0;hh<hidden;hh++){ float gate=qdot(packed,scales,gateBase+hh*width,input); float up=qdot(packed,scales,upBase+hh*width,input); float silu=gate/(1+(float)Math.exp(-gate)); active[hh]=silu*up; }
     for(int row=0;row<width;row++) out[row]+=rw*qdot(packed,scales,downBase+row*hidden,active);
   }
   checkFinite(out); return out;
 }
 private static float qdot(byte[] pk,float[] sc,int start,float[] x){ float sum=0; for(int col=0;col<x.length;col++){int idx=start+col; int b=pk[idx/2]&0xff; int nib=(b>>>(4*(idx%2)))&15; float w=(nib-8f)*sc[idx/32]; sum+=w*x[col];} return sum; }
 static void checkFinite(float[] a){ for(int i=0;i<a.length;i++) if(!Float.isFinite(a[i])) throw new IllegalArgumentException("non-finite value at "+i+": "+a[i]); }
 public static float Sigmoid(float x){ return 1f/(1f+(float)Math.exp(-x)); }
 public static float[] SiluVec(float[] x){ float[] o=new float[x.length]; for(int i=0;i<x.length;i++){ checkFinite1(x[i]); o[i]=x[i]*Sigmoid(x[i]); } return o; }
 static void checkFinite1(float v){ if(!Float.isFinite(v)) throw new IllegalArgumentException("non-finite value: "+v); }
 public static float[] Softmax(float[] x){ if(x.length==0) throw new IllegalArgumentException("empty softmax"); float mx=Float.NEGATIVE_INFINITY; for(float v:x){ if(!Float.isFinite(v)) throw new IllegalArgumentException("non-finite logit"); mx=Math.max(mx,v);} float[] o=new float[x.length]; double den=0; for(int i=0;i<x.length;i++) den+=Math.exp(x[i]-mx); for(int i=0;i<x.length;i++) o[i]=(float)(Math.exp(x[i]-mx)/den); return o; }
 public static float[] GroupedRmsNorm(float[] x,float[] off,float eps){ if(x.length==0||x.length!=off.length||x.length%4!=0) throw new IllegalArgumentException("invalid Qwen4 grouped RMSNorm dimensions"); checkFinite(x); checkFinite(off); int d=x.length/4; float[] o=new float[x.length]; for(int s=0;s<4;s++){ float ms=0; for(int i=0;i<d;i++){ float v=x[s*d+i]; ms+=v*v; } ms/=d; if(!Float.isFinite(ms)) throw new IllegalArgumentException("non-finite Qwen4 RMSNorm mean square"); float inv=(float)(1.0/Math.sqrt(ms+eps)); for(int i=0;i<d;i++) o[s*d+i]=x[s*d+i]*inv*(1f+off[s*d+i]); } return o; }
 public static float[] HcMix(float[] normed,float[] up){ if(up.length!=normed.length||up.length==0||up.length%4!=0) throw new IllegalArgumentException("invalid Qwen4 input mix dimensions"); checkFinite(normed); checkFinite(up); int d=up.length/4; float[] m=new float[d]; for(int s=0;s<4;s++) for(int i=0;i<d;i++) m[i]+=normed[s*d+i]*Sigmoid(up[s*d+i])/4f; return m; }
 public static float[] HcInject(float[] residual,float[] x,float[] logits){ if(logits.length!=4) throw new IllegalArgumentException("invalid Qwen4 block injection dimensions"); if(x.length==0||residual.length!=x.length*4) throw new IllegalArgumentException("invalid Qwen4 block injection dimensions"); checkFinite(x); float[] r=residual.clone(); for(int s=0;s<4;s++){ float sc=2f*Sigmoid(logits[s]/4f); for(int i=0;i<x.length;i++) r[s*x.length+i]+=sc*x[i]; } return r; }
 public static float[] PleGate(float[] key,float[] query,float[] value){ int d=value.length; if(d==0||key.length!=query.length||key.length!=d*4) throw new IllegalArgumentException("invalid Qwen4 PLE projection dimensions"); checkFinite(key); checkFinite(query); checkFinite(value); float[] o=new float[key.length]; for(int s=0;s<4;s++){ float dot=0; for(int i=0;i<d;i++) dot+=key[s*d+i]*query[s*d+i]; dot/=(float)Math.sqrt(d); float score=dot==0?0:(float)(Math.signum(dot)*Math.sqrt(Math.max(Math.abs(dot),1e-6))); float sc=Sigmoid(score); for(int i=0;i<d;i++) o[s*d+i]=value[i]*sc; } return o; }
 public static int[] RouteTopkIds(float[] logits,int k,boolean normalize){ return routeIds(logits,k); }
 public static float[] RouteTopkWeights(float[] logits,int k,boolean normalize){ int[] ids=routeIds(logits,k); float[] probs=Softmax(logits); float[] w=new float[k]; float mass=0; for(int i=0;i<k;i++){ w[i]=probs[ids[i]]; mass+=w[i]; } if(normalize) for(int i=0;i<k;i++) w[i]/=mass; return w; }
 static int[] routeIds(float[] logits,int k){ if(k<=0||k>logits.length) throw new IllegalArgumentException("invalid num_experts_per_tok"); for(float v:logits) if(!Float.isFinite(v)) throw new IllegalArgumentException("invalid router logits"); Integer[] idx=new Integer[logits.length]; for(int i=0;i<idx.length;i++) idx[i]=i; java.util.Arrays.sort(idx,(a,b)-> logits[a]==logits[b]?Integer.compare(a,b):Float.compare(logits[b],logits[a])); int[] ids=new int[k]; for(int i=0;i<k;i++) ids[i]=idx[i]; return ids; }
 public static float[] ShortconvPush(float[] weights,int kernel,int dilation,float[] historyNewestFirst,int channels,float[] x){
   if(channels<=0||kernel<=0||dilation<=0||weights.length!=kernel*channels) throw new IllegalArgumentException("invalid ShortConv weights");
   checkFinite(weights); checkFinite(x); if(historyNewestFirst.length%channels!=0) throw new IllegalArgumentException("invalid ShortConv history");
   int ch=channels; float[][] planes=new float[kernel][ch];
   int p=0;
   for(int tap=kernel-1;tap>=0;tap--){ for(int c=0;c<ch;c++) planes[p][c]=weights[c*kernel+tap]; p++; }
   java.util.List<float[]> sel=new java.util.ArrayList<>();
   int histRows=historyNewestFirst.length/ch;
   for(int pos=0; pos<1+histRows && sel.size()<kernel; pos+=dilation){
     if(pos==0) sel.add(x); else { int r=pos-1; float[] row=new float[ch]; System.arraycopy(historyNewestFirst,r*ch,row,0,ch); sel.add(row); }
   }
   float[] o=new float[ch];
   for(int i=0;i<Math.min(kernel,sel.size());i++){ float[] samp=sel.get(i); for(int c=0;c<ch;c++) o[c]+=planes[i][c]*samp[c]; }
   for(int c=0;c<ch;c++) o[c]=o[c]*Sigmoid(o[c]);
   return o;
 }
 public static int[] LookaheadPropose(int[] history,int[] newToks,int cap,int vocab,int[] digitsOrNull){
   if(cap<0||vocab<=0) throw new IllegalArgumentException("invalid lookahead args");
   int startHist=Math.max(0,history.length-512);
   java.util.List<Integer> ids=new java.util.ArrayList<>();
   for(int i=startHist;i<history.length;i++) ids.add(history[i]);
   for(int v:newToks) ids.add(v);
   int n=ids.size();
   int[] counterRes = digitsOrNull==null?null:lookaheadCounters(ids,digitsOrNull,cap);
   if(counterRes!=null) return counterRes;
   for(int period=1; period<=Math.min(n/3,32); period++){
     int last=n-period; boolean ok=true;
     for(int i=last;i<n;i++) if(ids.get(i)-ids.get(i-period)!=ids.get(i-period)-ids.get(i-2*period)){ ok=false; break; }
     if(!ok) continue;
     java.util.List<Integer> out=new java.util.ArrayList<>();
     java.util.List<Integer> work=new java.util.ArrayList<>(ids);
     for(int i=last;i<last+cap;i++){ long tok=(long)work.get(i)+(work.get(i)-work.get(i-period)); if(tok<0||tok>=vocab) break; work.add((int)tok); }
     for(int i=n;i<work.size();i++) out.add(work.get(i));
     return out.stream().mapToInt(Integer::intValue).toArray();
   }
   for(int len=Math.min(n-1,32); len>=3; len--){
     int start=-1;
     for(int s=0;s+len<=n-1;s++){ boolean eq=true; for(int i=0;i<len;i++) if(!ids.get(s+i).equals(ids.get(n-len+i))){eq=false;break;} if(eq) start=s; }
     if(start>=0){
       java.util.List<Integer> work=new java.util.ArrayList<>(ids);
       for(int i=start+len;i<start+len+cap && i<work.size();i++) work.add(work.get(i));
       int[] out=new int[work.size()-n]; for(int i=n;i<work.size();i++) out[i-n]=work.get(i); return out;
     }
   }
   return new int[0];
 }
 static int[] lookaheadCounters(java.util.List<Integer> ids0,int[] digits,int cap){
   java.util.List<Integer> cur=new java.util.ArrayList<>(ids0);
   int end=-1; for(int i=0;i<Math.min(33,cur.size());i++){ if(contains(digits,cur.get(cur.size()-1-i))){ end=i; break; } }
   if(end<=0) return null;
   java.util.List<Integer> sep=new java.util.ArrayList<>(cur.subList(cur.size()-end,cur.size()));
   long[] values=new long[3];
   for(int vi=0;vi<3;vi++){
     if(cur.size()<sep.size()) return null;
     for(int i=0;i<sep.size();i++) if(!cur.get(cur.size()-sep.size()+i).equals(sep.get(i))) return null;
     for(int i=0;i<sep.size();i++) cur.remove(cur.size()-1);
     int len=0; while(len<20&&len<cur.size()&&contains(digits,cur.get(cur.size()-1-len))) len++;
     if(len<1||len>19) return null;
     java.util.List<Integer> field=new java.util.ArrayList<>(cur.subList(cur.size()-len,cur.size()));
     if(len>1&&field.get(0)==digits[0]) return null;
     long val=0; for(int id:field){ int d=indexOf(digits,id); if(d<0) return null; try{ val=Math.multiplyExact(val,10); val+=d; }catch(ArithmeticException e){ return null; } }
     values[vi]=val;
     for(int i=0;i<len;i++) cur.remove(cur.size()-1);
   }
   long last=values[0],middle=values[1],first=values[2]; long step=last-middle;
   if(step!=middle-first||step==0) return null;
   java.util.List<Integer> out=new java.util.ArrayList<>();
   while(out.size()<cap){ long nxt; try{ nxt=Math.addExact(last,step); }catch(ArithmeticException e){ break; } if(nxt<0) break;
     for(byte b:Long.toString(nxt).getBytes(java.nio.charset.StandardCharsets.US_ASCII)){ if(out.size()>=cap) break; out.add(digits[b-'0']); }
     for(int s:sep){ if(out.size()>=cap) break; out.add(s); }
     last=nxt; if(out.size()>=cap) break;
   }
   return out.stream().mapToInt(Integer::intValue).toArray();
 }
 static boolean contains(int[] a,int v){ for(int x:a) if(x==v) return true; return false; }
 static int indexOf(int[] a,int v){ for(int i=0;i<a.length;i++) if(a[i]==v) return i; return -1; }
 public static org.bytedeco.IInferraxCodecs.FixtureData Fixture(int width,int hidden,int experts){
   if(width<=0||hidden<=0||experts<=0) throw new IllegalArgumentException("invalid fixture shape");
   int w=width,h=hidden,e=experts,ml=w*h;
   int[] state={0xcafe_f00d};
   float[] input=new float[w]; for(int i=0;i<w;i++) input[i]=sampleNext(state);
   float rn=(float)(1.0/Math.sqrt(w));
   float[] router=new float[e*w]; for(int i=0;i<router.length;i++) router[i]=sampleNext(state)*rn;
   byte[] packed=new byte[e*3*ml/2];
   for(int i=0;i<packed.length;i+=4){ int bits=nextBits(state); for(int k=0;k<4&&i+k<packed.length;k++) packed[i+k]=(byte)(bits>>(8*k)); }
   int gpm=ml/32; float dn=(float)(1.0/Math.sqrt(h)); float[] scales=new float[e*3*gpm]; int si=0;
   for(int ex=0;ex<e;ex++) for(float norm:new float[]{rn,rn,dn}) for(int g=0;g<gpm;g++) scales[si++]=(0.18f+0.04f*sampleNext(state))*norm;
   return new org.bytedeco.IInferraxCodecs.FixtureData(router,packed,scales,input);
 }
 static int nextBits(int[] st){ int s=st[0]; s^=s<<13; s^=s>>>17; s^=s<<5; st[0]=s; return s; }
 static float sampleNext(int[] st){ return (nextBits(st)>>>21)*(1.0f/1024.0f)-1.0f; }
 public static final class Instance implements org.bytedeco.IInferraxCodecs {
  public float Bf16ToF32(int b){return ReplicaCodecs.Bf16ToF32(b);} public int F32ToBf16(float v){return ReplicaCodecs.F32ToBf16(v);} public int F32ToF16(float v){return ReplicaCodecs.F32ToF16(v);} public float F16ToF32(int b){return ReplicaCodecs.F16ToF32(b);}
  public int F32ToUe8m0Ceil(float v){return ReplicaCodecs.F32ToUe8m0Ceil(v);} public float Ue8m0ToF32(int e){return ReplicaCodecs.Ue8m0ToF32(e);} public float Fp4E2m1ToF32(int c){return ReplicaCodecs.Fp4E2m1ToF32(c);} public int F32ToFp4E2m1(float v){return ReplicaCodecs.F32ToFp4E2m1(v);}
  public float Fp8E4m3ToF32(int c){return ReplicaCodecs.Fp8E4m3ToF32(c);} public int F32ToFp8E4m3(float v){return ReplicaCodecs.F32ToFp8E4m3(v);} public int GreedyToken(float[] l){return ReplicaCodecs.GreedyToken(l);}
  public float[] MoeReference(int w,int h,int e,int k,float[] r,byte[] p,float[] s,float[] in){return ReplicaCodecs.MoeReference(w,h,e,k,r,p,s,in);}
  public long[] Layout(int ord,int r,int c){return ReplicaCodecs.Layout(org.bytedeco.QuantFormat.FromOrd(ord),r,c);}
  public float[] SiluVec(float[] x){return ReplicaCodecs.SiluVec(x);} public float[] Softmax(float[] x){return ReplicaCodecs.Softmax(x);}
  public float[] GroupedRmsNorm(float[] x,float[] o,float e){return ReplicaCodecs.GroupedRmsNorm(x,o,e);} public float[] HcMix(float[] n,float[] u){return ReplicaCodecs.HcMix(n,u);}
  public float[] HcInject(float[] r,float[] x,float[] l){return ReplicaCodecs.HcInject(r,x,l);} public float[] PleGate(float[] k,float[] q,float[] v){return ReplicaCodecs.PleGate(k,q,v);}
  public int[] RouteTopkIds(float[] l,int k,boolean n){return ReplicaCodecs.RouteTopkIds(l,k,n);} public float[] RouteTopkWeights(float[] l,int k,boolean n){return ReplicaCodecs.RouteTopkWeights(l,k,n);}
  public float[] ShortconvPush(float[] w,int ke,int d,float[] h,int ch,float[] x){return ReplicaCodecs.ShortconvPush(w,ke,d,h,ch,x);}
  public int[] LookaheadPropose(int[] h,int[] n,int c,int v,int[] d){return ReplicaCodecs.LookaheadPropose(h,n,c,v,d);}
  public org.bytedeco.IInferraxCodecs.FixtureData Fixture(int w,int h,int e){return ReplicaCodecs.Fixture(w,h,e);}
 }
}
