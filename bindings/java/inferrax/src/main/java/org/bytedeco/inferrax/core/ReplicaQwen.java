package org.bytedeco.inferrax.core;
import java.util.List;
import org.bytedeco.inferrax.core.AbstractInferraxQwen;
import java.util.*;
public final class ReplicaQwen extends AbstractInferraxQwen {
 public float[] RmsNorm(float[] x,float[] w,float eps,float offset){
  if(x.length==0||x.length!=w.length)throw new IllegalArgumentException("empty RMSNorm input");
  float dot=0;for(float v:x)dot+=v*v;
  float inv=(float)(1.0/Math.sqrt(dot/x.length+eps));
  float[] o=new float[x.length];for(int i=0;i<x.length;i++){if(!Float.isFinite(x[i])||!Float.isFinite(w[i]))throw new IllegalArgumentException("non-finite");o[i]=x[i]*inv*(w[i]+offset);}
  return o;
 }
 static float sigmoid(float x){return 1f/(1f+(float)Math.exp(-x));}
 static float silu(float x){return x*sigmoid(x);}
 static float dot(float[] a,float[] b){float s=0;for(int i=0;i<a.length;i++)s+=a[i]*b[i];return s;}
 static void width(String name,float[] x,long n){if(x.length!=n||n==0)throw new IllegalArgumentException(name+": expected "+n+" elements, got "+x.length);}
 static long prod(long a,long b){try{return Math.multiplyExact(a,b);}catch(ArithmeticException e){throw new IllegalArgumentException("tensor dimensions overflow");}}
 public ConvolveResult Convolve(float[] xIn,float[] w,int kernel,float[] historyIn){
  float[] x=xIn.clone(); float[] hist=historyIn.clone();
  int channels=x.length;
  width("conv1d.weight",w,prod(channels,kernel));
  int keep=w.length-channels;
  if(hist.length==0) hist=new float[keep];
  if(hist.length!=keep) throw new IllegalArgumentException("invalid convolution state");
  float[] full=new float[hist.length+channels]; System.arraycopy(hist,0,full,0,hist.length); System.arraycopy(x,0,full,hist.length,channels);
  for(int i=0;i<channels;i++){ float sum=0; for(int t=0;t<kernel;t++) sum+=full[t*channels+i]*w[i*kernel+t]; x[i]=silu(sum); }
  float[] nh=new float[keep]; System.arraycopy(full,channels,nh,0,keep);
  return new ConvolveResult(x,nh);
 }
 public DeltaStepResult DeltaStep(float[] memoryIn,float[] q,float[] k,float[] vIn,float decay,float beta){
  float[] mem=memoryIn.clone(); float[] v=vIn.clone();
  if(q.length!=k.length||q.length==0||mem.length!=q.length*(long)v.length) throw new IllegalArgumentException("invalid delta step dimensions");
  for(int i=0;i<v.length;i++){
   int off=i*k.length;
   float[] row=Arrays.copyOfRange(mem,off,off+k.length);
   float correction=(v[i]-decay*dot(row,k))*beta;
   for(int j=0;j<row.length;j++) mem[off+j]=decay*row[j]+k[j]*correction;
   float[] nrow=Arrays.copyOfRange(mem,off,off+k.length);
   v[i]=dot(nrow,q);
  }
  return new DeltaStepResult(mem,v);
 }
 public float[] Rotate(float[] xIn,int rotary,float theta,int pos){
  float[] x=xIn.clone(); int half=rotary/2;
  for(int i=0;i<half;i++){ double angle=(double)pos*Math.pow(theta,-(double)i/half); float s=(float)Math.sin(angle),c=(float)Math.cos(angle); float a=x[i],b=x[half+i]; x[i]=a*c-b*s; x[half+i]=b*c+a*s; }
  return x;
 }
 public float[] SoftmaxVec(float[] xIn){
  if(xIn.length==0) throw new IllegalArgumentException("empty softmax");
  float[] x=xIn.clone(); float mx=Float.NEGATIVE_INFINITY; for(float v:x){if(!Float.isFinite(v))throw new IllegalArgumentException("invalid softmax scores"); mx=Math.max(mx,v);}
  float sum=0; for(int i=0;i<x.length;i++){x[i]=(float)Math.exp(x[i]-mx); sum+=x[i];}
  if(!Float.isFinite(sum)||sum==0) throw new IllegalArgumentException("invalid softmax scores");
  for(int i=0;i<x.length;i++)x[i]/=sum; return x;
 }
 public SplitNextResult SplitNext(float[] packed,float[] ba,long nkL,long nvL,long dkL,long dvL){
  int nk=(int)nkL,nv=(int)nvL,dk=(int)dkL,dv=(int)dvL;
  if(nk==0||nv%nk!=0) throw new IllegalArgumentException("linear value head count must be a multiple of key head count");
  width("in_proj_qkvz",packed,2L*(nkL*dkL+nvL*dvL)); width("in_proj_ba",ba,2*nvL);
  int group=nv/nk, vg=group*dv;
  float[] qkv=new float[2*nk*dk+nv*dv]; float[] z=new float[nv*dv]; float[] b=new float[nv]; float[] a=new float[nv];
  int zi=0;
  for(int i=0;i<nk;i++){ int base=i*2*(dk+vg); int k=(nk+i)*dk; int v=2*nk*dk+i*vg;
   System.arraycopy(packed,base,qkv,i*dk,dk); System.arraycopy(packed,base+dk,qkv,k,dk); System.arraycopy(packed,base+2*dk,qkv,v,vg); System.arraycopy(packed,base+2*dk+vg,z,zi,vg); zi+=vg; }
  // ba deinterleave: per key-head chunk [b(group), a(group)]
  for(int h=0;h<nk;h++){ int base=h*2*group; for(int j=0;j<group;j++){ b[h*group+j]=ba[base+j]; a[h*group+j]=ba[base+group+j]; } }
  return new SplitNextResult(qkv,z,b,a);
 }
 public boolean IsLinear(boolean hasTypes,String type,int index,long interval){
  if(hasTypes){
   if(type==null) throw new IllegalArgumentException("invalid attention type for layer "+index);
   if("linear_attention".equals(type)) return true;
   if("full_attention".equals(type)||"indexed_attention".equals(type)) return false;
   throw new IllegalArgumentException("invalid attention type for layer "+index);
  }
  long iv=interval==0?4:interval; return index%iv!=iv-1;
 }
 public long ResidentSpan(long bytes,long perToken){
  if(perToken<=0) throw new IllegalArgumentException("invalid resident per-token bytes");
  long room=(32L<<20)-bytes; if(room<=0) return 0; return Math.max(0,Math.min(8,room/perToken));
 }
 public boolean ResidentLinearEligible(String modelType,long indexerBudget,long nv,long dk,long dv,long kernel,boolean hasQkvz){
  if(!"qwen4_moe_text".equals(modelType)||indexerBudget<0||indexerBudget>2048) return false;
  if(nv>64||dk>256||dv>256||kernel>8||hasQkvz) return false; return true;
 }
 public void ValidateDeltaDims(long nk,long nv,long dk,long dv){
  if(nk==0||nv%nk!=0) throw new IllegalArgumentException("linear value head count must be a multiple of key head count");
  long k=prod(nk,dk), v=prod(nv,dv); prod(2,k+v);
 }
 public NextRoutesResult NextRoutes(int[] ids,float[] weights,int[] rowLens,int[] cursorsIn){
  int[] cursors=cursorsIn.clone();
  int nrows=rowLens.length;
  List<float[]> topsW=new ArrayList<>(); List<int[]> tops=new ArrayList<>();
  int off=0; for(int r=0;r<nrows;r++){ int len=rowLens[r]; tops.add(Arrays.copyOfRange(ids,off,off+len)); topsW.add(Arrays.copyOfRange(weights,off,off+len)); off+=len; }
  List<Integer> sel=new ArrayList<>();
  outer: for(int r=0;r<nrows;r++){ int[] top=tops.get(r); for(int idx=cursors[r];idx<top.length;idx++){ if(!sel.contains(top[idx])){ if(sel.size()==16) break outer; sel.add(top[idx]); } } }
  List<RouteAssignment> out=new ArrayList<>();
  for(int r=0;r<nrows;r++){ int[] top=tops.get(r); float[] tw=topsW.get(r);
   while(cursors[r]<top.length){ int id=top[cursors[r]]; if(!sel.contains(id)) break; out.add(new RouteAssignment(id,r,cursors[r],tw[cursors[r]])); cursors[r]++; } }
  return new NextRoutesResult(out,cursors);
 }
 public int CompleteTriples(int[] planes){
  int complete=0;
  for(int t=0;t+2<planes.length;t+=3){ if(planes[t]!=0&&planes[t+1]!=0&&planes[t+2]!=0) complete++; else {planes[t]=0;planes[t+1]=0;planes[t+2]=0;} }
  return complete;
 }
}
