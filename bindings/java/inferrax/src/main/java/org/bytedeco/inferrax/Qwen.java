package org.bytedeco.inferrax;
import java.util.List;
import org.bytedeco.inferrax.qwen.DeltaDims;
import org.bytedeco.inferrax.core.AbstractInferraxQwen;
import java.util.*;
public final class Qwen extends AbstractInferraxQwen {
 static RuntimeException err(){return ModuleSupport.Err();}
 public float[] RmsNorm(float[] x,float[] w,float eps,float offset){float[] o=new float[x.length];float[] in=x.clone();float[] ww=w.clone();int rc=NativeInferraxJNI.nbInferraxQwenRms(in,in.length,ww,eps,offset,o,o.length);if(rc!=o.length)throw err();return o;}
 public ConvolveResult Convolve(float[] x,float[] w,int kernel,float[] history){
  float[] out=new float[x.length];
  int keep=w.length-x.length; int histLen=history.length==0?keep:history.length;
  float[] histOut=new float[histLen];
  int rc=NativeInferraxJNI.nbInferraxQwenConvolve(x,x.length,w,w.length,kernel,history,history.length,histOut,histOut.length,out,out.length);
  if(rc<0) throw err();
  return new ConvolveResult(out,Arrays.copyOf(histOut,rc));
 }
 public DeltaStepResult DeltaStep(float[] memory,float[] q,float[] k,float[] vIn,float decay,float beta){
  float[] mem=memory.clone(); float[] v=vIn.clone();
  int rc=NativeInferraxJNI.nbInferraxQwenDeltaStep(mem,mem.length,q,q.length,k,k.length,v,v.length,decay,beta);
  if(rc!=0) throw err(); return new DeltaStepResult(mem,v);
 }
 public float[] Rotate(float[] xIn,int rotary,float theta,int pos){ float[] x=xIn.clone(); int rc=NativeInferraxJNI.nbInferraxQwenRotate(x,x.length,rotary,theta,pos); if(rc!=0)throw err(); return x; }
 public float[] SoftmaxVec(float[] xIn){ float[] x=xIn.clone(); int rc=NativeInferraxJNI.nbInferraxQwenSoftmaxInplace(x,x.length); if(rc!=0)throw err(); return x; }
 public SplitNextResult SplitNext(float[] packed,float[] ba,long nk,long nv,long dk,long dv){
  int qkvLen=(int)(2*nk*dk+nv*dv); int zLen=(int)(nv*dv); int nvv=(int)nv;
  float[] qkv=new float[qkvLen],z=new float[zLen],b=new float[nvv],a=new float[nvv];
  int rc=NativeInferraxJNI.nbInferraxQwenSplitNext(packed,packed.length,ba,ba.length,nk,nv,dk,dv,qkv,z,b,a);
  if(rc!=0) throw err(); return new SplitNextResult(qkv,z,b,a);
 }
 public boolean IsLinear(boolean hasTypes,String type,int index,long interval){
  int r=NativeInferraxJNI.nbInferraxQwenIsLinear(hasTypes?1:0,type,hasTypes&&type!=null?1:0,index,interval);
  if(r<0) throw err(); return r==1;
 }
 public long ResidentSpan(long bytes,long perToken){ long r=NativeInferraxJNI.nbInferraxQwenResidentSpan(bytes,perToken); if(r<0)throw err(); return r; }
 public boolean ResidentLinearEligible(String modelType,long indexerBudget,long nv,long dk,long dv,long kernel,boolean hasQkvz){
  return NativeInferraxJNI.nbInferraxQwenResidentLinearEligible(modelType,indexerBudget,nv,dk,dv,kernel,hasQkvz?1:0)==1;
 }
 public void ValidateDeltaDims(long nk,long nv,long dk,long dv){
  // Rust DeltaDims::new overflow/multiple checks performed via split/resident primitives; use exact replica logic through native span probe is insufficient,
  // so validate multiples here identically (native has no dedicated export).
  if(nk==0||nv%nk!=0) throw new IllegalArgumentException("linear value head count must be a multiple of key head count");
  try{ Math.multiplyExact(nk,dk); Math.multiplyExact(nv,dv); Math.multiplyExact(2, Math.addExact(Math.multiplyExact(nk,dk),Math.multiplyExact(nv,dv))); }
  catch(ArithmeticException e){ throw new IllegalArgumentException("tensor dimensions overflow"); }
 }
 public NextRoutesResult NextRoutes(int[] ids,float[] weights,int[] rowLens,int[] cursorsIn){
  int[] cursors=cursorsIn.clone();
  int cap=Math.max(4,(ids.length+1)*4);
  int[] out=new int[cap];
  int rc=NativeInferraxJNI.nbInferraxMlpNextRoutes(ids,ids.length,weights,rowLens,rowLens.length,cursors,out,cap);
  if(rc<0) throw err();
  List<RouteAssignment> list=new ArrayList<>();
  for(int i=0;i<rc;i++){ list.add(new RouteAssignment(out[i*4],out[i*4+1],out[i*4+2],Float.intBitsToFloat(out[i*4+3]))); }
  return new NextRoutesResult(list,cursors);
 }
 public int CompleteTriples(int[] planes){ int r=NativeInferraxJNI.nbInferraxMlpCompleteTriples(planes,planes.length); if(r<0)throw err(); return r; }
}
