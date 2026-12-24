package org.bytedeco.inferrax.core;
/** linear.rs / swiglu.rs / prefix.rs pure sizing and validation shared by both routes. */
public abstract class AbstractInferraxLinear implements IInferraxLinear {
 public boolean AllFinite(float[] values){for(float v:values)if(!Float.isFinite(v))return false;return true;}
 public void SwigluValidate(long total){if(total>16777216)throw new IllegalArgumentException("oversized SwiGLU output");}
 public long DeltaLogBytes(long nk,long dk,long heads,long dv,long span){
  if(!(span>=1&&span<=16))throw new IllegalArgumentException("invalid Delta verification span");
  long stride=3*nk*dk+heads*(2*dv+1);return span*stride*4;
 }
 public int DeltaRecordFits(long budget,long used,long nk,long dk,long heads,long dv,long span){
  long b=DeltaLogBytes(nk,dk,heads,dv,span);return b>budget-used?0:1;
 }
}
