package org.bytedeco.inferrax.api;
/** qwen4/math.rs: sigmoid, ShortConv weight planes, NGrams rows; qwen4.rs batch constants. */
public interface IInferraxQwen4 {
 float Sigmoid(float x); float[] ShortconvPlanes(float[] weights,int kernel,int channels);
 record NGramResult(int[] rows,int[] previous) {}
 NGramResult NGramRows(int token,int vocab,int eos,int headsPerOrder,long[] multipliers,long[] sizes,long[] offsets,int[] previous);
 int BatchTokens(); int BatchRows();
 int PrefillMinTokensDefault();
}
