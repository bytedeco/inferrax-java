package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import java.util.*;
public final class ReplicaVision extends AbstractInferraxVision {
 public long Fnv1a64(byte[] bytes){long h=0xcbf29ce484222325L;for(byte b:bytes){h^=(b&0xffL);h*=0x100000001b3L;}return h;}
 public byte[] DecodeBase64(String input){
  java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream();
  long buf=0;int bits=0;
  for(int i=0;i<input.length();i++){char c=input.charAt(i);int v;
   if(c>='A'&&c<='Z')v=c-'A';else if(c>='a'&&c<='z')v=c-'a'+26;else if(c>='0'&&c<='9')v=c-'0'+52;
   else if(c=='+'||c=='-')v=62;else if(c=='/'||c=='_')v=63;
   else if(c=='='||c==' '||c=='\n'||c=='\r'||c=='\t')continue;
   else throw new IllegalArgumentException(String.format("invalid base64 byte: 0x%02x",(int)c));
   buf=(buf<<6)|v;bits+=6;if(bits>=8){bits-=8;out.write((int)((buf>>bits)&0xff));}}
  byte[] r=out.toByteArray();if(r.length==0)throw new IllegalArgumentException("empty base64 image payload");return r;}
 public int[] SmartResize(int height,int width,int factor,int minPx,int maxPx){
  if(height<=0||width<=0||factor<=0)throw new IllegalArgumentException("invalid image or factor dimensions");
  double hi=Math.max(height,width),lo=Math.min(height,width);
  if(hi/lo>200.0)throw new IllegalArgumentException(String.format("image aspect ratio %.1f exceeds 200:1 limit",hi/lo));
  double f=factor,hf=height,wf=width;
  long hb=(long)(Math.max(1,Math.round(hf/f)))*(long)factor;
  long wb=(long)(Math.max(1,Math.round(wf/f)))*(long)factor;
  if(hb*wb>maxPx){double beta=Math.sqrt((hf*wf)/maxPx);hb=(long)(Math.max(1,Math.floor(hf/beta/f)))*factor;wb=(long)(Math.max(1,Math.floor(wf/beta/f)))*factor;}
  else if(hb*wb<minPx){double beta=Math.sqrt(((double)minPx)/(hf*wf));hb=(long)(Math.max(1,Math.ceil(hf/f*beta)))*factor;wb=(long)(Math.max(1,Math.ceil(wf/f*beta)))*factor;}
  return new int[]{(int)hb,(int)wb};}
 public long[] MropeAxisBits(int[] section,boolean interleaved,int pairs){return AxisBits(section,interleaved,pairs);}
 static long[] AxisBits(int[] section,boolean interleaved,int pairs){
  if(section.length<3)throw new IllegalArgumentException("mrope section needs 3");
  int n=Math.clamp(pairs,0,64);byte[] axes=new byte[64];
  if(interleaved){for(int[] pr:new int[][]{{1,1},{2,2}}){int dim=pr[0],off=pr[1];int end=Math.min(Math.max(0,section[dim])*3,n);for(int idx=off;idx<end;idx+=3)axes[idx]=(byte)dim;}}
  else{int off=Math.min(Math.max(0,section[0]),n);for(int dim=1;dim<=2;dim++){int end=Math.min(off+Math.max(0,section[dim]),n);for(int i=off;i<end;i++)axes[i]=(byte)dim;off=end;}}
  long lo=0,hi=0;for(int i=0;i<n;i++){if(i<32)lo|=((long)axes[i])<<(2*i);else hi|=((long)axes[i])<<(2*(i-32));}return new long[]{lo,hi};}
 public Multimodal BuildMultimodal(int promptLen,Span[] spans,int mergeSize,int[] section,boolean interleaved,int rotaryPairs){
  return BuildMultimodalStatic(promptLen,spans,mergeSize,AxisBits(section,interleaved,rotaryPairs));}
 public static Multimodal BuildMultimodalStatic(int promptLen,Span[] spansIn,int mergeSize,long[] axis){
  if(spansIn.length==0)return new Multimodal(new int[0][],0,axis,spansIn);
  Span[] spans=spansIn.clone();Arrays.sort(spans,Comparator.comparingInt(Span::start));
  int merge=Math.max(1,mergeSize);
  ArrayList<int[]> pos=new ArrayList<>();
  int st=0,cur=0;
  for(Span sp:spans){
   int textLen=Math.max(0,sp.start()-st);
   for(int i=0;i<textLen;i++){pos.add(new int[]{cur,cur,cur});cur++;}
   int lt=Math.max(1,sp.gridThw()[0]),lh=Math.max(1,sp.gridThw()[1]/merge),lw=Math.max(1,sp.gridThw()[2]/merge);
   for(int ti=0;ti<lt;ti++)for(int hi=0;hi<lh;hi++)for(int wi=0;wi<lw;wi++)pos.add(new int[]{cur+ti,cur+hi,cur+wi});
   cur+=Math.max(lt,Math.max(lh,lw));st=sp.start()+sp.nTokens();}
  if(st<promptLen)for(int i=st;i<promptLen;i++){pos.add(new int[]{cur,cur,cur});cur++;}
  int ropeDelta=cur-promptLen;
  return new Multimodal(pos.toArray(new int[0][]),ropeDelta,axis,spans);}
 public long MaxImageFileBytes(){return 32L<<20;}
 public int DefaultMaxPixelsCap(){return 4194304;}
}
