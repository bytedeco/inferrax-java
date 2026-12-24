package org.bytedeco.inferrax.core;
/** qwen35.rs: norm_offset() from hybrid conv1d shapes [C,1,K]=1.0 / [C,K,1]=0.0. */
public interface IInferraxQwen35 { float NormOffset(int[][] layerConvShapes); }
