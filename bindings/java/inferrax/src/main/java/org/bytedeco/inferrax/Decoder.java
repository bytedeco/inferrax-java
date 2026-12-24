package org.bytedeco.inferrax;
import org.bytedeco.inferrax.core.AbstractInferraxDecoder;
public final class Decoder extends AbstractInferraxDecoder {
 public int GreedyToken(float[] logits){return Codecs.GreedyToken(logits);}
 public int VerifyPrefixLen(int[] predicted,int[] drafts){int r=NativeInferraxJNI.nbInferraxVerifyPrefixLen(predicted,predicted.length,drafts,drafts.length);if(r<0)throw ModuleSupport.Err();return r;}
}
