package org.bytedeco.inferrax.core;
import org.json.JSONObject;
/** scheduler.rs shared behaviour: stats JSON view, cache-submit alias, and stateless multimodal/snapshot/lookahead oracles delegated to the pure-Java oracle instance. */
public abstract class AbstractInferraxScheduler implements IInferraxScheduler {
 public final JSONObject Stats(){return new JSONObject(StatsJson());}
 public final long[] SubmitImported(String id,int[] toks,int maxNew){return SubmitWithCache(id,toks,maxNew);}
 public int MultimodalLcp(int[] toksA,long[] keysA,int[] toksB,long[] keysB){return ReplicaScheduler.Stateless().MultimodalLcp(toksA,keysA,toksB,keysB);}
 public long[] TrimSnapshots(long[] positions,long maxKeep){return ReplicaScheduler.Stateless().TrimSnapshots(positions,maxKeep);}
 public long[] SelectPrefillCheckpoints(long[] raw,long cachedLen,long promptLen){return ReplicaScheduler.Stateless().SelectPrefillCheckpoints(raw,cachedLen,promptLen);}
 public void ValidateOptions(long maxSeq,long tokenBudget,long lookahead,boolean hasDflash,long maxDrafts){ReplicaScheduler.Stateless().ValidateOptions(maxSeq,tokenBudget,lookahead,hasDflash,maxDrafts);}
 public int[] LookaheadCounters(int[] ids,int[] digits,long cap){return ReplicaScheduler.Stateless().LookaheadCounters(ids,digits,cap);}
}
