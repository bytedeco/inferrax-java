package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.lib.Weights;
import org.bytedeco.inferrax.qwen4.Qwen4;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.inferrax.qwen4.math.NGrams;
import org.bytedeco.inferrax.qwen4.math.ShortConv;
import java.util.*;
public final class ReplicaQwen4 extends AbstractInferraxQwen4 {
 static float SigmoidF(float x){return (float)(1.0/(1.0+Math.exp(-x)));}
 static float silu(float x){return x*SigmoidF(x);}
 public float Sigmoid(float x){return SigmoidF(x);}
 public float[] ShortconvPlanes(float[] w,int kernel,int channels){
  if(kernel<=0||channels<=0||w.length!=kernel*channels)throw new IllegalArgumentException("invalid ShortConv weights");
  float[] planes=new float[w.length];int idx=0;
  for(int tap=kernel-1;tap>=0;tap--)for(int c=0;c<channels;c++)planes[idx++]=w[c*kernel+tap];
  return planes;
 }
 public NGramResult NGramRows(int token,int vocab,int eos,int hpo,long[] mult,long[] sizes,long[] offsets,int[] previous){
  int n=mult.length;
  if(eos<0||eos>=vocab||n<2||hpo<=0||(n-1)*hpo!=sizes.length||sizes.length!=offsets.length)throw new IllegalArgumentException("invalid Qwen4 n-gram parameters");
  for(long m:mult)if(m<=0){try{Math.multiplyExact(m,vocab);}catch(ArithmeticException e){throw new IllegalArgumentException("invalid Qwen4 n-gram parameters");}}
  long total=0;for(int i=0;i<sizes.length;i++){if(sizes[i]<=0||offsets[i]!=total)throw new IllegalArgumentException("invalid Qwen4 n-gram sizes or offsets");total=Math.addExact(total,sizes[i]);}
  if(previous.length!=n-1)throw new IllegalArgumentException("invalid n-gram previous state");
  int[] prev=previous.clone(); int[] rows=new int[sizes.length]; long hash=(long)token*mult[0]; long offset=0; int ri=0;
  for(int i=0;i<n-1;i++){hash^=(long)prev[i]*mult[i+1];for(int h=0;h<hpo;h++){long size=sizes[i*hpo+h];rows[ri++]=(int)(offset+hash%size);offset+=size;}}
  if(token==eos)java.util.Arrays.fill(prev,eos);else{int last=prev[prev.length-1];System.arraycopy(prev,0,prev,1,prev.length-1);if(prev.length>0)prev[0]=token;}
  return new NGramResult(rows,prev);
 }
 public int BatchTokens(){return 8;} public int BatchRows(){return 16;}
 // qwen4/math.rs ShortConv struct (Weights holds float[] planes; History newest-first)
 public ShortConv NewShortConv(float[] weights,int kernel,int dilation){
  if(kernel<=0) throw new IllegalArgumentException("invalid ShortConv kernel");
  if(dilation<=0) throw new IllegalArgumentException("invalid ShortConv dilation");
  if(weights.length%kernel!=0) throw new IllegalArgumentException("invalid ShortConv weights");
  int channels=weights.length/kernel;
  ShortConv c=new ShortConv(); c.Weights=ShortconvPlanes(weights,kernel,channels); c.Kernel=kernel; c.Dilation=dilation; c.History=new float[0][]; c.Speculative=0; return c;
 }
 public void ShortconvBeginWindow(ShortConv conv,long span){ conv.Speculative=span; }
 public void ShortconvFinishWindow(ShortConv conv,long rejected){
  long drop=Math.min(Math.max(0,rejected), conv.History.length);
  float[][] h=conv.History;
  int keepLen=(int)(h.length-drop);
  float[][] nh=new float[keepLen][]; System.arraycopy(h,(int)drop,nh,0,keepLen);
  conv.Speculative=0;
  long keep=(conv.Kernel-1)*conv.Dilation;
  if(nh.length>keep) nh=Arrays.copyOf(nh,(int)keep);
  conv.History=nh;
 }
 public float[] ShortconvPush(ShortConv conv,float[] x){
  float[][] h=new float[conv.History.length+1][]; h[0]=x.clone(); System.arraycopy(conv.History,0,h,1,conv.History.length);
  int channels=x.length;
  float[] planes=conv.Weights;
  float[] out=new float[channels];
  int kernel=(int)conv.Kernel;
  for(int p=0;p<kernel;p++){
   long si=(long)p*conv.Dilation;
   if(si>=h.length) break;
   float[] sample=h[(int)si];
   for(int c=0;c<channels;c++) out[c]+=planes[p*channels+c]*sample[c];
  }
  for(int i=0;i<out.length;i++) out[i]=silu(out[i]);
  long cap=(conv.Kernel-1)*conv.Dilation+conv.Speculative;
  if(h.length>cap) h=Arrays.copyOf(h,(int)Math.max(0,cap));
  conv.History=h;
  return out;
 }
 // qwen4/math.rs NGrams struct
 static void validateNGrams(int vocab,int eos,int hpo,long[] mult,long[] sizes,long[] offsets){
  int n=mult.length;
  if(eos<0||eos>=vocab||n<2||hpo<=0||(n-1)*(long)hpo!=sizes.length||sizes.length!=offsets.length)throw new IllegalArgumentException("invalid Qwen4 n-gram parameters");
  for(long m:mult)if(m<=0){try{Math.multiplyExact(m,(long)vocab);}catch(ArithmeticException e){throw new IllegalArgumentException("invalid Qwen4 n-gram parameters");}}
  long total=0;for(int i=0;i<sizes.length;i++){if(sizes[i]<=0||offsets[i]!=total)throw new IllegalArgumentException("invalid Qwen4 n-gram sizes or offsets");try{total=Math.addExact(total,sizes[i]);}catch(ArithmeticException e){throw new IllegalArgumentException("Qwen4 PLE table overflow");}}
 }
 public NGrams NewNGrams(int vocab,int eos,int hpo,long[] mult,long[] sizes,long[] offsets){
  validateNGrams(vocab,eos,hpo,mult,sizes,offsets);
  NGrams g=new NGrams(); g.Eos=eos; g.Multipliers=mult.clone(); g.Sizes=sizes.clone(); g.HeadsPerOrder=hpo;
  int[] prev=new int[mult.length-1]; Arrays.fill(prev,eos); g.Previous=prev; return g;
 }
 public long NGramsTotalRows(NGrams g){ long s=0; for(long v:g.Sizes)s+=v; return s; }
 public int[] NGramsRows(NGrams g,int token){
  long[] mult=g.Multipliers; long[] sizes=g.Sizes; int hpo=(int)g.HeadsPerOrder;
  int[] rows=new int[sizes.length]; long hash=(long)token*mult[0]; long offset=0; int ri=0;
  for(int i=0;i<g.Previous.length;i++){hash^=(long)g.Previous[i]*mult[i+1];for(int h=0;h<hpo;h++){long size=sizes[i*hpo+h];rows[ri++]=(int)(offset+hash%size);offset+=size;}}
  if(token==g.Eos) Arrays.fill(g.Previous,g.Eos);
  else { int last=g.Previous[g.Previous.length-1]; System.arraycopy(g.Previous,0,g.Previous,1,g.Previous.length-1); if(g.Previous.length>0)g.Previous[0]=token; }
  return rows;
 }
}
