package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxDecoder;
public final class TranspiledDecoder extends AbstractInferraxDecoder {
 public int GreedyToken(float[] logits){return TranspiledCodecs.GreedyToken(logits);}
 public int VerifyPrefixLen(int[] predicted,int[] drafts){int r=NativeInferraxJNI.nbInferraxVerifyPrefixLen(predicted,predicted.length,drafts,drafts.length);if(r<0)throw TranspiledModuleSupport.Err();return r;}
}
