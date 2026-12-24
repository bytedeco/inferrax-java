package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.linear.Layout;
/** Scalar codecs + greedy/MoE/math/lookahead/fixture oracles (both routes). */
public interface IInferraxCodecs {
 record FixtureData(float[] router, byte[] packed, float[] scales, float[] input) {}
 float Bf16ToF32(int bits); int F32ToBf16(float v); int F32ToF16(float v); float F16ToF32(int bits);
 int F32ToUe8m0Ceil(float v); float Ue8m0ToF32(int e); float Fp4E2m1ToF32(int c); int F32ToFp4E2m1(float v);
 float Fp8E4m3ToF32(int c); int F32ToFp8E4m3(float v); int GreedyToken(float[] logits);
 float[] MoeReference(int width,int hidden,int experts,int topK,float[] router,byte[] packed,float[] scales,float[] input);
 long[] Layout(int formatOrd,int rows,int cols);
 float[] SiluVec(float[] x); float[] Softmax(float[] x);
 float[] GroupedRmsNorm(float[] x,float[] offset,float eps); float[] HcMix(float[] normed,float[] up);
 float[] HcInject(float[] residual,float[] x,float[] logits); float[] PleGate(float[] key,float[] query,float[] value);
 int[] RouteTopkIds(float[] logits,int k,boolean normalize); float[] RouteTopkWeights(float[] logits,int k,boolean normalize);
 float[] ShortconvPush(float[] weights,int kernel,int dilation,float[] historyNewestFirst,int channels,float[] x);
 int[] LookaheadPropose(int[] history,int[] newToks,int cap,int vocab,int[] digitsOrNull);
 FixtureData Fixture(int width,int hidden,int experts);
}
