package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.decoder.State;
import org.bytedeco.inferrax.dflash2.DFlash2;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import java.util.*;
public final class ReplicaDflash2 extends AbstractInferraxDflash2 {
 public TopkItem[] CpuTopk(float[] logits,int k){
  if(logits.length==0)throw new IllegalArgumentException("non-finite DFlash2 logits");
  for(float v:logits)if(!Float.isFinite(v))throw new IllegalArgumentException("non-finite DFlash2 logits");
  if(k<=0)throw new IllegalArgumentException("non-finite DFlash2 logits");
  ArrayList<TopkItem> top=new ArrayList<>();
  for(int id=0;id<logits.length;id++){float val=logits[id];
   if(top.size()<k||val>top.get(top.size()-1).value()||(val==top.get(top.size()-1).value()&&id<top.get(top.size()-1).id())){
    int pos=0;while(pos<top.size()&&(top.get(pos).value()>val||(top.get(pos).value()==val&&top.get(pos).id()<id)))pos++;
    if(pos<k){top.add(pos,new TopkItem(id,val));if(top.size()>k)top.remove(top.size()-1);}}}
  return top.toArray(new TopkItem[0]);}
 public float ObserveVerification(float sharp,float[] probs,int verified,int lastProposed,int accepted){
  for(float p:probs)if(!Float.isFinite(p))throw new IllegalArgumentException("non-finite");
  int m=Math.min(Math.min(Math.max(verified,0),Math.max(lastProposed,0)),Math.min(8,probs.length));
  if(m==0)return sharp;
  float cum=1,pred=0;for(int i=0;i<m;i++){cum*=(float)Math.pow(Math.clamp(probs[i],1e-6f,1f),sharp);pred+=cum;}
  float err=(pred-accepted)/(m+1f);return Math.clamp(sharp*(float)Math.exp(0.35f*err),0.5f,2.5f);}
 public DepthModelHandle NewDepthModel(int weightBits){return new Depth(weightBits);}
 static final class Depth implements DepthModelHandle{
  float v0=5.3f,v1=1.08f,sW,sJ,sJ2,sY,sJy,emaToks=2.3f,emaMs,lastDraft;
  float[] emaV=new float[8],seenV=new float[8];
  Depth(int bits){float init=bits==4?1.05f:bits==8?1.25f:1.75f;lastDraft=init;emaMs=init+5.3f+1.08f*1.8f;
   float w=2,jm=2,jv=2;sW=w;sJ=w*jm;sJ2=w*(jm*jm+jv);sY=w*(v0+v1*jm);sJy=v0*sJ+v1*sJ2;}
  public void ObserveVerify(int verified,int accepted,float ms){
   if(!Float.isFinite(ms)||ms<=0.1f||ms>60) return;
   float j=verified,lin=v0+v1*j;
   if(ms<=Math.max(lin*1.75f,12f)){
    float d=0.92f;sW=sW*d+1;sJ=sJ*d+j;sJ2=sJ2*d+j*j;sY=sY*d+ms;sJy=sJy*d+j*ms;
    float det=sW*sJ2-sJ*sJ;
    if(det>0.25){float nv0=(sJ2*sY-sJ*sJy)/det,nv1=(sW*sJy-sJ*sY)/det;if(Float.isFinite(nv0)&&Float.isFinite(nv1)){v0=Math.clamp(nv0,0.5f,40f);v1=Math.clamp(nv1,0.02f,5f);}}
    if(verified<8){float prev=seenV[verified],wn=prev*0.85f+1;emaV[verified]=prev==0?ms:(emaV[verified]*prev*0.85f+ms)/wn;seenV[verified]=Math.min(wn,12f);}
    float toks=1+accepted,round=lastDraft+ms;emaToks=0.88f*emaToks+0.12f*toks;emaMs=0.88f*emaMs+0.12f*round;}}
  public float VerifyCostMs(int j){float lin=v0+v1*j;if(j>=0&&j<8&&seenV[j]>0){float a=seenV[j]/(seenV[j]+1.5f);return a*emaV[j]+(1-a)*lin;}return lin;}
  public float RateTokPerMs(){return Math.clamp(emaToks/Math.max(emaMs,0.5f),0.02f,2.5f);}
  public float[] State(){float[] o=new float[26];o[0]=v0;o[1]=v1;o[2]=emaToks;o[3]=emaMs;o[4]=lastDraft;o[5]=sW;o[6]=sJ;o[7]=sJ2;o[8]=sY;o[9]=sJy;System.arraycopy(emaV,0,o,10,8);System.arraycopy(seenV,0,o,18,8);return o;}
  public int ChooseDepth(float[] probs,int minDrafts,float sharp,float draftMs){
   for(float p:probs)if(!Float.isFinite(p))throw new IllegalArgumentException("non-finite");
   if(minDrafts<0)throw new IllegalArgumentException("invalid min_drafts");
   float rate=RateTokPerMs(),minStep=0.25f*v1;int bestJ=Math.min(minDrafts,probs.length);float bestVal=Float.NEGATIVE_INFINITY,cum=1,expected=1,curV=0;
   for(int j=0;j<=probs.length;j++){float base=VerifyCostMs(j);curV=j==0?base:Math.max(base,curV+minStep);
    if(j>0){cum*=(float)Math.pow(Math.clamp(probs[j-1],1e-6f,1f),sharp);expected+=cum;}
    if(j>=minDrafts){float val=expected-rate*(draftMs+curV);if(val>bestVal){bestVal=val;bestJ=j;}}}
   return bestJ;}
  public void Close(){}
 }
}
