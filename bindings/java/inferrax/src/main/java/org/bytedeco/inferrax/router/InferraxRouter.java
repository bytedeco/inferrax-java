package org.bytedeco.inferrax.router;
import org.bytedeco.inferrax.api.*;
import org.bytedeco.inferrax.transpiled.*;
import org.bytedeco.inferrax.replica.*;
import org.bytedeco.pytorch.data.safetensors.router.SafetensorsRouter;
import java.nio.file.Path;
import java.util.*;
public final class InferraxRouter {
 public enum Backend{TRANSPILED,REPLICA}
 private static volatile Backend DEFAULT=Backend.TRANSPILED;
 private InferraxRouter(){}
 public static Backend GetDefaultBackend(){return DEFAULT;}
 public static void SetDefaultBackend(Backend b){DEFAULT=b==null?Backend.TRANSPILED:b;}
 public static SafetensorsRouter.Backend ToSafetensorsBackend(Backend b){return b==Backend.REPLICA?SafetensorsRouter.Backend.REPLICA_JAVACPP:SafetensorsRouter.Backend.TRANSPILED_RUST;}
 public static Backend FromSafetensorsBackend(SafetensorsRouter.Backend b){return b==SafetensorsRouter.Backend.REPLICA_JAVACPP?Backend.REPLICA:Backend.TRANSPILED;}
 public static SafetensorsRouter.Backend SafetensorsBackend(){return ToSafetensorsBackend(DEFAULT);}
 static boolean IsReplica(Backend be){return (be==null?DEFAULT:be)==Backend.REPLICA;}
 // ---- codecs (PascalCase) ----
 public static float Bf16ToF32(int b,Backend be){return IsReplica(be)?ReplicaCodecs.Bf16ToF32(b):TranspiledCodecs.Bf16ToF32(b);}
 public static int F32ToBf16(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToBf16(v):TranspiledCodecs.F32ToBf16(v);}
 public static int F32ToF16(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToF16(v):TranspiledCodecs.F32ToF16(v);}
 public static float F16ToF32(int b,Backend be){return IsReplica(be)?ReplicaCodecs.F16ToF32(b):TranspiledCodecs.F16ToF32(b);}
 public static int F32ToUe8m0Ceil(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToUe8m0Ceil(v):TranspiledCodecs.F32ToUe8m0Ceil(v);}
 public static float Ue8m0ToF32(int e,Backend be){return IsReplica(be)?ReplicaCodecs.Ue8m0ToF32(e):TranspiledCodecs.Ue8m0ToF32(e);}
 public static float Fp4E2m1ToF32(int c,Backend be){return IsReplica(be)?ReplicaCodecs.Fp4E2m1ToF32(c):TranspiledCodecs.Fp4E2m1ToF32(c);}
 public static int F32ToFp4E2m1(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToFp4E2m1(v):TranspiledCodecs.F32ToFp4E2m1(v);}
 public static float Fp8E4m3ToF32(int c,Backend be){return IsReplica(be)?ReplicaCodecs.Fp8E4m3ToF32(c):TranspiledCodecs.Fp8E4m3ToF32(c);}
 public static int F32ToFp8E4m3(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToFp8E4m3(v):TranspiledCodecs.F32ToFp8E4m3(v);}
 public static int GreedyToken(float[] l,Backend be){return IsReplica(be)?ReplicaCodecs.GreedyToken(l):TranspiledCodecs.GreedyToken(l);}
 public static float[] MoeReference(int w,int h,int e,int k,float[] r,byte[] p,float[] s,float[] in,Backend be){return IsReplica(be)?ReplicaCodecs.MoeReference(w,h,e,k,r,p,s,in):TranspiledCodecs.MoeReference(w,h,e,k,r,p,s,in);}
 public static long[] Layout(QuantFormat f,int r,int c,Backend be){return IsReplica(be)?ReplicaCodecs.Layout(f,r,c):TranspiledCodecs.Layout(f,r,c);}
 public static float[] SiluVec(float[] x,Backend be){return IsReplica(be)?ReplicaCodecs.SiluVec(x):TranspiledCodecs.SiluVec(x);}
 public static float[] Softmax(float[] x,Backend be){return IsReplica(be)?ReplicaCodecs.Softmax(x):TranspiledCodecs.Softmax(x);}
 public static float[] GroupedRmsNorm(float[] x,float[] o,float e,Backend be){return IsReplica(be)?ReplicaCodecs.GroupedRmsNorm(x,o,e):TranspiledCodecs.GroupedRmsNorm(x,o,e);}
 public static float[] HcMix(float[] n,float[] u,Backend be){return IsReplica(be)?ReplicaCodecs.HcMix(n,u):TranspiledCodecs.HcMix(n,u);}
 public static float[] HcInject(float[] r,float[] x,float[] l,Backend be){return IsReplica(be)?ReplicaCodecs.HcInject(r,x,l):TranspiledCodecs.HcInject(r,x,l);}
 public static float[] PleGate(float[] k,float[] q,float[] v,Backend be){return IsReplica(be)?ReplicaCodecs.PleGate(k,q,v):TranspiledCodecs.PleGate(k,q,v);}
 public static int[] RouteTopkIds(float[] l,int k,boolean n,Backend be){return IsReplica(be)?ReplicaCodecs.RouteTopkIds(l,k,n):TranspiledCodecs.RouteTopkIds(l,k,n);}
 public static float[] RouteTopkWeights(float[] l,int k,boolean n,Backend be){return IsReplica(be)?ReplicaCodecs.RouteTopkWeights(l,k,n):TranspiledCodecs.RouteTopkWeights(l,k,n);}
 public static float[] ShortconvPush(float[] w,int ke,int d,float[] h,int ch,float[] x,Backend be){return IsReplica(be)?ReplicaCodecs.ShortconvPush(w,ke,d,h,ch,x):TranspiledCodecs.ShortconvPush(w,ke,d,h,ch,x);}
 public static int[] LookaheadPropose(int[] h,int[] n,int c,int v,int[] d,Backend be){return IsReplica(be)?ReplicaCodecs.LookaheadPropose(h,n,c,v,d):TranspiledCodecs.LookaheadPropose(h,n,c,v,d);}
 public static IInferraxCodecs.FixtureData Fixture(int w,int h,int e,Backend be){return IsReplica(be)?ReplicaCodecs.Fixture(w,h,e):TranspiledCodecs.Fixture(w,h,e);}
 public static IInferraxCodecs Codecs(Backend be){return IsReplica(be)?new ReplicaCodecs.Instance():new TranspiledCodecs.Instance();}
 // ---- factories returning api interfaces directly (inheritance visible) ----
 public static IInferraxQuantMatrix QuantFromF32(QuantFormat f,int r,int c,float[] w){return QuantFromF32(f,r,c,w,DEFAULT);}
 public static IInferraxQuantMatrix QuantFromF32(QuantFormat f,int r,int c,float[] w,Backend be){return IsReplica(be)?ReplicaQuantMatrix.FromF32(f,r,c,w):TranspiledQuantMatrix.FromF32(f,r,c,w);}
 public static IInferraxQuantMatrix QuantFromBf16(QuantFormat f,int r,int c,byte[] b,Backend be){return IsReplica(be)?ReplicaQuantMatrix.FromBf16(f,r,c,b):TranspiledQuantMatrix.FromBf16(f,r,c,b);}
 public static IInferraxQuantMatrix QuantFromRawPlanes(QuantFormat f,int r,int c,byte[] d,byte[] s,float ts,Backend be){return IsReplica(be)?ReplicaQuantMatrix.FromRawPlanes(f,r,c,d,s,ts):TranspiledQuantMatrix.FromRawPlanes(f,r,c,d,s,ts);}
 // backward-compat nested aliases (deprecated, delegate to api types)
 public interface QuantMatrix extends IInferraxQuantMatrix {}
 public interface Checkpoint extends IInferraxCheckpoint {}
 public interface AutoCloseableScheduler extends IInferraxScheduler {}
 public static IInferraxCheckpoint OpenCheckpoint(Path dir){return OpenCheckpoint(dir,DEFAULT);}
 public static IInferraxCheckpoint OpenCheckpoint(Path dir,Backend be){
   if(IsReplica(be)){ try{return ReplicaCheckpoint.Open(dir);}catch(java.io.IOException e){throw new RuntimeException(e);} }
   return TranspiledCheckpoint.Open(dir); }
 public static IInferraxScheduler CreateScheduler(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int cap){return CreateScheduler(vocab,stop,ctx,maxSeq,budget,cap,DEFAULT);}
 public static IInferraxScheduler CreateScheduler(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int cap,Backend be){
   if(IsReplica(be)) return ReplicaScheduler.Create(vocab,stop,ctx,maxSeq,budget,cap);
   return TranspiledScheduler.Create(vocab,stop,ctx,maxSeq,budget,cap); }
}
