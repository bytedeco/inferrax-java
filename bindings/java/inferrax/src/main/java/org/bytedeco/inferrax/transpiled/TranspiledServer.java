package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxServer;
public final class TranspiledServer extends AbstractInferraxServer {
 public long TotalMemoryBytes(){return NativeInferraxJNI.nbInferraxTotalMemoryBytes();}
 public long DefaultExpertCacheBytes(){return NativeInferraxJNI.nbInferraxDefaultExpertCacheBytes();}
 public int SuffixPrefixOverlap(String h,String n){return NativeInferraxJNI.nbInferraxSuffixPrefixOverlap(h,n);}
}
