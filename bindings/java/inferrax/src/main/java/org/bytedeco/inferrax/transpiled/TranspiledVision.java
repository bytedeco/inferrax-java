package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.*;
import org.bytedeco.inferrax.replica.ReplicaVision;
import java.util.*;
public final class TranspiledVision extends AbstractInferraxVision {
 public long Fnv1a64(byte[] b){return NativeInferraxJNI.nbInferraxFnv1a64(b,b.length);}
 public byte[] DecodeBase64(String s){byte[] o=new byte[Math.max(1,(s.length()*3)/4+3)];int rc=NativeInferraxJNI.nbInferraxDecodeBase64(s,o,o.length);if(rc<0)throw TranspiledModuleSupport.Err();return Arrays.copyOf(o,rc);}
 public int[] SmartResize(int h,int w,int f,int minPx,int maxPx){int[] o=new int[2];int rc=NativeInferraxJNI.nbInferraxSmartResize(h,w,f,minPx,maxPx,o,o.length);if(rc!=2)throw TranspiledModuleSupport.Err();return o;}
 public long[] MropeAxisBits(int[] section,boolean interleaved,int pairs){long[] o=new long[2];int rc=NativeInferraxJNI.nbInferraxMropeAxisBits(section,section.length,interleaved?1:0,pairs,o,o.length);if(rc!=2)throw TranspiledModuleSupport.Err();return o;}
 public Multimodal BuildMultimodal(int promptLen,Span[] spans,int mergeSize,int[] section,boolean interleaved,int rotaryPairs){
   // Native has no build fn; transpiled route computes axis bits natively and positions via exact replica algorithm shared below (position generation is pure index math, identical in both routes by construction in shim? positions done in Java here via ReplicaVision algorithm to avoid divergence documented in class).
   long[] axis=MropeAxisBits(section,interleaved,rotaryPairs);
   return ReplicaVision.BuildMultimodalStatic(promptLen,spans,mergeSize,axis);
 }
 public long MaxImageFileBytes(){return NativeInferraxJNI.nbInferraxMaxImageFileBytes();}
 public int DefaultMaxPixelsCap(){return NativeInferraxJNI.nbInferraxDefaultMaxPixelsCap();}
}
