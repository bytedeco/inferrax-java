package org.bytedeco;
import org.bytedeco.*;
public final class Fixture extends AbstractInferraxFixture {
 public IInferraxCodecs.FixtureData Fixture(int w,int h,int e){return Codecs.Fixture(w,h,e);}
 public float MaxError(float[] o,float[] e){float r=NativeInferraxJNI.nbInferraxFixtureMaxError(o,e,o.length);if(Float.isNaN(r))throw ModuleSupport.Err();return r;}
}
