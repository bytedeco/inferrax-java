package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.decoder.State;
import org.bytedeco.inferrax.linear.attention.prefix.DeltaLog;
import org.bytedeco.inferrax.linear.Layout;
import org.bytedeco.inferrax.linear.attention.QsaShape;
import org.bytedeco.inferrax.linear.attention.Shape;
import org.bytedeco.inferrax.linear.prefill.PrefillMoeTile;
/** linear.rs + linear/attention.rs + linear/attention/prefix.rs + linear/prefill.rs + linear/swiglu.rs */
public interface IInferraxLinear {
 boolean AllFinite(float[] values); String MemoryStatsJson();
 int PrefillMaxSlots(); int PrefillOuterMax(); int MaxRoutedRows(); int MaxDepth();
 // linear.rs Layout::checked (format 0=F32,1=F16,2=BF16; bits=0 => no affine)
 Layout LayoutChecked(long cols,long rows,int format,long bytes,long affineBits,long affineGroup,long scalesLen,long biasesLen);
 // linear/attention.rs State::new_with_qsa validation; throws IllegalArgumentException with Rust message
 void StateValidate(Shape shape,QsaShape qsa,float[] weights);
 // linear/swiglu.rs CPU oracle gate/up/down row-major; validates dims/finite, returns down output row
 float[] SwigluCpu(float[] gate,int width,int hidden,float[] up,float[] down,int outRows,float[] x);
 void SwigluValidate(long total); // >16777216 throws
 // linear/attention/prefix.rs DeltaLog sizing: stride=3*nk*dk+heads*(2*dv+1), bytes=span*stride*4, span 1..16
 long DeltaLogBytes(long nk,long dk,long heads,long dv,long span);
 int DeltaRecordFits(long budget,long used,long nk,long dk,long heads,long dv,long span); // 1 fits,0 not, throws on span
 // linear/prefill.rs + qwen4/prefill.rs wave assignment
 record SlotAssignment(int[] TokSlots,int[] SortedTok,float[] SortedWt,PrefillMoeTile[] Tiles,int[] WaveCounts,int[] WaveSortedLens){}
 SlotAssignment PrefillAssignSlots(int[] toks,int[] ranks,float[] wts,int[] offsets,int topK,int totalTokens);
 // returns [gu,downBytes,bytesPerExpert,maxExpPerGroup,numGroups]
 long[] PrefillGroupPlan(int width,int hidden,int flags,long cacheBudget,long unique,long experts);
 long[] PrefillOuterSlabs(long total);
 long PrefillCaptureWindow(long tokenCount,long capK);
 int PrefillCaptureSlot(int[] capIds,int layer); // -1 if none
}
