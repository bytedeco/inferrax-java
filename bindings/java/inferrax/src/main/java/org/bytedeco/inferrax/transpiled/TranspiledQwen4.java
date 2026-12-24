package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.*;
public final class TranspiledQwen4 extends AbstractInferraxQwen4 {
 public float Sigmoid(float x){return NativeInferraxJNI.nbInferraxSigmoidScalar(x);}
 public float[] ShortconvPlanes(float[] w,int kernel,int channels){float[] o=new float[w.length];int rc=NativeInferraxJNI.nbInferraxShortconvPlanes(w,w.length,kernel,channels,o,o.length);if(rc!=o.length)throw TranspiledModuleSupport.Err();return o;}
 public NGramResult NGramRows(int token,int vocab,int eos,int hpo,long[] mult,long[] sizes,long[] offsets,int[] previous){
   int[] prev=previous.clone();int[] out=new int[sizes.length];
   int rc=NativeInferraxJNI.nbInferraxNgramsRows(token,vocab,eos,hpo,mult,mult.length,sizes,sizes.length,offsets,offsets.length,prev,prev.length,out,out.length);
   if(rc!=out.length)throw TranspiledModuleSupport.Err(); return new NGramResult(out,prev);}
 public int BatchTokens(){return NativeInferraxJNI.nbInferraxQwen4BatchTokens();}
 public int BatchRows(){return NativeInferraxJNI.nbInferraxQwen4BatchRows();}
}
