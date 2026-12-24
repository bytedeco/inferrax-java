package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxLinear;
public final class TranspiledLinear extends AbstractInferraxLinear {
 public boolean AllFinite(float[] v){return NativeInferraxJNI.nbInferraxAllFinite(v,v.length)!=0;}
 public String MemoryStatsJson(){return NativeInferraxJNI.nbInferraxMemoryStatsJson();}
 public int PrefillMaxSlots(){return NativeInferraxJNI.nbInferraxPrefillMaxSlots();}
 public int PrefillOuterMax(){return NativeInferraxJNI.nbInferraxPrefillOuterMax();}
 public int MaxRoutedRows(){return NativeInferraxJNI.nbInferraxMaxRoutedRows();}
}
