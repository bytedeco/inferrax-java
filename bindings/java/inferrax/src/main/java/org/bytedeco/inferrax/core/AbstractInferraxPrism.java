package org.bytedeco.inferrax.core;
public abstract class AbstractInferraxPrism implements IInferraxPrism {
 public final float[] HadamardForward(float[] x,float[] signs,int block){return SignedHadamard(x,signs,block,false);}
 public final float[] HadamardInverse(float[] x,float[] signs,int block){return SignedHadamard(x,signs,block,true);}
}
