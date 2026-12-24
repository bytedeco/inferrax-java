package org.bytedeco.inferrax;
import org.bytedeco.inferrax.core.AbstractInferraxQuant;
public final class Quant extends AbstractInferraxQuant {
 public int FormatCount(){return NativeInferraxJNI.nbInferraxFormatCount();}
 public String ActQuantName(int ord){return NativeInferraxJNI.nbInferraxActquantName(ord);}
 public int ActQuantParse(String s){int r=NativeInferraxJNI.nbInferraxActquantParse(s);if(r<0)throw ModuleSupport.Err();return r;}
}
