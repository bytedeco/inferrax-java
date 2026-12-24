package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
public final class ReplicaFixture extends AbstractInferraxFixture {
 public IInferraxCodecs.FixtureData Fixture(int w,int h,int e){return ReplicaCodecs.Fixture(w,h,e);}
 public float MaxError(float[] output,float[] expected){
  if(output.length!=expected.length)throw new IllegalArgumentException("output length "+output.length+", expected "+expected.length);
  float maximum=0;
  for(int i=0;i<output.length;i++){float a=output[i],want=expected[i];
   if(!Float.isFinite(a)||!Float.isFinite(want))throw new IllegalArgumentException("output["+i+"] is nonfinite: got "+a+", expected "+want);
   float err=Math.abs(a-want);float tol=2e-4f+1e-3f*Math.abs(want);
   if(err>tol)throw new IllegalArgumentException("output["+i+"]: got "+a+", expected "+want+", error "+err+" exceeds "+tol);
   maximum=Math.max(maximum,err);}
  return maximum;
 }
}
