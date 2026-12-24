package org.bytedeco.inferrax.core;
import java.util.List;
/** qwen.rs + qwen/mlp.rs + qwen/resident.rs */
public interface IInferraxQwen {
 float[] RmsNorm(float[] x,float[] w,float eps,float offset);
 record ConvolveResult(float[] X,float[] History){}
 ConvolveResult Convolve(float[] x,float[] w,int kernel,float[] history);
 record DeltaStepResult(float[] Memory,float[] V){}
 DeltaStepResult DeltaStep(float[] memory,float[] q,float[] k,float[] v,float decay,float beta);
 float[] Rotate(float[] x,int rotary,float theta,int pos);
 float[] SoftmaxVec(float[] x);
 record SplitNextResult(float[] Qkv,float[] Z,float[] B,float[] A){}
 SplitNextResult SplitNext(float[] packed,float[] ba,long nk,long nv,long dk,long dv);
 boolean IsLinear(boolean hasTypes,String type,int index,long interval);
 long ResidentSpan(long bytes,long perToken);
 boolean ResidentLinearEligible(String modelType,long indexerBudget,long nv,long dk,long dv,long kernel,boolean hasQkvz);
 void ValidateDeltaDims(long nk,long nv,long dk,long dv);
 // qwen/mlp.rs
 record RouteAssignment(int Expert,int Row,int Cursor,float Weight){}
 record NextRoutesResult(List<RouteAssignment> Assignments,int[] Cursors){}
 NextRoutesResult NextRoutes(int[] ids,float[] weights,int[] rowLens,int[] cursors);
 int CompleteTriples(int[] planes); // mutates in place, zeroing incomplete triples
}
