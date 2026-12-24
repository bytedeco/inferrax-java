package org.bytedeco.inferrax;
import org.bytedeco.inferrax.core.AbstractInferraxPrism;
public final class Prism extends AbstractInferraxPrism {
 public boolean BlockValid(int b){return NativeInferraxJNI.nbInferraxPrismBlockValid(b)!=0;}
 public float[] SignedHadamard(float[] x,float[] signs,int block,boolean inverse){float[] o=new float[x.length];int rc=NativeInferraxJNI.nbInferraxSignedHadamard(x,x.length,signs,signs.length,block,inverse?1:0,o,o.length);if(rc!=o.length)throw ModuleSupport.Err();return o;}
}
