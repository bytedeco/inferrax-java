package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.decoder.State;
import org.bytedeco.inferrax.dflash2.DepthModel;
import org.bytedeco.inferrax.surgecore.engine.Stats;
/** dflash2.rs: cpu_topk, DepthModel EWLS verify-cost + Dinkelbach choose_optimal_depth, sharp calibration, stats. */
public interface IInferraxDflash2 {
 record TopkItem(int id,float value) {} TopkItem[] CpuTopk(float[] logits,int k);
 record Stats(long calls,long ingestTokens,long draftedTokens,double totalMs,long weightBytes) {}
 float ObserveVerification(float sharp,float[] probs,int verified,int lastProposed,int accepted);
 interface DepthModelHandle extends AutoCloseable { void ObserveVerify(int verified,int accepted,float verifyMs); float VerifyCostMs(int j); float RateTokPerMs(); float[] State(); int ChooseDepth(float[] probs,int minDrafts,float sharp,float draftMs); void Close(); default void close(){Close();} }
 DepthModelHandle NewDepthModel(int weightBits);
}
