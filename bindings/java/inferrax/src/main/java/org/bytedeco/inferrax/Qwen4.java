package org.bytedeco.inferrax;
import org.bytedeco.inferrax.lib.Weights;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.inferrax.qwen4.math.NGrams;
import org.bytedeco.inferrax.qwen4.math.ShortConv;
import java.util.*;
public final class Qwen4 extends AbstractInferraxQwen4 {
 static RuntimeException err(){return ModuleSupport.Err();}
 static float silu(float x){return x*(1f/(1f+(float)Math.exp(-x)));}
 public float Sigmoid(float x){return NativeInferraxJNI.nbInferraxSigmoidScalar(x);}
 public float[] ShortconvPlanes(float[] w,int kernel,int channels){float[] o=new float[w.length];int rc=NativeInferraxJNI.nbInferraxShortconvPlanes(w,w.length,kernel,channels,o,o.length);if(rc!=o.length)throw err();return o;}
 public NGramResult NGramRows(int token,int vocab,int eos,int hpo,long[] mult,long[] sizes,long[] offsets,int[] previous){
   int[] prev=previous.clone();int[] out=new int[sizes.length];
   int rc=NativeInferraxJNI.nbInferraxNgramsRows(token,vocab,eos,hpo,mult,mult.length,sizes,sizes.length,offsets,offsets.length,prev,prev.length,out,out.length);
   if(rc!=out.length)throw err(); return new NGramResult(out,prev);}
 public int BatchTokens(){return NativeInferraxJNI.nbInferraxQwen4BatchTokens();}
 public int BatchRows(){return NativeInferraxJNI.nbInferraxQwen4BatchRows();}
 public ShortConv NewShortConv(float[] weights,int kernel,int dilation){
  if(kernel<=0) throw new IllegalArgumentException("invalid ShortConv kernel");
  if(dilation<=0) throw new IllegalArgumentException("invalid ShortConv dilation");
  if(weights.length%kernel!=0) throw new IllegalArgumentException("invalid ShortConv weights");
  int channels=weights.length/kernel;
  ShortConv c=new ShortConv(); c.Weights=ShortconvPlanes(weights,kernel,channels); c.Kernel=kernel; c.Dilation=dilation; c.History=new float[0][]; c.Speculative=0; return c;
 }
 public void ShortconvBeginWindow(ShortConv conv,long span){ conv.Speculative=span; }
 public void ShortconvFinishWindow(ShortConv conv,long rejected){
  long keepLen=NativeInferraxJNI.nbInferraxShortconvFinishWindow(conv.History.length,rejected,conv.Kernel,conv.Dilation);
  if(keepLen<0) throw err();
  long drop=Math.min(Math.max(0,rejected), conv.History.length);
  float[][] h=conv.History;
  int rem=(int)(h.length-drop);
  float[][] nh=new float[rem][]; System.arraycopy(h,(int)drop,nh,0,rem);
  conv.Speculative=0;
  if(nh.length>keepLen) nh=Arrays.copyOf(nh,(int)keepLen);
  conv.History=nh;
 }
 public float[] ShortconvPush(ShortConv conv,float[] x){
  float[][] h=new float[conv.History.length+1][]; h[0]=x.clone(); System.arraycopy(conv.History,0,h,1,conv.History.length);
  int channels=x.length; float[] planes=conv.Weights; float[] out=new float[channels]; int kernel=(int)conv.Kernel;
  for(int p=0;p<kernel;p++){ long si=(long)p*conv.Dilation; if(si>=h.length)break; float[] sample=h[(int)si]; for(int c=0;c<channels;c++) out[c]+=planes[p*channels+c]*sample[c]; }
  for(int i=0;i<out.length;i++) out[i]=silu(out[i]);
  long cap=(conv.Kernel-1)*conv.Dilation+conv.Speculative;
  if(h.length>cap) h=Arrays.copyOf(h,(int)Math.max(0,cap));
  conv.History=h; return out;
 }
 public NGrams NewNGrams(int vocab,int eos,int hpo,long[] mult,long[] sizes,long[] offsets){
  // validate via native rows machinery by constructing offsets check identically to Rust new()
  int n=mult.length;
  if(eos<0||eos>=vocab||n<2||hpo<=0||(n-1)*(long)hpo!=sizes.length||sizes.length!=offsets.length)throw new IllegalArgumentException("invalid Qwen4 n-gram parameters");
  for(long m:mult)if(m<=0){try{Math.multiplyExact(m,(long)vocab);}catch(ArithmeticException e){throw new IllegalArgumentException("invalid Qwen4 n-gram parameters");}}
  long total=0;for(int i=0;i<sizes.length;i++){if(sizes[i]<=0||offsets[i]!=total)throw new IllegalArgumentException("invalid Qwen4 n-gram sizes or offsets");try{total=Math.addExact(total,sizes[i]);}catch(ArithmeticException e){throw new IllegalArgumentException("Qwen4 PLE table overflow");}}
  NGrams g=new NGrams(); g.Eos=eos; g.Multipliers=mult.clone(); g.Sizes=sizes.clone(); g.HeadsPerOrder=hpo;
  int[] prev=new int[mult.length-1]; Arrays.fill(prev,eos); g.Previous=prev; return g;
 }
 public long NGramsTotalRows(NGrams g){ long s=0; for(long v:g.Sizes)s+=v; return s; }
 public int[] NGramsRows(NGrams g,int token){
  long[] offsets=new long[g.Sizes.length]; long tt=0; for(int i=0;i<g.Sizes.length;i++){offsets[i]=tt; tt+=g.Sizes[i];}
  int[] out=new int[g.Sizes.length];
  // vocab only gates validation in native; derive a valid vocab > eos (token may exceed but rows math is token*mult)
  int vocab=Math.max(Math.max(g.Eos+1, token+1), 1);
  // native requires mult*vocab checked; small vocab= eos+1 keeps overflow semantics closest when eos large also fine
  vocab=g.Eos+1;
  int rc=NativeInferraxJNI.nbInferraxNgramsRows(token,vocab,g.Eos,(int)g.HeadsPerOrder,g.Multipliers,g.Multipliers.length,g.Sizes,g.Sizes.length,offsets,offsets.length,g.Previous,g.Previous.length,out,out.length);
  if(rc!=out.length) throw err();
  return out;
 }
}
