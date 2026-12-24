package org.bytedeco;
import org.bytedeco.AbstractInferraxServer;
public final class Server extends AbstractInferraxServer {
 public long TotalMemoryBytes(){return NativeInferraxJNI.nbInferraxTotalMemoryBytes();}
 public long DefaultExpertCacheBytes(){return NativeInferraxJNI.nbInferraxDefaultExpertCacheBytes();}
 public int SuffixPrefixOverlap(String h,String n){return NativeInferraxJNI.nbInferraxSuffixPrefixOverlap(h,n);}
}
