package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.linear.attention.Route;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import java.util.*;
public final class ReplicaMistral5 extends AbstractInferraxMistral5 {
 static float Sig(float x){return (float)(1.0/(1.0+Math.exp(-x)));}
 static float DotF(float[] a,float[] b){float s=0;for(int i=0;i<a.length;i++)s+=a[i]*b[i];return s;}
 static void Rms(float[] x,float[] w,float eps){float inv=(float)(1.0/Math.sqrt(DotF(x,x)/x.length+eps));for(int i=0;i<x.length;i++)x[i]*=inv*w[i];}
 static void CheckF(float[] v){for(int i=0;i<v.length;i++)if(!Float.isFinite(v[i]))throw new IllegalArgumentException("non-finite value at "+i+": "+v[i]);}
 public float[] RmsNorm(float[] x,float[] w,float eps){if(x.length==0)throw new IllegalArgumentException("empty rms_norm");CheckF(x);CheckF(w);float[] o=x.clone();Rms(o,w,eps);return o;}
 public float Dot(float[] a,float[] b){if(a.length!=b.length)throw new IllegalArgumentException("dot length mismatch");return DotF(a,b);}
 public float[] Accumulate(float[] dst,float[] src,float scale){if(dst.length!=src.length)throw new IllegalArgumentException("accumulate length mismatch");CheckF(dst);CheckF(src);float[] o=dst.clone();for(int i=0;i<o.length;i++)o[i]+=scale*src[i];return o;}
 public float[] ReadStreams(float[] streams,int dim,float[] logits){
  if(dim<=0||streams.length%dim!=0||logits.length!=streams.length/dim)throw new IllegalArgumentException("read_streams dimensions");
  CheckF(streams);CheckF(logits);float[] read=new float[dim];
  for(int s=0;s<logits.length;s++){float g=Sig(logits[s]);for(int i=0;i<dim;i++)read[i]+=g*streams[s*dim+i];}return read;}
 public float[] WriteStreams(float[] streams,float[] update,float[] wl,float[] rl,float mf){
  if(update.length<=0||streams.length%update.length!=0||wl.length!=streams.length/update.length)throw new IllegalArgumentException("write_streams dimensions");
  CheckF(streams);CheckF(update);CheckF(wl);CheckF(rl);float[] o=streams.clone();int d=update.length;
  for(int s=0;s<wl.length;s++){float keep=1f-mf*Sig(-rl[s]);float gain=2f*Sig(wl[s]);for(int i=0;i<d;i++){int idx=s*d+i;o[idx]=keep*o[idx]+gain*update[i];}}return o;}
 public float[] Activate(float[] x,float clamp){if(clamp<=0||!Float.isFinite(clamp))throw new IllegalArgumentException("invalid clamp");CheckF(x);float[] o=new float[x.length];for(int i=0;i<x.length;i++){float t=(float)Math.tanh(Math.max(0f,x[i])/clamp);o[i]=(clamp*t)*(clamp*t);}return o;}
 public RouteItem[] Route(float[] logits,float[] bias,int k,float scale){
  if(k<=0||k>logits.length||bias.length!=logits.length)throw new IllegalArgumentException("invalid route args");CheckF(logits);CheckF(bias);
  Integer[] idx=new Integer[logits.length];float[] sig=new float[logits.length];
  for(int i=0;i<logits.length;i++){idx[i]=i;sig[i]=Sig(logits[i]);}
  Arrays.sort(idx,(a,b)->{float va=sig[b]+bias[b],vb=sig[a]+bias[a];return Float.compare(va,vb);});
  float sum=0;for(int i=0;i<k;i++)sum+=sig[idx[i]];sum=Math.max(sum,1e-20f);
  RouteItem[] r=new RouteItem[k];for(int i=0;i<k;i++)r[i]=new RouteItem(idx[i],sig[idx[i]]/sum*scale);return r;}
 public float[][] Convolve(float[] qkv,float[] weights,float[] history){
  if(qkv.length==0||weights.length==0||weights.length%qkv.length!=0)throw new IllegalArgumentException("convolve dimensions");
  int kernel=weights.length/qkv.length,past=kernel-1;
  if(history.length!=qkv.length*past)throw new IllegalArgumentException("convolve history length");
  CheckF(qkv);CheckF(weights);CheckF(history);float[] q=qkv.clone(),h=history.clone();
  for(int i=0;i<q.length;i++){float y=0;
   for(int j=0;j<past;j++)y+=h[i*past+j]*weights[i*kernel+j];
   y+=q[i]*weights[i*kernel+past];
   if(past>0){System.arraycopy(h,i*past+1,h,i*past,past-1);h[i*past+past-1]=q[i];}
   q[i]=y*Sig(y);}
  return new float[][]{q,h};}
 public float Decay(float logit,float dtBias,float aLog){float dt=logit+dtBias;float sp=Math.max(0f,dt)+(float)Math.log1p(Math.exp(-Math.abs(dt)));return (float)Math.exp(-Math.exp(aLog)*sp);}
 public float[] GatedNorm(float[] out,float[] gate,float[] w,int dim,float eps){
  if(dim<=0||out.length!=gate.length||w.length!=out.length||out.length%dim!=0)throw new IllegalArgumentException("gated_norm dimensions");
  CheckF(out);CheckF(gate);CheckF(w);float[] o=out.clone();
  for(int i=0;i<o.length;i++)o[i]*=gate[i]*Sig(gate[i]);
  for(int off=0;off<o.length;off+=dim){float[] chunk=Arrays.copyOfRange(o,off,off+dim);Rms(chunk,Arrays.copyOfRange(w,off,off+dim),eps);System.arraycopy(chunk,0,o,off,dim);}return o;}
 public float[] DeltaProduct(float[] state,float[] q,float[] keys,float[] values,float decay,float[] betas){
  int dk=q.length;if(dk<=0||state.length%dk!=0)throw new IllegalArgumentException("delta_product state dimensions");
  int dv=state.length/dk,steps=keys.length/dk;
  if(values.length!=steps*dv||betas.length!=steps)throw new IllegalArgumentException("delta_product value dimensions");
  CheckF(state);CheckF(q);CheckF(keys);CheckF(values);CheckF(betas);
  float[] st=state.clone(),kk=keys.clone();
  for(int i=0;i<st.length;i++)st[i]*=decay;
  for(int s=0;s<steps;s++){
   float norm=(float)(1.0/Math.sqrt(DotF(Arrays.copyOfRange(kk,s*dk,(s+1)*dk),Arrays.copyOfRange(kk,s*dk,(s+1)*dk))+1e-6));
   for(int i=0;i<dk;i++)kk[s*dk+i]*=norm;
   float beta=Sig(betas[s]);
   for(int row=0;row<dv;row++){
    float dot=0;for(int i=0;i<dk;i++)dot+=st[row*dk+i]*kk[s*dk+i];
    float delta=beta*(values[s*dv+row]-dot);
    for(int i=0;i<dk;i++)st[row*dk+i]+=delta*kk[s*dk+i];}}
  float scale=(float)(1.0/Math.sqrt((DotF(q,q)+1e-6)*dk));
  float[] o=new float[dv];for(int row=0;row<dv;row++){float dot=0;for(int i=0;i<dk;i++)dot+=st[row*dk+i]*q[i];o[row]=dot*scale;}
  return o;}
 public float[] KvAttend(float[] keys0,float[] values0,float[] qkv,int dim){
  if(dim<=0||qkv.length<2*dim||(qkv.length-2*dim)%dim!=0)throw new IllegalArgumentException("kv attend dimensions");
  CheckF(keys0);CheckF(values0);CheckF(qkv);
  int nq=(qkv.length-2*dim)/dim;
  float[] ks=Arrays.copyOf(keys0,keys0.length+dim),vs=Arrays.copyOf(values0,values0.length+dim);
  System.arraycopy(qkv,qkv.length-2*dim,ks,keys0.length,dim);System.arraycopy(qkv,qkv.length-dim,vs,values0.length,dim);
  if(ks.length%dim!=0||vs.length!=ks.length)throw new IllegalArgumentException("kv cache dimensions");
  int T=ks.length/dim;float scale=(float)(1.0/Math.sqrt(dim));float[] output=new float[nq*dim];
  for(int qi=0;qi<nq;qi++){
   float[] scores=new float[T];float mx=Float.NEGATIVE_INFINITY;
   for(int t=0;t<T;t++){float d=0;for(int i=0;i<dim;i++)d+=qkv[qi*dim+i]*ks[t*dim+i];scores[t]=d*scale;mx=Math.max(mx,scores[t]);}
   float sum=0;for(int t=0;t<T;t++){scores[t]=(float)Math.exp(scores[t]-mx);sum+=scores[t];}
   for(int t=0;t<T;t++)for(int i=0;i<dim;i++)output[qi*dim+i]+=(scores[t]/sum)*vs[t*dim+i];}
  return output;}
 public int BatchTokens(){return 16;} public int PrefillOuterMax(){return 4608;} public int PrefillMaxSlots(){return 8192;} public int PrefillMinTokensDefault(){return 32;}
}
