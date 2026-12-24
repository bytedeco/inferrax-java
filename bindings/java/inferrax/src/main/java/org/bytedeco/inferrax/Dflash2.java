package org.bytedeco.inferrax;
import org.bytedeco.inferrax.decoder.State;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
public final class Dflash2 extends AbstractInferraxDflash2 {
 public TopkItem[] CpuTopk(float[] logits,int k){int[] ids=new int[k];float[] vs=new float[k];int rc=NativeInferraxJNI.nbInferraxDflash2CpuTopk(logits,logits.length,k,ids,vs,k);if(rc<0)throw ModuleSupport.Err();TopkItem[] r=new TopkItem[rc];for(int i=0;i<rc;i++)r[i]=new TopkItem(ids[i],vs[i]);return r;}
 public float ObserveVerification(float sharp,float[] probs,int verified,int lastProposed,int accepted){float r=NativeInferraxJNI.nbInferraxDflash2ObserveVerification(sharp,probs,probs.length,verified,lastProposed,accepted);if(Float.isNaN(r))throw ModuleSupport.Err();return r;}
 public DepthModelHandle NewDepthModel(int weightBits){long h=NativeInferraxJNI.nbInferraxDflash2DepthNew(weightBits);if(h==0)throw ModuleSupport.Err();return new Depth(h);}
 static final class Depth implements DepthModelHandle{
  long h; Depth(long h){this.h=h;}
  public void ObserveVerify(int v,int a,float ms){check();NativeInferraxJNI.nbInferraxDflash2DepthObserve(h,v,a,ms);}
  public float VerifyCostMs(int j){check();return NativeInferraxJNI.nbInferraxDflash2DepthVerifyCost(h,j);}
  public float RateTokPerMs(){check();return NativeInferraxJNI.nbInferraxDflash2DepthRate(h);}
  public float[] State(){check();float[] o=new float[26];int rc=NativeInferraxJNI.nbInferraxDflash2DepthState(h,o,o.length);if(rc!=o.length)throw ModuleSupport.Err();return o;}
  public int ChooseDepth(float[] probs,int minDrafts,float sharp,float draftMs){check();int r=NativeInferraxJNI.nbInferraxDflash2ChooseDepth(h,probs,probs.length,minDrafts,sharp,draftMs);if(r<0)throw ModuleSupport.Err();return r;}
  void check(){if(h==0)throw new IllegalStateException("closed");}
  public void Close(){if(h!=0){NativeInferraxJNI.nbInferraxDflash2DepthDelete(h);h=0;}}
 }
}
