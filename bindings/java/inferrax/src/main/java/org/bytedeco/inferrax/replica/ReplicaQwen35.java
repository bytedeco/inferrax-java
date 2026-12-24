package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.AbstractInferraxQwen35;
public final class ReplicaQwen35 extends AbstractInferraxQwen35 {
 public float NormOffset(int[][] shapes){
  Float offset=null;
  for(int[] t:shapes){if(t.length!=3)throw new IllegalArgumentException("shape must have 3 dims");
   float cur; if(t[0]>0&&t[1]==1&&t[2]>1)cur=1f; else if(t[0]>0&&t[2]==1&&t[1]>1)cur=0f; else throw new IllegalArgumentException("ambiguous RMSNorm convention for shape ["+t[0]+", "+t[1]+", "+t[2]+"]");
   if(offset!=null&&offset!=cur)throw new IllegalArgumentException("mixed Qwen RMSNorm conventions"); offset=cur;}
  if(offset==null)throw new IllegalArgumentException("cannot determine Qwen RMSNorm convention without a hybrid convolution");
  return offset;
 }
}
