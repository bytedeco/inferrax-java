package org.bytedeco.inferrax.core;
/** prism.rs: normalized Sylvester-Walsh signed Hadamard, block sizes 512|1024|2048|4096. */
public interface IInferraxPrism {
 boolean BlockValid(int block); float[] SignedHadamard(float[] x,float[] signs,int block,boolean inverse);
}
