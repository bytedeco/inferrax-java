package org.bytedeco.inferrax.core;
/** qwen.rs pure helpers (RMSNorm with norm_offset, softmax, delta-dim validation, linear/resident eligibility) shared by both routes. */
public abstract class AbstractInferraxQwen implements IInferraxQwen {
 public float[] RmsNorm(float[] x,float[] w,float eps,float offset){
  if(x.length==0||x.length!=w.length)throw new IllegalArgumentException("empty RMSNorm input");
  float dot=0;for(float v:x)dot+=v*v;
  float inv=(float)(1.0/Math.sqrt(dot/x.length+eps));
  float[] o=new float[x.length];
  for(int i=0;i<x.length;i++){if(!Float.isFinite(x[i])||!Float.isFinite(w[i]))throw new IllegalArgumentException("non-finite");o[i]=x[i]*inv*(w[i]+offset);}
  return o;
 }
 public float[] SoftmaxVec(float[] x){
  float[] o=x.clone();if(o.length==0)throw new IllegalArgumentException("empty softmax");
  float mx=Float.NEGATIVE_INFINITY;for(float v:o){if(!Float.isFinite(v))throw new IllegalArgumentException("non-finite logit");mx=Math.max(mx,v);}
  float sum=0;for(int i=0;i<o.length;i++){o[i]=(float)Math.exp(o[i]-mx);sum+=o[i];}
  for(int i=0;i<o.length;i++)o[i]/=sum;return o;
 }
 public boolean IsLinear(boolean hasTypes,String type,int index,long interval){
  if(hasTypes){
   if(type==null)throw new IllegalArgumentException("invalid attention type for layer "+index);
   if("linear_attention".equals(type))return true;
   if("full_attention".equals(type)||"indexed_attention".equals(type))return false;
   throw new IllegalArgumentException("invalid attention type for layer "+index);
  }
  long iv=interval==0?4:interval;return index%iv!=iv-1;
 }
 public long ResidentSpan(long bytes,long perToken){
  if(perToken<=0)throw new IllegalArgumentException("invalid resident per-token bytes");
  long room=(32L<<20)-bytes;if(room<=0)return 0;return Math.max(0,Math.min(8,room/perToken));
 }
 public boolean ResidentLinearEligible(String modelType,long indexerBudget,long nv,long dk,long dv,long kernel,boolean hasQkvz){
  if(!"qwen4_moe_text".equals(modelType)||indexerBudget<0||indexerBudget>2048)return false;
  if(nv>64||dk>256||dv>256||kernel>8||hasQkvz)return false;return true;
 }
 public void ValidateDeltaDims(long nk,long nv,long dk,long dv){
  if(nk==0||nv%nk!=0)throw new IllegalArgumentException("linear value head count must be a multiple of key head count");
  try{long k=Math.multiplyExact(nk,dk),v=Math.multiplyExact(nv,dv);Math.multiplyExact(2,k+v);}
  catch(ArithmeticException e){throw new IllegalArgumentException("tensor dimensions overflow");}
 }
}
