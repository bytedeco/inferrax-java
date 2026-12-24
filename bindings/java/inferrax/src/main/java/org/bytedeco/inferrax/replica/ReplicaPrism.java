package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.AbstractInferraxPrism;
public final class ReplicaPrism extends AbstractInferraxPrism {
 public boolean BlockValid(int b){return b==512||b==1024||b==2048||b==4096;}
 public float[] SignedHadamard(float[] x,float[] signs,int block,boolean inverse){
  if(block<=0||x.length==0||x.length%block!=0)throw new IllegalArgumentException("invalid Hadamard block");
  if(signs.length<x.length)throw new IllegalArgumentException("Hadamard signs shorter than input");
  float[] v=x.clone(); float scale=(float)(1.0/Math.sqrt(block));
  for(int off=0;off<v.length;off+=block){
   if(!inverse)for(int i=0;i<block;i++)v[off+i]*=signs[off+i];
   for(int stride=1;stride<block;stride*=2){
    for(int base=off;base<off+block;base+=stride*2){
     for(int i=0;i<stride;i++){float a=v[base+i],b=v[base+stride+i];v[base+i]=a+b;v[base+stride+i]=a-b;}
    }
   }
   for(int i=0;i<block;i++){v[off+i]*=scale;if(inverse)v[off+i]*=signs[off+i];}
  }
  return v;
 }
}
