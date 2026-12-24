package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.AbstractInferraxQwen;
public final class ReplicaQwen extends AbstractInferraxQwen {
 public float[] RmsNorm(float[] x,float[] w,float eps,float offset){
  if(x.length==0||x.length!=w.length)throw new IllegalArgumentException("empty RMSNorm input");
  float dot=0;for(float v:x)dot+=v*v;
  float inv=(float)(1.0/Math.sqrt(dot/x.length+eps));
  float[] o=new float[x.length];for(int i=0;i<x.length;i++){if(!Float.isFinite(x[i])||!Float.isFinite(w[i]))throw new IllegalArgumentException("non-finite");o[i]=x[i]*inv*(w[i]+offset);}
  return o;
 }
}
