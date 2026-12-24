package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.lib.Weights;
import org.bytedeco.inferrax.qwen4.math.NGrams;
import org.bytedeco.inferrax.qwen4.math.ShortConv;
/** qwen4.rs + qwen4/math.rs (ShortConv/NGrams) + qwen4/prefill.rs constants */
public interface IInferraxQwen4 {
 float Sigmoid(float x); float[] ShortconvPlanes(float[] weights,int kernel,int channels);
 record NGramResult(int[] rows,int[] previous) {}
 NGramResult NGramRows(int token,int vocab,int eos,int headsPerOrder,long[] multipliers,long[] sizes,long[] offsets,int[] previous);
 int BatchTokens(); int BatchRows();
 int PrefillMinTokensDefault();
 // qwen4/math.rs ShortConv struct logic (Weights field holds float[] planes, History newest-first)
 ShortConv NewShortConv(float[] weights,int kernel,int dilation);
 void ShortconvBeginWindow(ShortConv conv,long span);
 void ShortconvFinishWindow(ShortConv conv,long rejected);
 float[] ShortconvPush(ShortConv conv,float[] x);
 // qwen4/math.rs NGrams struct logic
 NGrams NewNGrams(int vocab,int eos,int headsPerOrder,long[] multipliers,long[] sizes,long[] offsets);
 long NGramsTotalRows(NGrams g);
 int[] NGramsRows(NGrams g,int token);
}