package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.AbstractInferraxDecoder;
public final class ReplicaDecoder extends AbstractInferraxDecoder {
 public int GreedyToken(float[] logits){return ReplicaCodecs.GreedyToken(logits);}
 public int VerifyPrefixLen(int[] predicted,int[] drafts){int n=Math.min(predicted.length,drafts.length);int i=0;while(i<n&&predicted[i]==drafts[i])i++;return i;}
}
