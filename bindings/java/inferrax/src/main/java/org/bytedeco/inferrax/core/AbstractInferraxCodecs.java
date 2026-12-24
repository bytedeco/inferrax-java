package org.bytedeco.inferrax.core;
/** Scalar codecs + greedy/MoE/math/lookahead/fixture oracles: pure-Java reference behaviour; transpiled route overrides via JNI statics in org.bytedeco.inferrax.Codecs. */
public abstract class AbstractInferraxCodecs implements IInferraxCodecs {
 public float Bf16ToF32(int bits){return ReplicaCodecs.Bf16ToF32(bits);}
 public int F32ToBf16(float v){return ReplicaCodecs.F32ToBf16(v);}
 public int F32ToF16(float v){return ReplicaCodecs.F32ToF16(v);}
 public float F16ToF32(int bits){return ReplicaCodecs.F16ToF32(bits);}
 public int F32ToUe8m0Ceil(float v){return ReplicaCodecs.F32ToUe8m0Ceil(v);}
 public float Ue8m0ToF32(int e){return ReplicaCodecs.Ue8m0ToF32(e);}
 public float Fp4E2m1ToF32(int c){return ReplicaCodecs.Fp4E2m1ToF32(c);}
 public int F32ToFp4E2m1(float v){return ReplicaCodecs.F32ToFp4E2m1(v);}
 public float Fp8E4m3ToF32(int c){return ReplicaCodecs.Fp8E4m3ToF32(c);}
 public int F32ToFp8E4m3(float v){return ReplicaCodecs.F32ToFp8E4m3(v);}
 public int GreedyToken(float[] logits){return ReplicaCodecs.GreedyToken(logits);}
 public float[] MoeReference(int width,int hidden,int experts,int topK,float[] router,byte[] packed,float[] scales,float[] input){return ReplicaCodecs.MoeReference(width,hidden,experts,topK,router,packed,scales,input);}
 public long[] Layout(int formatOrd,int rows,int cols){return ReplicaCodecs.Layout(org.bytedeco.inferrax.QuantFormat.FromOrd(formatOrd),rows,cols);}
 public float[] SiluVec(float[] x){return ReplicaCodecs.SiluVec(x);}
 public float[] Softmax(float[] x){return ReplicaCodecs.Softmax(x);}
 public float[] GroupedRmsNorm(float[] x,float[] offset,float eps){return ReplicaCodecs.GroupedRmsNorm(x,offset,eps);}
 public float[] HcMix(float[] normed,float[] up){return ReplicaCodecs.HcMix(normed,up);}
 public float[] HcInject(float[] residual,float[] x,float[] logits){return ReplicaCodecs.HcInject(residual,x,logits);}
 public float[] PleGate(float[] key,float[] query,float[] value){return ReplicaCodecs.PleGate(key,query,value);}
 public int[] RouteTopkIds(float[] logits,int k,boolean normalize){return ReplicaCodecs.RouteTopkIds(logits,k,normalize);}
 public float[] RouteTopkWeights(float[] logits,int k,boolean normalize){return ReplicaCodecs.RouteTopkWeights(logits,k,normalize);}
 public float[] ShortconvPush(float[] weights,int kernel,int dilation,float[] historyNewestFirst,int channels,float[] x){return ReplicaCodecs.ShortconvPush(weights,kernel,dilation,historyNewestFirst,channels,x);}
 public int[] LookaheadPropose(int[] history,int[] newToks,int cap,int vocab,int[] digitsOrNull){return ReplicaCodecs.LookaheadPropose(history,newToks,cap,vocab,digitsOrNull);}
 public FixtureData Fixture(int width,int hidden,int experts){return ReplicaCodecs.Fixture(width,hidden,experts);}
}
