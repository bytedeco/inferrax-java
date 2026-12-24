package org.bytedeco.inferrax.core;
/** fixture.rs max_error oracle: finite check plus 2e-4 + 1e-3|want| tolerance. Shared by both routes (transpiled overrides with the native oracle). */
public abstract class AbstractInferraxFixture implements IInferraxFixture {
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
