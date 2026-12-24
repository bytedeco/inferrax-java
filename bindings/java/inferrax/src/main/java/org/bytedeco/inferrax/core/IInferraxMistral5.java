package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.linear.attention.Route;
/** mistral5.rs pure math: wide-residual streams (3), GDP delta-product, depthwise conv, clamped-tanh-square activation, bias routing, single-KV-head attention, gated RMSNorm. */
public interface IInferraxMistral5 {
 float[] RmsNorm(float[] x,float[] w,float eps); float Dot(float[] a,float[] b); float[] Accumulate(float[] dst,float[] src,float scale);
 float[] ReadStreams(float[] streams,int dim,float[] logits); float[] WriteStreams(float[] streams,float[] update,float[] writeLogits,float[] retentionLogits,float maxForget);
 float[] Activate(float[] x,float clamp); record RouteItem(int id,float weight) {} RouteItem[] Route(float[] logits,float[] bias,int k,float scale);
 float[][] Convolve(float[] qkv,float[] weights,float[] history); float Decay(float logit,float dtBias,float aLog);
 float[] GatedNorm(float[] out,float[] gate,float[] w,int dim,float eps); float[] DeltaProduct(float[] state,float[] q,float[] keys,float[] values,float decay,float[] betaLogits);
 float[] KvAttend(float[] keys,float[] values,float[] qkv,int dim);
 int BatchTokens(); int PrefillOuterMax(); int PrefillMaxSlots(); int PrefillMinTokensDefault();
}
