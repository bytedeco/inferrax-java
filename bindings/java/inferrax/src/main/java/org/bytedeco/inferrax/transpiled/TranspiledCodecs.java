package org.bytedeco.inferrax.transpiled;
public final class TranspiledCodecs {
 private TranspiledCodecs(){}
 public static float Bf16ToF32(int b){return NativeInferraxJNI.nbInferraxBf16ToF32(b);}
 public static int F32ToBf16(float v){return NativeInferraxJNI.nbInferraxF32ToBf16(v);}
 public static int F32ToF16(float v){return NativeInferraxJNI.nbInferraxF32ToF16(v);}
 public static float F16ToF32(int b){return NativeInferraxJNI.nbInferraxF16ToF32(b);}
 public static int F32ToUe8m0Ceil(float v){return NativeInferraxJNI.nbInferraxF32ToUe8m0Ceil(v);}
 public static float Ue8m0ToF32(int e){return NativeInferraxJNI.nbInferraxUe8m0ToF32(e);}
 public static float Fp4E2m1ToF32(int c){return NativeInferraxJNI.nbInferraxFp4E2m1ToF32(c);}
 public static int F32ToFp4E2m1(float x){return NativeInferraxJNI.nbInferraxF32ToFp4E2m1(x);}
 public static float Fp8E4m3ToF32(int c){return NativeInferraxJNI.nbInferraxFp8E4m3ToF32(c);}
 public static int F32ToFp8E4m3(float x){return NativeInferraxJNI.nbInferraxF32ToFp8E4m3(x);}
 public static int GreedyToken(float[] logits){ int r=NativeInferraxJNI.nbInferraxGreedyToken(logits,logits.length); if(r<0) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return r; }
 public static float[] MoeReference(int width,int hidden,int experts,int topK,float[] router,byte[] packed,float[] scales,float[] input){
   float[] out=new float[width]; int rc=NativeInferraxJNI.nbInferraxMoeReference(width,hidden,experts,topK,router,router.length,packed,packed.length,scales,scales.length,input,input.length,out,out.length);
   if(rc<0) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return out; }
 public static long[] Layout(QuantFormat f,int rows,int cols){ long[] o=new long[6]; int rc=NativeInferraxJNI.nbInferraxLayout(f.ord,rows,cols,o); if(rc!=0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static float[] SiluVec(float[] x){ float[] o=new float[x.length]; int rc=NativeInferraxJNI.nbInferraxSiluVec(x,x.length,o,o.length); if(rc!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static float[] Softmax(float[] x){ float[] o=new float[x.length]; int rc=NativeInferraxJNI.nbInferraxSoftmax(x,x.length,o,o.length); if(rc!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static float[] GroupedRmsNorm(float[] x,float[] off,float eps){ float[] o=new float[x.length]; int rc=NativeInferraxJNI.nbInferraxGroupedRmsNorm(x,x.length,off,eps,o,o.length); if(rc!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static float[] HcMix(float[] n,float[] up){ float[] o=new float[n.length/4]; int rc=NativeInferraxJNI.nbInferraxHcMix(n,n.length,up,o,o.length); if(rc!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static float[] HcInject(float[] residual,float[] x,float[] logits){ float[] r=residual.clone(); int rc=NativeInferraxJNI.nbInferraxHcInject(r,r.length,x,x.length,logits); if(rc!=0) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return r; }
 public static float[] PleGate(float[] k,float[] q,float[] v){ float[] o=new float[k.length]; int rc=NativeInferraxJNI.nbInferraxPleGate(k,k.length,q,v,o,o.length); if(rc!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static int[] RouteTopkIds(float[] l,int k,boolean n){ int[] ids=new int[k]; float[] p=new float[k]; int rc=NativeInferraxJNI.nbInferraxRouteTopk(l,l.length,k,n?1:0,ids,p,k); if(rc!=k) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return ids; }
 public static float[] RouteTopkWeights(float[] l,int k,boolean n){ int[] ids=new int[k]; float[] p=new float[k]; int rc=NativeInferraxJNI.nbInferraxRouteTopk(l,l.length,k,n?1:0,ids,p,k); if(rc!=k) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return p; }
 public static float[] ShortconvPush(float[] w,int kernel,int dil,float[] hist,int ch,float[] x){ float[] o=new float[ch]; int rc=NativeInferraxJNI.nbInferraxShortconvPush(w,w.length,kernel,dil,hist,hist.length,ch,x,o,o.length); if(rc!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public static int[] LookaheadPropose(int[] hist,int[] nw,int cap,int vocab,int[] digits){ int[] out=new int[Math.max(0,cap)]; int rc=NativeInferraxJNI.nbInferraxLookaheadPropose(hist,hist.length,nw,nw.length,cap,vocab,digits==null?new int[0]:digits,out,out.length); if(rc<0) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return java.util.Arrays.copyOf(out,rc); }
 public static org.bytedeco.inferrax.api.IInferraxCodecs.FixtureData Fixture(int w,int h,int e){ int ml=w*h; float[] router=new float[e*w]; byte[] packed=new byte[e*3*ml/2]; float[] scales=new float[e*3*(ml/32)]; float[] input=new float[w]; int rc=NativeInferraxJNI.nbInferraxFixture(w,h,e,router,router.length,packed,packed.length,scales,scales.length,input,input.length); if(rc!=0) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return new org.bytedeco.inferrax.api.IInferraxCodecs.FixtureData(router,packed,scales,input); }
 public static final class Instance implements org.bytedeco.inferrax.api.IInferraxCodecs {
  public float Bf16ToF32(int b){return TranspiledCodecs.Bf16ToF32(b);} public int F32ToBf16(float v){return TranspiledCodecs.F32ToBf16(v);} public int F32ToF16(float v){return TranspiledCodecs.F32ToF16(v);} public float F16ToF32(int b){return TranspiledCodecs.F16ToF32(b);}
  public int F32ToUe8m0Ceil(float v){return TranspiledCodecs.F32ToUe8m0Ceil(v);} public float Ue8m0ToF32(int e){return TranspiledCodecs.Ue8m0ToF32(e);} public float Fp4E2m1ToF32(int c){return TranspiledCodecs.Fp4E2m1ToF32(c);} public int F32ToFp4E2m1(float v){return TranspiledCodecs.F32ToFp4E2m1(v);}
  public float Fp8E4m3ToF32(int c){return TranspiledCodecs.Fp8E4m3ToF32(c);} public int F32ToFp8E4m3(float v){return TranspiledCodecs.F32ToFp8E4m3(v);} public int GreedyToken(float[] l){return TranspiledCodecs.GreedyToken(l);}
  public float[] MoeReference(int w,int h,int e,int k,float[] r,byte[] p,float[] s,float[] in){return TranspiledCodecs.MoeReference(w,h,e,k,r,p,s,in);}
  public long[] Layout(int ord,int r,int c){return TranspiledCodecs.Layout(QuantFormat.FromOrd(ord),r,c);}
  public float[] SiluVec(float[] x){return TranspiledCodecs.SiluVec(x);} public float[] Softmax(float[] x){return TranspiledCodecs.Softmax(x);}
  public float[] GroupedRmsNorm(float[] x,float[] o,float e){return TranspiledCodecs.GroupedRmsNorm(x,o,e);} public float[] HcMix(float[] n,float[] u){return TranspiledCodecs.HcMix(n,u);}
  public float[] HcInject(float[] r,float[] x,float[] l){return TranspiledCodecs.HcInject(r,x,l);} public float[] PleGate(float[] k,float[] q,float[] v){return TranspiledCodecs.PleGate(k,q,v);}
  public int[] RouteTopkIds(float[] l,int k,boolean n){return TranspiledCodecs.RouteTopkIds(l,k,n);} public float[] RouteTopkWeights(float[] l,int k,boolean n){return TranspiledCodecs.RouteTopkWeights(l,k,n);}
  public float[] ShortconvPush(float[] w,int ke,int d,float[] h,int ch,float[] x){return TranspiledCodecs.ShortconvPush(w,ke,d,h,ch,x);}
  public int[] LookaheadPropose(int[] h,int[] n,int c,int v,int[] d){return TranspiledCodecs.LookaheadPropose(h,n,c,v,d);}
  public org.bytedeco.inferrax.api.IInferraxCodecs.FixtureData Fixture(int w,int h,int e){return TranspiledCodecs.Fixture(w,h,e);}
 }
}
