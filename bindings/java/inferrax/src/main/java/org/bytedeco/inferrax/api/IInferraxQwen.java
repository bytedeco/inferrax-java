package org.bytedeco.inferrax.api;
/** qwen.rs: RMSNorm with folded offset (weight+offset). */
public interface IInferraxQwen { float[] RmsNorm(float[] x,float[] w,float eps,float offset); }
