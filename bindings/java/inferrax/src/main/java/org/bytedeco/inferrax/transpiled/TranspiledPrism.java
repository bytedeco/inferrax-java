package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxPrism;
public final class TranspiledPrism extends AbstractInferraxPrism {
 public boolean BlockValid(int b){return NativeInferraxJNI.nbInferraxPrismBlockValid(b)!=0;}
 public float[] SignedHadamard(float[] x,float[] signs,int block,boolean inverse){float[] o=new float[x.length];int rc=NativeInferraxJNI.nbInferraxSignedHadamard(x,x.length,signs,signs.length,block,inverse?1:0,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
}
