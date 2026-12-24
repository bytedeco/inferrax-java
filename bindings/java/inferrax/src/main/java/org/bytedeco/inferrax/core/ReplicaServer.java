package org.bytedeco.inferrax.core;
import java.nio.file.Path;
import org.bytedeco.inferrax.core.AbstractInferraxServer;
import java.nio.file.*;
public final class ReplicaServer extends AbstractInferraxServer {
 public long TotalMemoryBytes(){
  try{for(String line:Files.readAllLines(Path.of("/proc/meminfo"))){if(line.startsWith("MemTotal:"))return Long.parseLong(line.substring(9).trim().split("\\s+")[0])*1024;}}catch(Exception ignored){}
  return 0;}
 public long DefaultExpertCacheBytes(){
  long mem=TotalMemoryBytes();
  if(mem>0){long gib=mem>>30;
   if(gib>=60)return 24576L<<20;else if(gib>=44)return 16384L<<20;else if(gib>=30)return 8192L<<20;
   long capped=(mem/4)&~((256L<<20)-1);return Math.clamp(capped,2048L<<20,6144L<<20);}
  return 8192L<<20;}
 public int SuffixPrefixOverlap(String hay,String needle){
  int max=Math.min(hay.length(),Math.max(0,needle.length()-1));int best=0;
  for(int len=1;len<=max;len++){int start=hay.length()-len;
   if(isBoundary(hay,start)&&isBoundary(needle,len)&&hay.substring(start).equals(needle.substring(0,len)))best=len;}
  return best;}
 static boolean isBoundary(String s,int i){return i<=0||i>=s.length()||!Character.isSurrogate(s.charAt(i));}
}
