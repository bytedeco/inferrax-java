package org.bytedeco.inferrax.core;
import java.nio.file.Path;
import java.util.List;
import org.bytedeco.inferrax.surgecore.kv.Group;
import org.bytedeco.inferrax.core.AbstractInferraxLinear;
import org.bytedeco.inferrax.linear.Layout;
import org.bytedeco.inferrax.linear.attention.QsaShape;
import org.bytedeco.inferrax.linear.attention.Shape;
import org.bytedeco.inferrax.linear.prefill.PrefillMoeTile;
import java.nio.file.*;
import java.util.*;
public final class ReplicaLinear extends AbstractInferraxLinear {
 public boolean AllFinite(float[] v){for(float x:v)if(!Float.isFinite(x))return false;return true;}
 public String MemoryStatsJson(){
  long rss=0,peak=0;
  try{String[] f=Files.readString(Path.of("/proc/self/statm")).trim().split("\\s+");if(f.length>=2)rss=Long.parseLong(f[1])*4096;}catch(Exception ignored){}
  try{for(String line:Files.readAllLines(Path.of("/proc/self/status"))){if(line.startsWith("VmHWM:")){peak=Long.parseLong(line.substring(6).trim().split("\\s+")[0])*1024;break;}}}catch(Exception ignored){}
  if(peak==0)peak=rss;
  return "{\"phys_footprint_bytes\":"+rss+",\"phys_footprint_peak_bytes\":"+peak+",\"rss_peak_bytes\":"+peak+",\"metal_allocated_bytes\":0}";
 }
 public int PrefillMaxSlots(){return 8192;} public int PrefillOuterMax(){return 24576;} public int MaxRoutedRows(){return 16;} public int MaxDepth(){return 48;}
 static long prod(long a,long b){ try{return Math.multiplyExact(a,b);}catch(ArithmeticException e){throw new IllegalArgumentException("tensor dimensions overflow");} }
 public Layout LayoutChecked(long cols,long rows,int format,long bytes,long bits,long group,long scalesLen,long biasesLen){
  if(cols<=0||rows<=0||cols>0xffffffffL) throw new IllegalArgumentException("invalid linear shape ["+rows+", "+cols+"]");
  long size; if(format==0)size=4; else if(format==1||format==2)size=2; else throw new IllegalArgumentException("unsupported linear float dtype format "+format);
  long weightStride,paramStride;
  if(bits!=0){
   if(!(bits==2||bits==3||bits==4||bits==5||bits==6||bits==8)) throw new IllegalArgumentException("expected U32 affine weights with 2, 3, 4, 5, 6 or 8 bits");
   long rowBits=prod(cols,bits);
   if(rowBits%32!=0||group==0||cols%group!=0) throw new IllegalArgumentException("affine rows must contain complete U32 words and groups");
   long stride=cols/group*size;
   if(prod(rows,stride)!=scalesLen||scalesLen!=biasesLen) throw new IllegalArgumentException("affine scale or bias length does not match the groups");
   weightStride=rowBits/8; paramStride=stride;
  } else { weightStride=prod(cols,size); paramStride=0; }
  if(prod(rows,weightStride)!=bytes) throw new IllegalArgumentException("weight length does not match ["+rows+", "+cols+"]");
  Layout l=new Layout(); l.Cols=(int)cols; l.Bits=(int)bits; l.Group=(int)group; l.Format=format; l.WeightStride=weightStride; l.ParamStride=paramStride; l.SiluScale=0f; l.LaneTile=0; l.QuantFmt=0; l.TensorScale=1f; return l;
 }
 public void StateValidate(Shape s,QsaShape qsa,float[] w){
  if(!(s.Heads>=1&&s.Heads<=64)||s.Nk==0||s.Heads%s.Nk!=0||!(s.Dk>=1&&s.Dk<=256)||!(s.Dv>=1&&s.Dv<=256)||s.Conv>8||(s.Conv==0?s.Gate>2:s.Gate>1)||s.Rotary>s.Dk||s.Rotary%2!=0||(s.Conv==0&&s.Dk!=s.Dv)||s.Pos!=0||!Float.isFinite(s.Eps)||s.Eps<=0||!Float.isFinite(s.Theta)||s.Theta<=0)
   throw new IllegalArgumentException("invalid resident attention shape");
  if(qsa.BlockTopk>0){ if(s.Conv!=0||qsa.NHeads==0||qsa.NHeads>16||qsa.HeadDim==0||qsa.HeadDim>256||qsa.CompressRatio==0||qsa.BlockTopk>2048||s.Rotary>qsa.HeadDim) throw new IllegalArgumentException("invalid resident QSA shape"); }
  long qsaNorms=(s.Conv==0&&qsa.BlockTopk>0)?2L*qsa.HeadDim:0;
  long expected=s.Conv==0?(2L*s.Dk+qsaNorms):((2L*s.Nk*s.Dk+(long)s.Heads*s.Dv)*s.Conv+2L*s.Heads+s.Dv);
  if(w.length!=expected||!AllFinite(w)) throw new IllegalArgumentException("invalid resident attention weights");
 }
 static float sigmoid(float x){return 1f/(1f+(float)Math.exp(-x));}
 static float silu(float x){return x*sigmoid(x);}
 static void checkF(float[] a){for(int i=0;i<a.length;i++)if(!Float.isFinite(a[i]))throw new IllegalArgumentException("non-finite value at "+i+": "+a[i]);}
 public float[] SwigluCpu(float[] gate,int width,int hidden,float[] up,float[] down,int outRows,float[] x){
  if(width<=0||hidden<=0||outRows<=0||hidden>4194304||outRows>4194304) throw new IllegalArgumentException("invalid SwiGLU dimensions");
  if(gate.length!=width*(long)hidden||up.length!=width*(long)hidden||down.length!=hidden*(long)outRows) throw new IllegalArgumentException("invalid SwiGLU dimensions");
  if(x.length!=width) throw new IllegalArgumentException("invalid SwiGLU input");
  checkF(x); checkF(gate); checkF(up); checkF(down);
  float[] hid=new float[hidden];
  for(int i=0;i<hidden;i++){ float g=0,u=0; for(int j=0;j<width;j++){g+=gate[i*width+j]*x[j]; u+=up[i*width+j]*x[j];} hid[i]=silu(g)*u; }
  float[] res=new float[outRows];
  for(int i=0;i<outRows;i++){ float s=0; for(int j=0;j<hidden;j++) s+=down[i*hidden+j]*hid[j]; res[i]=s; }
  return res;
 }
 public void SwigluValidate(long total){ if(total>16777216) throw new IllegalArgumentException("oversized SwiGLU output"); }
 public long DeltaLogBytes(long nk,long dk,long heads,long dv,long span){
  if(!(span>=1&&span<=16)) throw new IllegalArgumentException("invalid Delta verification span");
  long stride=3*nk*dk+heads*(2*dv+1); return span*stride*4;
 }
 public int DeltaRecordFits(long budget,long used,long nk,long dk,long heads,long dv,long span){
  long b=DeltaLogBytes(nk,dk,heads,dv,span); return b>budget-used?0:1;
 }
 public SlotAssignment PrefillAssignSlots(int[] toks,int[] ranks,float[] wts,int[] offsets,int topK,int totalTokens){
  int experts=offsets.length-1;
  int[] slots=new int[Math.max(0,totalTokens*topK)]; Arrays.fill(slots,-1);
  List<PrefillMoeTile> allTiles=new ArrayList<>(); List<Integer> allTok=new ArrayList<>(),allWtBits=new ArrayList<>(); List<Float> allWt=new ArrayList<>();
  List<Integer> waveCounts=new ArrayList<>(),waveLens=new ArrayList<>();
  List<PrefillMoeTile> curTiles=new ArrayList<>(); List<Integer> curTok=new ArrayList<>(); List<Float> curWt=new ArrayList<>();
  int globalBase=0;
  for(int eid=0;eid<experts;eid++){
   int start=offsets[eid],end=offsets[eid+1];
   for(int cs=start;cs<end;cs+=64){
    int ce=Math.min(end,cs+64);
    if(curTok.size()+(ce-cs)>8192){
     globalBase+=curTok.size(); waveCounts.add(curTok.size()); waveLens.add(curTok.size());
     allTiles.addAll(curTiles); for(int t:curTok)allTok.add(t); allWt.addAll(curWt);
     curTiles.clear();curTok.clear();curWt.clear();
    }
    int slotStart=curTok.size(); int len=ce-cs;
    for(int idx=cs;idx<ce;idx++){ int tok=toks[idx]; int sl=curTok.size(); curTok.add(tok); curWt.add(wts[idx]); slots[tok*topK+ranks[idx]]=globalBase+sl; }
    PrefillMoeTile tile=new PrefillMoeTile(); tile.ExpertId=eid; tile.SlotStart=slotStart; tile.Len=len; tile.Pad=0; curTiles.add(tile);
   }
  }
  if(!curTiles.isEmpty()){ waveCounts.add(curTok.size()); waveLens.add(curTok.size()); allTiles.addAll(curTiles); for(int t:curTok)allTok.add(t); allWt.addAll(curWt); }
  int[] st=new int[allTok.size()]; float[] sw=new float[allWt.size()];
  for(int i=0;i<st.length;i++){st[i]=allTok.get(i); sw[i]=allWt.get(i);}
  int[] wc=new int[waveCounts.size()],wl=new int[waveLens.size()];
  for(int i=0;i<wc.length;i++){wc[i]=waveCounts.get(i); wl[i]=waveLens.get(i);}
  return new SlotAssignment(slots,st,sw,allTiles.toArray(new PrefillMoeTile[0]),wc,wl);
 }
 public long[] PrefillGroupPlan(int width,int hidden,int flags,long cacheBudget,long unique,long experts){
  long w=width,h=hidden; long gu=(flags&1)!=0?w*h/8*5:w*h/16*9; long dn=(flags&4)!=0?w*h/16*11:gu; long bpe=2*gu+dn;
  long maxPer=bpe>0?Math.max(1,Math.min(experts,(cacheBudget/4)/bpe)):experts;
  long groups=Math.max(1,(unique+maxPer-1)/maxPer);
  return new long[]{gu,dn,bpe,maxPer,groups};
 }
 public long[] PrefillOuterSlabs(long total){ List<Long> v=new ArrayList<>(); long rem=total; while(rem>0){long p=Math.min(rem,24576); v.add(p); rem-=p;} long[] o=new long[v.size()]; for(int i=0;i<o.length;i++)o[i]=v.get(i); return o; }
 public long PrefillCaptureWindow(long tokenCount,long capK){ return capK>0?Math.min(tokenCount,2048):0; }
 public int PrefillCaptureSlot(int[] capIds,int layer){ for(int i=0;i<capIds.length;i++) if(capIds[i]+1==layer) return i; return -1; }
}
