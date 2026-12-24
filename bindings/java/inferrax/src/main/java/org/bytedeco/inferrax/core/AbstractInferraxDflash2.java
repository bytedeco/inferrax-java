package org.bytedeco.inferrax.core;
import java.util.ArrayList;
/** dflash2.rs pure oracles: cpu_topk selection and sharpness calibration (EWLS depth model itself is a backend primitive). */
public abstract class AbstractInferraxDflash2 implements IInferraxDflash2 {
 public TopkItem[] CpuTopk(float[] logits,int k){
  if(logits.length==0)throw new IllegalArgumentException("non-finite DFlash2 logits");
  for(float v:logits)if(!Float.isFinite(v))throw new IllegalArgumentException("non-finite DFlash2 logits");
  if(k<=0)throw new IllegalArgumentException("non-finite DFlash2 logits");
  ArrayList<TopkItem> top=new ArrayList<>();
  for(int id=0;id<logits.length;id++){
   float val=logits[id];
   if(top.size()<k||val>top.get(top.size()-1).value()||(val==top.get(top.size()-1).value()&&id<top.get(top.size()-1).id())){
    int pos=0;while(pos<top.size()&&(top.get(pos).value()>val||(top.get(pos).value()==val&&top.get(pos).id()<id)))pos++;
    if(pos<k){top.add(pos,new TopkItem(id,val));if(top.size()>k)top.remove(top.size()-1);}
   }
  }
  return top.toArray(new TopkItem[0]);
 }
 public float ObserveVerification(float sharp,float[] probs,int verified,int lastProposed,int accepted){
  for(float p:probs)if(!Float.isFinite(p))throw new IllegalArgumentException("non-finite");
  int m=Math.min(Math.min(Math.max(verified,0),Math.max(lastProposed,0)),Math.min(8,probs.length));
  if(m==0)return sharp;
  float cum=1,pred=0;
  for(int i=0;i<m;i++){cum*=(float)Math.pow(Math.clamp(probs[i],1e-6f,1f),sharp);pred+=cum;}
  float err=(pred-accepted)/(m+1f);
  return Math.clamp(sharp*(float)Math.exp(0.35f*err),0.5f,2.5f);
 }
}
