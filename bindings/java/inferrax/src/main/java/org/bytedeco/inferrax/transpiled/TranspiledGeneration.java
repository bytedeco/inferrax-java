package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxGeneration;
public final class TranspiledGeneration extends AbstractInferraxGeneration {
 public void RequestInterrupt(){NativeInferraxJNI.nbInferraxRequestInterrupt();}
 public void ClearInterrupt(){NativeInferraxJNI.nbInferraxClearInterrupt();}
 public int SigintCount(){return NativeInferraxJNI.nbInferraxSigintCount();}
 public boolean InterruptRequested(){return NativeInferraxJNI.nbInferraxInterruptRequested()!=0;}
 public int Positive(String name,String value,int max){int r=NativeInferraxJNI.nbInferraxGenerationPositive(name,value,max);if(r<0)throw TranspiledModuleSupport.Err();return r;}
 public boolean IsHelpFlag(String s){return NativeInferraxJNI.nbInferraxIsHelpFlag(s)!=0;}
}
