package org.bytedeco.inferrax.core;
import java.util.List;
import java.util.Map;
import org.bytedeco.inferrax.scheduler.CacheLookup;
import org.bytedeco.inferrax.scheduler.DraftStats;
import org.bytedeco.inferrax.scheduler.Event;
import org.bytedeco.inferrax.scheduler.PrefixCacheStats;
import org.bytedeco.inferrax.scheduler.SchedulerOptions;
import org.bytedeco.inferrax.surgecore.engine.Plan;
import org.bytedeco.inferrax.surgecore.engine.sched.TokenBudget;
import org.bytedeco.inferrax.surgecore.kv.Tokens;
import java.util.*;
public interface IInferraxScheduler extends AutoCloseable {
 record Feed(String Id,int[] Tokens,boolean Emit){}
 record Event(String Id,Integer Token,boolean Finished,String Error){}
 // scheduler.rs structs
 record CacheLookup(long CachedTokens,long MissLcp,long MissCachedLen){}
 record PrefixCacheStats(long Capacity,long Entries,long Hits,long Misses,long CachedTokensRead){}
 record DraftStats(long Verified,long Accepted,long Replayed){}
 record SchedulerOptions(long MaxSequences,long TokenBudget,long Lookahead,Long MaxModelLen,long PrefixCacheEntries){}
 int Submit(String id,int[] toks,int maxNew); long[] SubmitWithCache(String id,int[] toks,int maxNew);
 List<Feed> Plan(); List<Event> Commit(Map<String,Integer> next); boolean Cancel(String id); boolean IsEmpty();
 String StatsJson(); void SetPrefixCapacity(int cap); void ClearPrefix();
 void Close(); default void close(){Close();}
 // scheduler.rs multimodal_lcp: keys flattened [start,nTokens,hash]
 int MultimodalLcp(int[] toksA,long[] keysA,int[] toksB,long[] keysB);
 // scheduler.rs trim_entry_snapshots / select_prefill_checkpoints / build validation
 long[] TrimSnapshots(long[] positions,long maxKeep);
 long[] SelectPrefillCheckpoints(long[] raw,long cachedLen,long promptLen);
 void ValidateOptions(long maxSeq,long tokenBudget,long lookahead,boolean hasDflash,long maxDrafts);
 // scheduler/lookahead.rs counters: null result when no match
 int[] LookaheadCounters(int[] ids,int[] digits,long cap);
 // helpers
 default PrefixCacheStats PrefixStats(){ org.json.JSONObject o=new org.json.JSONObject(StatsJson()); return new PrefixCacheStats(o.optLong("capacity"),o.optLong("entries"),o.optLong("hits"),o.optLong("misses"),o.optLong("cached_tokens_read")); }
}
