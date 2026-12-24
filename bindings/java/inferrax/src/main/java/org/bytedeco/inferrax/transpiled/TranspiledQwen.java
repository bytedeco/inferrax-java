package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxQwen;
public final class TranspiledQwen extends AbstractInferraxQwen {
 public float[] RmsNorm(float[] x,float[] w,float eps,float offset){float[] o=new float[x.length];float[] in=x.clone();float[] ww=w.clone();int rc=NativeInferraxJNI.nbInferraxQwenRms(in,in.length,ww,eps,offset,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
}
