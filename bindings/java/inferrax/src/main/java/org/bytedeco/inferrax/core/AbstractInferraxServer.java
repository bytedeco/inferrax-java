package org.bytedeco.inferrax.core;
/** server.rs StreamParser suffix-prefix overlap (surrogate-boundary aware), shared by both routes. */
public abstract class AbstractInferraxServer implements IInferraxServer {
 public int SuffixPrefixOverlap(String haystack,String needle){
  int max=Math.min(haystack.length(),Math.max(0,needle.length()-1));int best=0;
  for(int len=1;len<=max;len++){
   int start=haystack.length()-len;
   if(IsBoundary(haystack,start)&&IsBoundary(needle,len)&&haystack.substring(start).equals(needle.substring(0,len)))best=len;
  }
  return best;
 }
 static boolean IsBoundary(String s,int i){return i<=0||i>=s.length()||!Character.isSurrogate(s.charAt(i));}
}
