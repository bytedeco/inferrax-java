package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.*;
public final class ReplicaQwen4 extends AbstractInferraxQwen4 {
 static float SigmoidF(float x){return (float)(1.0/(1.0+Math.exp(-x)));}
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
}
