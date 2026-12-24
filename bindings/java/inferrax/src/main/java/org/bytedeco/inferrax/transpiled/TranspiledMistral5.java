package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.*;
public final class TranspiledMistral5 extends AbstractInferraxMistral5 {
 public float[] RmsNorm(float[] x,float[] w,float eps){float[] o=new float[x.length];int rc=NativeInferraxJNI.nbInferraxM5RmsNorm(x,x.length,w,eps,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
 public float Dot(float[] a,float[] b){if(a.length!=b.length)throw new IllegalArgumentException("dot length mismatch");return NativeInferraxJNI.nbInferraxM5Dot(a,b,a.length);}
 public float[] Accumulate(float[] dst,float[] src,float scale){float[] d=dst.clone();int rc=NativeInferraxJNI.nbInferraxM5Accumulate(d,d.length,src,src.length,scale);if(rc<0)throw TranspiledModuleSupport.Err();return d;}
 public float[] ReadStreams(float[] streams,int dim,float[] logits){float[] o=new float[dim];int rc=NativeInferraxJNI.nbInferraxM5ReadStreams(streams,streams.length,logits,logits.length,dim,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
 public float[] WriteStreams(float[] streams,float[] update,float[] wl,float[] rl,float mf){float[] s=streams.clone();int rc=NativeInferraxJNI.nbInferraxM5WriteStreams(s,s.length,update,update.length,wl,rl,wl.length,mf);if(rc<0)throw TranspiledModuleSupport.Err();return s;}
 public float[] Activate(float[] x,float clamp){float[] o=new float[x.length];int rc=NativeInferraxJNI.nbInferraxM5Activate(x,x.length,clamp,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
 public RouteItem[] Route(float[] logits,float[] bias,int k,float scale){int[] ids=new int[k];float[] ws=new float[k];int rc=NativeInferraxJNI.nbInferraxM5Route(logits,logits.length,bias,k,scale,ids,ws,k);if(rc!=k)throw TranspiledModuleSupport.Err();RouteItem[] r=new RouteItem[k];for(int i=0;i<k;i++)r[i]=new RouteItem(ids[i],ws[i]);return r;}
 public float[][] Convolve(float[] qkv,float[] w,float[] hist){float[] q=qkv.clone();float[] h=hist.clone();int rc=NativeInferraxJNI.nbInferraxM5Convolve(q,q.length,w,w.length,h,h.length);if(rc<0)throw TranspiledModuleSupport.Err();return new float[][]{q,h};}
 public float Decay(float logit,float dtBias,float aLog){return NativeInferraxJNI.nbInferraxM5Decay(logit,dtBias,aLog);}
 public float[] GatedNorm(float[] out,float[] gate,float[] w,int dim,float eps){float[] o=out.clone();int rc=NativeInferraxJNI.nbInferraxM5GatedNorm(o,o.length,gate,gate.length,w,w.length,dim,eps);if(rc<0)throw TranspiledModuleSupport.Err();return o;}
 public float[] DeltaProduct(float[] state,float[] q,float[] keys,float[] values,float decay,float[] betas){
   float[] st=state.clone();float[] kk=keys.clone();int dk=q.length;int dv=state.length/dk;float[] o=new float[dv];
   int rc=NativeInferraxJNI.nbInferraxM5DeltaProduct(st,st.length,q,dk,kk,kk.length,values,values.length,decay,betas,betas.length,o,o.length);
   if(rc<0)throw TranspiledModuleSupport.Err(); return o;}
 public float[] KvAttend(float[] keys,float[] values,float[] qkv,int dim){int nq=(qkv.length-2*dim)/dim;float[] o=new float[nq*dim];int rc=NativeInferraxJNI.nbInferraxM5KvAttend(keys,keys.length,values,values.length,qkv,qkv.length,dim,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
 public int BatchTokens(){return NativeInferraxJNI.nbInferraxM5BatchTokens();}
 public int PrefillOuterMax(){return NativeInferraxJNI.nbInferraxM5PrefillOuterMax();}
 public int PrefillMaxSlots(){return NativeInferraxJNI.nbInferraxM5PrefillMaxSlots();}
 public int PrefillMinTokensDefault(){return 32;}
}
