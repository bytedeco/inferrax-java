package org.bytedeco.inferrax.api;
import org.json.JSONObject;
public abstract class AbstractInferraxScheduler implements IInferraxScheduler {
 public final JSONObject Stats(){ return new JSONObject(StatsJson()); }
 public final long[] SubmitImported(String id,int[] toks,int maxNew){ return SubmitWithCache(id,toks,maxNew); }
}
