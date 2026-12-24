package org.bytedeco.inferrax;
import org.bytedeco.inferrax.core.AbstractInferraxGeneration;
public final class Generation extends AbstractInferraxGeneration {
 public void RequestInterrupt(){NativeInferraxJNI.nbInferraxRequestInterrupt();}
 public void ClearInterrupt(){NativeInferraxJNI.nbInferraxClearInterrupt();}
 public int SigintCount(){return NativeInferraxJNI.nbInferraxSigintCount();}
 public boolean InterruptRequested(){return NativeInferraxJNI.nbInferraxInterruptRequested()!=0;}
 public int Positive(String name,String value,int max){int r=NativeInferraxJNI.nbInferraxGenerationPositive(name,value,max);if(r<0)throw ModuleSupport.Err();return r;}
 public boolean IsHelpFlag(String s){return NativeInferraxJNI.nbInferraxIsHelpFlag(s)!=0;}
}
