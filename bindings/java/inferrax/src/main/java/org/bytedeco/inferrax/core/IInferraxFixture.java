package org.bytedeco.inferrax.core;
/** fixture.rs: xorshift32 fixture generation (in IInferraxCodecs) + max_error with 2e-4+1e-3|want| tolerance. */
public interface IInferraxFixture {
 IInferraxCodecs.FixtureData Fixture(int width,int hidden,int experts);
 float MaxError(float[] output,float[] expected);
}
