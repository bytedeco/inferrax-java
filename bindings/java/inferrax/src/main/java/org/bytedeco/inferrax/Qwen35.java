package org.bytedeco.inferrax;
import org.bytedeco.inferrax.core.AbstractInferraxQwen35;
public final class Qwen35 extends AbstractInferraxQwen35 {
 public float NormOffset(int[][] shapes){int[] flat=new int[shapes.length*3];for(int i=0;i<shapes.length;i++){if(shapes[i].length!=3)throw new IllegalArgumentException("shape must have 3 dims");System.arraycopy(shapes[i],0,flat,i*3,3);}float r=NativeInferraxJNI.nbInferraxQwen35NormOffset(flat,shapes.length);if(Float.isNaN(r))throw ModuleSupport.Err();return r;}
}
