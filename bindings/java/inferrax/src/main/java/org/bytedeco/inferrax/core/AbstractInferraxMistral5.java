package org.bytedeco.inferrax.core;
/** mistral5.rs pure math primitives (RMSNorm/dot/accumulate/clamped-tanh-square activation/decay) shared by both routes. */
public abstract class AbstractInferraxMistral5 implements IInferraxMistral5 {
 static float Sig(float x){return (float)(1.0/(1.0+Math.exp(-x)));}
 static void CheckF(float[] v){for(int i=0;i<v.length;i++)if(!Float.isFinite(v[i]))throw new IllegalArgumentException("non-finite value at "+i+": "+v[i]);}
 public float[] RmsNorm(float[] x,float[] w,float eps){
  if(x.length==0)throw new IllegalArgumentException("empty rms_norm");CheckF(x);CheckF(w);
  float dot=0;for(float v:x)dot+=v*v;
  float inv=(float)(1.0/Math.sqrt(dot/x.length+eps));
  float[] o=new float[x.length];for(int i=0;i<x.length;i++)o[i]=x[i]*inv*w[i];return o;
 }
 public float Dot(float[] a,float[] b){if(a.length!=b.length)throw new IllegalArgumentException("dot length mismatch");float s=0;for(int i=0;i<a.length;i++)s+=a[i]*b[i];return s;}
 public float[] Accumulate(float[] dst,float[] src,float scale){
  if(dst.length!=src.length)throw new IllegalArgumentException("accumulate length mismatch");CheckF(dst);CheckF(src);
  float[] o=dst.clone();for(int i=0;i<o.length;i++)o[i]+=scale*src[i];return o;
 }
 public float[] Activate(float[] x,float clamp){
  if(clamp<=0||!Float.isFinite(clamp))throw new IllegalArgumentException("invalid clamp");CheckF(x);
  float[] o=new float[x.length];
  for(int i=0;i<x.length;i++){float t=(float)Math.tanh(Math.max(0f,x[i])/clamp);o[i]=(clamp*t)*(clamp*t);}
  return o;
 }
 public float Decay(float logit,float dtBias,float aLog){
  float dt=logit+dtBias;float sp=Math.max(0f,dt)+(float)Math.log1p(Math.exp(-Math.abs(dt)));
  return (float)Math.exp(-Math.exp(aLog)*sp);
 }
 public int PrefillMinTokensDefault(){return 32;}
}
