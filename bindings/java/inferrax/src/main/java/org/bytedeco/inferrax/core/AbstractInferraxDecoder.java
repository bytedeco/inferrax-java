package org.bytedeco.inferrax.core;
/** Shared decoder behaviour: greedy is a backend primitive; verify-prefix length and draft window are pure index math shared by both routes. */
public abstract class AbstractInferraxDecoder implements IInferraxDecoder {
 public int VerifyPrefixLen(int[] predicted,int[] drafts){int n=Math.min(predicted.length,drafts.length);int i=0;while(i<n&&predicted[i]==drafts[i])i++;return i;}
 public final int MaxDraftTokensWindow(){return 15;}
}
