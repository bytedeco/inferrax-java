package org.bytedeco.inferrax.api;
import java.util.*;
public interface IInferraxScheduler extends AutoCloseable {
 record Feed(String Id,int[] Tokens,boolean Emit){}
 record Event(String Id,Integer Token,boolean Finished,String Error){}
 int Submit(String id,int[] toks,int maxNew); long[] SubmitWithCache(String id,int[] toks,int maxNew);
 List<Feed> Plan(); List<Event> Commit(Map<String,Integer> next); boolean Cancel(String id); boolean IsEmpty();
 String StatsJson(); void SetPrefixCapacity(int cap); void ClearPrefix();
 void Close(); default void close(){Close();}
}
