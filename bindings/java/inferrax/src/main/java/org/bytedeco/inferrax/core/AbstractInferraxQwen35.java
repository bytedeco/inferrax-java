package org.bytedeco.inferrax.core;
/** qwen35.rs norm_offset(): [C,1,K] -> 1.0, [C,K,1] -> 0.0; mixed/ambiguous conventions rejected. */
public abstract class AbstractInferraxQwen35 implements IInferraxQwen35 {
 public float NormOffset(int[][] layerConvShapes){
  Float offset=null;
  for(int[] t:layerConvShapes){
   if(t.length!=3)throw new IllegalArgumentException("shape must have 3 dims");
   float cur;
   if(t[0]>0&&t[1]==1&&t[2]>1)cur=1f;
   else if(t[0]>0&&t[2]==1&&t[1]>1)cur=0f;
   else throw new IllegalArgumentException("ambiguous RMSNorm convention for shape ["+t[0]+", "+t[1]+", "+t[2]+"]");
   if(offset!=null&&offset!=cur)throw new IllegalArgumentException("mixed Qwen RMSNorm conventions");
   offset=cur;
  }
  if(offset==null)throw new IllegalArgumentException("cannot determine Qwen RMSNorm convention without a hybrid convolution");
  return offset;
 }
}
