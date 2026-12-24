package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxQuant;
public final class TranspiledQuant extends AbstractInferraxQuant {
 public int FormatCount(){return NativeInferraxJNI.nbInferraxFormatCount();}
 public String ActQuantName(int ord){return NativeInferraxJNI.nbInferraxActquantName(ord);}
 public int ActQuantParse(String s){int r=NativeInferraxJNI.nbInferraxActquantParse(s);if(r<0)throw TranspiledModuleSupport.Err();return r;}
}
