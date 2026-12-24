package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.vision.PromptMultimodal;
/** vision.rs: fnv1a_64, RFC4648 base64, HF smart_resize, MRoPE axis bits, PromptMultimodal 3D positions. */
public interface IInferraxVision {
 long Fnv1a64(byte[] bytes); byte[] DecodeBase64(String input); int[] SmartResize(int height,int width,int factor,int minPixels,int maxPixels);
 long[] MropeAxisBits(int[] section,boolean interleaved,int pairs);
 record Span(int start,int[] gridThw,int nTokens,int outHidden,long hash) {}
 record Multimodal(int[][] mropePositions,int ropeDelta,long[] axisBits,Span[] spans) {}
 Multimodal BuildMultimodal(int promptLen,Span[] spans,int mergeSize,int[] mropeSection,boolean interleaved,int rotaryPairs);
 long MaxImageFileBytes(); int DefaultMaxPixelsCap();
}
