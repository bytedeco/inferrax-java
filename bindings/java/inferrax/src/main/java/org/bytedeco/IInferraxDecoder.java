package org.bytedeco;
/** decoder.rs: greedy selection, speculative verification prefix. GreedyToken lives in IInferraxCodecs. */
public interface IInferraxDecoder {
 int GreedyToken(float[] logits);
 int VerifyPrefixLen(int[] predicted,int[] drafts);
 int MaxDraftTokensWindow();
}
