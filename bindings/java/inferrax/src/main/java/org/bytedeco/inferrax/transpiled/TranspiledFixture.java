package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.*;
public final class TranspiledFixture extends AbstractInferraxFixture {
 public IInferraxCodecs.FixtureData Fixture(int w,int h,int e){return TranspiledCodecs.Fixture(w,h,e);}
 public float MaxError(float[] o,float[] e){float r=NativeInferraxJNI.nbInferraxFixtureMaxError(o,e,o.length);if(Float.isNaN(r))throw TranspiledModuleSupport.Err();return r;}
}
