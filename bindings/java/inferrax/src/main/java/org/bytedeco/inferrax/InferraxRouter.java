package org.bytedeco.inferrax;
import java.util.List;
import org.bytedeco.inferrax.core.ReplicaCheckpoint;
import org.bytedeco.inferrax.core.ReplicaCodecs;
import org.bytedeco.inferrax.core.ReplicaDecoder;
import org.bytedeco.inferrax.core.ReplicaDflash2;
import org.bytedeco.inferrax.core.ReplicaExperts;
import org.bytedeco.inferrax.core.ReplicaFixture;
import org.bytedeco.inferrax.core.ReplicaGeneration;
import org.bytedeco.inferrax.core.ReplicaLinear;
import org.bytedeco.inferrax.core.ReplicaMistral5;
import org.bytedeco.inferrax.core.ReplicaPrism;
import org.bytedeco.inferrax.core.ReplicaQuant;
import org.bytedeco.inferrax.core.ReplicaQuantMatrix;
import org.bytedeco.inferrax.core.ReplicaQwen;
import org.bytedeco.inferrax.core.ReplicaQwen35;
import org.bytedeco.inferrax.core.ReplicaQwen4;
import org.bytedeco.inferrax.core.ReplicaScheduler;
import org.bytedeco.inferrax.core.ReplicaServer;
import org.bytedeco.inferrax.core.ReplicaSurgecore;
import org.bytedeco.inferrax.core.ReplicaUi;
import org.bytedeco.inferrax.core.ReplicaVision;
import org.bytedeco.inferrax.linear.Layout;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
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
 public static float Bf16ToF32(int b,Backend be){return IsReplica(be)?ReplicaCodecs.Bf16ToF32(b):Codecs.Bf16ToF32(b);}
 public static int F32ToBf16(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToBf16(v):Codecs.F32ToBf16(v);}
 public static int F32ToF16(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToF16(v):Codecs.F32ToF16(v);}
 public static float F16ToF32(int b,Backend be){return IsReplica(be)?ReplicaCodecs.F16ToF32(b):Codecs.F16ToF32(b);}
 public static int F32ToUe8m0Ceil(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToUe8m0Ceil(v):Codecs.F32ToUe8m0Ceil(v);}
 public static float Ue8m0ToF32(int e,Backend be){return IsReplica(be)?ReplicaCodecs.Ue8m0ToF32(e):Codecs.Ue8m0ToF32(e);}
 public static float Fp4E2m1ToF32(int c,Backend be){return IsReplica(be)?ReplicaCodecs.Fp4E2m1ToF32(c):Codecs.Fp4E2m1ToF32(c);}
 public static int F32ToFp4E2m1(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToFp4E2m1(v):Codecs.F32ToFp4E2m1(v);}
 public static float Fp8E4m3ToF32(int c,Backend be){return IsReplica(be)?ReplicaCodecs.Fp8E4m3ToF32(c):Codecs.Fp8E4m3ToF32(c);}
 public static int F32ToFp8E4m3(float v,Backend be){return IsReplica(be)?ReplicaCodecs.F32ToFp8E4m3(v):Codecs.F32ToFp8E4m3(v);}
 public static int GreedyToken(float[] l,Backend be){return IsReplica(be)?ReplicaCodecs.GreedyToken(l):Codecs.GreedyToken(l);}
 public static float[] MoeReference(int w,int h,int e,int k,float[] r,byte[] p,float[] s,float[] in,Backend be){return IsReplica(be)?ReplicaCodecs.MoeReference(w,h,e,k,r,p,s,in):Codecs.MoeReference(w,h,e,k,r,p,s,in);}
 public static long[] Layout(QuantFormat f,int r,int c,Backend be){return IsReplica(be)?ReplicaCodecs.Layout(f,r,c):Codecs.Layout(f,r,c);}
 public static float[] SiluVec(float[] x,Backend be){return IsReplica(be)?ReplicaCodecs.SiluVec(x):Codecs.SiluVec(x);}
 public static float[] Softmax(float[] x,Backend be){return IsReplica(be)?ReplicaCodecs.Softmax(x):Codecs.Softmax(x);}
 public static float[] GroupedRmsNorm(float[] x,float[] o,float e,Backend be){return IsReplica(be)?ReplicaCodecs.GroupedRmsNorm(x,o,e):Codecs.GroupedRmsNorm(x,o,e);}
 public static float[] HcMix(float[] n,float[] u,Backend be){return IsReplica(be)?ReplicaCodecs.HcMix(n,u):Codecs.HcMix(n,u);}
 public static float[] HcInject(float[] r,float[] x,float[] l,Backend be){return IsReplica(be)?ReplicaCodecs.HcInject(r,x,l):Codecs.HcInject(r,x,l);}
 public static float[] PleGate(float[] k,float[] q,float[] v,Backend be){return IsReplica(be)?ReplicaCodecs.PleGate(k,q,v):Codecs.PleGate(k,q,v);}
 public static int[] RouteTopkIds(float[] l,int k,boolean n,Backend be){return IsReplica(be)?ReplicaCodecs.RouteTopkIds(l,k,n):Codecs.RouteTopkIds(l,k,n);}
 public static float[] RouteTopkWeights(float[] l,int k,boolean n,Backend be){return IsReplica(be)?ReplicaCodecs.RouteTopkWeights(l,k,n):Codecs.RouteTopkWeights(l,k,n);}
 public static float[] ShortconvPush(float[] w,int ke,int d,float[] h,int ch,float[] x,Backend be){return IsReplica(be)?ReplicaCodecs.ShortconvPush(w,ke,d,h,ch,x):Codecs.ShortconvPush(w,ke,d,h,ch,x);}
 public static int[] LookaheadPropose(int[] h,int[] n,int c,int v,int[] d,Backend be){return IsReplica(be)?ReplicaCodecs.LookaheadPropose(h,n,c,v,d):Codecs.LookaheadPropose(h,n,c,v,d);}
 public static IInferraxCodecs.FixtureData Fixture(int w,int h,int e,Backend be){return IsReplica(be)?ReplicaCodecs.Fixture(w,h,e):Codecs.Fixture(w,h,e);}
 public static IInferraxCodecs Codecs(Backend be){return IsReplica(be)?new ReplicaCodecs.Instance():new Codecs.Instance();}
 // ---- factories returning api interfaces directly (inheritance visible) ----
 public static IInferraxQuantMatrix QuantFromF32(QuantFormat f,int r,int c,float[] w){return QuantFromF32(f,r,c,w,DEFAULT);}
 public static IInferraxQuantMatrix QuantFromF32(QuantFormat f,int r,int c,float[] w,Backend be){return IsReplica(be)?org.bytedeco.inferrax.core.ReplicaQuantMatrix.FromF32(f,r,c,w):org.bytedeco.inferrax.QuantMatrix.FromF32(f,r,c,w);}
 public static IInferraxQuantMatrix QuantFromBf16(QuantFormat f,int r,int c,byte[] b,Backend be){return IsReplica(be)?org.bytedeco.inferrax.core.ReplicaQuantMatrix.FromBf16(f,r,c,b):org.bytedeco.inferrax.QuantMatrix.FromBf16(f,r,c,b);}
 public static IInferraxQuantMatrix QuantFromRawPlanes(QuantFormat f,int r,int c,byte[] d,byte[] s,float ts,Backend be){return IsReplica(be)?org.bytedeco.inferrax.core.ReplicaQuantMatrix.FromRawPlanes(f,r,c,d,s,ts):org.bytedeco.inferrax.QuantMatrix.FromRawPlanes(f,r,c,d,s,ts);}
 // backward-compat nested aliases (deprecated, delegate to api types)
 public interface QuantMatrix extends IInferraxQuantMatrix {}
 public interface Checkpoint extends IInferraxCheckpoint {}
 public interface AutoCloseableScheduler extends IInferraxScheduler {}
 public static IInferraxCheckpoint OpenCheckpoint(Path dir){return OpenCheckpoint(dir,DEFAULT);}
 public static IInferraxCheckpoint OpenCheckpoint(Path dir,Backend be){
   if(IsReplica(be)){ try{return org.bytedeco.inferrax.core.ReplicaCheckpoint.Open(dir);}catch(java.io.IOException e){throw new RuntimeException(e);} }
   return org.bytedeco.inferrax.Checkpoint.Open(dir); }
 public static IInferraxScheduler CreateScheduler(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int cap){return CreateScheduler(vocab,stop,ctx,maxSeq,budget,cap,DEFAULT);}
 public static IInferraxScheduler CreateScheduler(int vocab,List<Integer> stop,long ctx,int maxSeq,int budget,int cap,Backend be){
   if(IsReplica(be)) return ReplicaScheduler.Create(vocab,stop,ctx,maxSeq,budget,cap);
   return Scheduler.Create(vocab,stop,ctx,maxSeq,budget,cap); }

 // ---- full-module routes (round 2): decoder/generation/linear/prism/qwen/qwen35/qwen4/fixture/quant/mistral5/dflash2/experts/vision/ui/server/surgecore ----
 public static IInferraxDecoder Decoder(Backend be){return IsReplica(be)?new ReplicaDecoder():new Decoder();}
 public static IInferraxGeneration Generation(Backend be){return IsReplica(be)?new ReplicaGeneration():new Generation();}
 public static IInferraxLinear Linear(Backend be){return IsReplica(be)?new ReplicaLinear():new Linear();}
 public static IInferraxPrism Prism(Backend be){return IsReplica(be)?new ReplicaPrism():new Prism();}
 public static IInferraxQwen Qwen(Backend be){return IsReplica(be)?new ReplicaQwen():new Qwen();}
 public static IInferraxQwen35 Qwen35(Backend be){return IsReplica(be)?new ReplicaQwen35():new Qwen35();}
 public static IInferraxQwen4 Qwen4(Backend be){return IsReplica(be)?new ReplicaQwen4():new Qwen4();}
 public static IInferraxFixture FixtureModule(Backend be){return IsReplica(be)?new ReplicaFixture():new Fixture();}
 public static IInferraxQuant Quant(Backend be){return IsReplica(be)?new ReplicaQuant():new Quant();}
 public static IInferraxMistral5 Mistral5(Backend be){return IsReplica(be)?new ReplicaMistral5():new Mistral5();}
 public static IInferraxDflash2 Dflash2(Backend be){return IsReplica(be)?new ReplicaDflash2():new Dflash2();}
 public static IInferraxExperts Experts(Backend be){return IsReplica(be)?new ReplicaExperts():new Experts();}
 public static IInferraxVision Vision(Backend be){return IsReplica(be)?new ReplicaVision():new Vision();}
 public static IInferraxUi Ui(Backend be){return IsReplica(be)?new ReplicaUi():new Ui();}
 public static IInferraxServer Server(Backend be){return IsReplica(be)?new ReplicaServer():new Server();}
 public static IInferraxSurgecore Surgecore(Backend be){return IsReplica(be)?new ReplicaSurgecore():new Surgecore();}
 public static IInferraxDecoder Decoder(){return Decoder(DEFAULT);}
 public static IInferraxGeneration Generation(){return Generation(DEFAULT);}
 public static IInferraxLinear Linear(){return Linear(DEFAULT);}
 public static IInferraxPrism Prism(){return Prism(DEFAULT);}
 public static IInferraxQwen Qwen(){return Qwen(DEFAULT);}
 public static IInferraxQwen35 Qwen35(){return Qwen35(DEFAULT);}
 public static IInferraxQwen4 Qwen4(){return Qwen4(DEFAULT);}
 public static IInferraxFixture FixtureModule(){return FixtureModule(DEFAULT);}
 public static IInferraxQuant Quant(){return Quant(DEFAULT);}
 public static IInferraxMistral5 Mistral5(){return Mistral5(DEFAULT);}
 public static IInferraxDflash2 Dflash2(){return Dflash2(DEFAULT);}
 public static IInferraxExperts Experts(){return Experts(DEFAULT);}
 public static IInferraxVision Vision(){return Vision(DEFAULT);}
 public static IInferraxUi Ui(){return Ui(DEFAULT);}
 public static IInferraxServer Server(){return Server(DEFAULT);}
 public static IInferraxSurgecore Surgecore(){return Surgecore(DEFAULT);}
}
