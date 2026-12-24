package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxLinear;
import org.bytedeco.inferrax.structs.linear.Layout;
import org.bytedeco.inferrax.structs.linear.attention.QsaShape;
import org.bytedeco.inferrax.structs.linear.attention.Shape;
import org.bytedeco.inferrax.structs.linear.prefill.PrefillMoeTile;
import java.util.*;
public final class TranspiledLinear extends AbstractInferraxLinear {
 public boolean AllFinite(float[] v){return NativeInferraxJNI.nbInferraxAllFinite(v,v.length)!=0;}
 public String MemoryStatsJson(){return NativeInferraxJNI.nbInferraxMemoryStatsJson();}
 public int PrefillMaxSlots(){return NativeInferraxJNI.nbInferraxPrefillMaxSlots();}
 public int PrefillOuterMax(){return NativeInferraxJNI.nbInferraxPrefillOuterMax();}
 public int MaxRoutedRows(){return NativeInferraxJNI.nbInferraxMaxRoutedRows();}
 public int MaxDepth(){return 48;}
 static RuntimeException err(){return TranspiledModuleSupport.Err();}
 public Layout LayoutChecked(long cols,long rows,int format,long bytes,long bits,long group,long scalesLen,long biasesLen){
  long[] io=new long[8]; float[] fo=new float[2];
  int rc=NativeInferraxJNI.nbInferraxLayoutChecked(cols,rows,format,bytes,bits,group,scalesLen,biasesLen,io,fo);
  if(rc!=0) throw err();
  Layout l=new Layout(); l.Cols=(int)io[0]; l.Bits=(int)io[1]; l.Group=(int)io[2]; l.Format=(int)io[3]; l.WeightStride=io[4]; l.ParamStride=io[5]; l.LaneTile=(int)io[6]; l.QuantFmt=(int)io[7]; l.SiluScale=fo[0]; l.TensorScale=fo[1]; return l;
 }
 public void StateValidate(Shape s,QsaShape qsa,float[] w){
  int rc=NativeInferraxJNI.nbInferraxStateValidate(s.Nk,s.Heads,s.Dk,s.Dv,s.Conv,s.Gate,s.Rotary,s.Pos,s.Eps,s.Theta,qsa.NHeads,qsa.HeadDim,qsa.CompressRatio,qsa.BlockTopk,w,w.length);
  if(rc!=0) throw err();
 }
 public float[] SwigluCpu(float[] gate,int width,int hidden,float[] up,float[] down,int outRows,float[] x){
  float[] o=new float[outRows];
  int rc=NativeInferraxJNI.nbInferraxSwigluCpu(gate,width,hidden,up,down,outRows,x,x.length,o,o.length);
  if(rc!=o.length) throw err(); return o;
 }
 public void SwigluValidate(long total){ int rc=NativeInferraxJNI.nbInferraxSwigluValidate(total); if(rc!=0) throw err(); }
 public long DeltaLogBytes(long nk,long dk,long heads,long dv,long span){ long r=NativeInferraxJNI.nbInferraxDeltaLogBytes(nk,dk,heads,dv,span); if(r<0) throw err(); return r; }
 public int DeltaRecordFits(long budget,long used,long nk,long dk,long heads,long dv,long span){ int r=NativeInferraxJNI.nbInferraxDeltaRecordFits(budget,used,nk,dk,heads,dv,span); if(r<0) throw err(); return r; }
 public SlotAssignment PrefillAssignSlots(int[] toks,int[] ranks,float[] wts,int[] offsets,int topK,int totalTokens){
  int n=toks.length; int needTok=Math.max(0,totalTokens*topK);
  int[] tokSlots=new int[needTok];
  int[] sortedTok=new int[n]; float[] sortedWt=new float[n];
  int[] tiles=new int[Math.max(4,n*4)]; int[] waveCounts=new int[Math.max(1,n)];
  long[] counts=new long[3];
  int rc=NativeInferraxJNI.nbInferraxPrefillAssignSlots(toks,ranks,wts,n,offsets,offsets.length,topK,totalTokens,tokSlots,sortedTok,sortedWt,tiles,tiles.length,waveCounts,waveCounts.length,counts);
  if(rc!=0) throw err();
  int waves=(int)counts[0],sorted=(int)counts[1],numTiles=(int)counts[2];
  PrefillMoeTile[] tileArr=new PrefillMoeTile[numTiles];
  for(int i=0;i<numTiles;i++){ PrefillMoeTile t=new PrefillMoeTile(); t.ExpertId=tiles[i*4]; t.SlotStart=tiles[i*4+1]; t.Len=tiles[i*4+2]; t.Pad=tiles[i*4+3]; tileArr[i]=t; }
  int[] wc=Arrays.copyOf(waveCounts,waves);
  return new SlotAssignment(tokSlots,Arrays.copyOf(sortedTok,sorted),Arrays.copyOf(sortedWt,sorted),tileArr,wc,wc.clone());
 }
 public long[] PrefillGroupPlan(int width,int hidden,int flags,long cacheBudget,long unique,long experts){
  long[] o=new long[5]; int rc=NativeInferraxJNI.nbInferraxPrefillGroupPlan(width,hidden,flags,cacheBudget,unique,experts,o); if(rc!=0) throw err(); return o;
 }
 public long[] PrefillOuterSlabs(long total){
  int cap=total<=0?1:(int)Math.min(Integer.MAX_VALUE,(total+24575)/24576+1);
  long[] o=new long[cap]; int rc=NativeInferraxJNI.nbInferraxPrefillOuterSlabs(total,o,cap); if(rc<0) throw err(); return Arrays.copyOf(o,rc);
 }
 public long PrefillCaptureWindow(long tokenCount,long capK){return NativeInferraxJNI.nbInferraxPrefillCaptureWindow(tokenCount,capK);}
 public int PrefillCaptureSlot(int[] capIds,int layer){return NativeInferraxJNI.nbInferraxPrefillCaptureSlot(capIds,capIds.length,layer);}
}
