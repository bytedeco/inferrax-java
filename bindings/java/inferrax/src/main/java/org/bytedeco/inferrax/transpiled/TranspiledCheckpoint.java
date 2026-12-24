package org.bytedeco.inferrax.transpiled;
import java.nio.file.Path;
public final class TranspiledCheckpoint extends org.bytedeco.inferrax.api.AbstractInferraxCheckpoint {
 private long handle;
 private TranspiledCheckpoint(long h){handle=h;}
 public static TranspiledCheckpoint Open(Path dir){ return open(dir); }
 public static TranspiledCheckpoint open(Path dir){ long h=NativeInferraxJNI.nbInferraxCheckpointOpen(dir.toString()); if(h==0) throw new IllegalArgumentException("checkpoint open failed: "+NativeInferraxJNI.nbInferraxLastError()+" dir="+dir); return new TranspiledCheckpoint(h); }
 public static TranspiledCheckpoint open(String dir){ return open(Path.of(dir)); }
 private void check(){ if(handle==0) throw new IllegalStateException("closed"); }
 public String Summary(){check(); return NativeInferraxJNI.nbInferraxCheckpointSummary(handle);}
 public String TensorsJson(){check(); return NativeInferraxJNI.nbInferraxCheckpointTensorsJson(handle);}
 public String ConfigJson(){check(); return NativeInferraxJNI.nbInferraxCheckpointConfigJson(handle);}
 public String EosJson(){check(); return NativeInferraxJNI.nbInferraxCheckpointEosJson(handle);}
 public boolean Has(String n){check(); return NativeInferraxJNI.nbInferraxCheckpointHas(handle,n)==1;}
 public String ShapeJson(String n){check(); return NativeInferraxJNI.nbInferraxCheckpointShapeJson(handle,n);}
 public boolean IsEos(int t){check(); return NativeInferraxJNI.nbInferraxCheckpointIsEos(handle,t)==1;}
 public float[] Row(String base,int row){
   long[] d=MatrixDims(base,-1); int width=(int)d[1]; float[] o=new float[width];
   int n=NativeInferraxJNI.nbInferraxCheckpointRow(handle,base,row,o,o.length);
   if(n!=width) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public float[] Linear(String base,float[] x){
   long[] d=MatrixDims(base,-1); int rows=(int)d[0],width=(int)d[1];
   if(x.length!=width) throw new IllegalArgumentException(base+" expected width "+width+" got "+x.length);
   float[] o=new float[rows]; int n=NativeInferraxJNI.nbInferraxCheckpointLinear(handle,base,x,x.length,o,o.length);
   if(n!=rows) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public long[] MatrixDims(String base,int expert){
   check(); long[] o=new long[2]; int rc=NativeInferraxJNI.nbInferraxCheckpointMatrixDims(handle,base,expert,o);
   if(rc!=0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public void SetSharedCacheBytes(long b){check(); NativeInferraxJNI.nbInferraxCheckpointSetSharedCache(handle,b);}
 public long SharedCacheBytes(){check(); return NativeInferraxJNI.nbInferraxCheckpointSharedCacheBytes(handle);}
 public void SetExpertCacheBytes(long b){check(); NativeInferraxJNI.nbInferraxCheckpointSetExpertCache(handle,b);}
 public int PrefetchExpert(String base,int expert){check(); int rc=NativeInferraxJNI.nbInferraxCheckpointPrefetchExpert(handle,base,expert); if(rc!=0) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return rc;}
 public float[] ExpertLinear(String base,int expert,float[] x){
   long[] d=MatrixDims(base,expert); int rows=(int)d[0],width=(int)d[1];
   if(x.length!=width) throw new IllegalArgumentException(base+" expert "+expert+" expected width "+width+" got "+x.length);
   float[] o=new float[rows]; int n=NativeInferraxJNI.nbInferraxCheckpointExpert(handle,base,expert,x,x.length,o,o.length);
   if(n!=rows) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public String ExpertStatsJson(){check(); return NativeInferraxJNI.nbInferraxCheckpointExpertStatsJson(handle);}
 public String TextJson(){check(); return NativeInferraxJNI.nbInferraxCheckpointTextJson(handle);}
 public void SetKvFp16(boolean e){check(); NativeInferraxJNI.nbInferraxCheckpointSetKvFp16(handle,e?1:0);}
 public boolean KvFp16(){check(); return NativeInferraxJNI.nbInferraxCheckpointKvFp16(handle)==1;}
 public void SetTargetQuant(int ord){check(); NativeInferraxJNI.nbInferraxCheckpointSetTargetQuant(handle,ord);}
 public int TargetQuant(){check(); return NativeInferraxJNI.nbInferraxCheckpointTargetQuant(handle);}
 public boolean HasTargetQuant(){return TargetQuant()>=0;}
 public void SetQuantLmHead(boolean e){check(); NativeInferraxJNI.nbInferraxCheckpointSetQuantLmHead(handle,e?1:0);}
 public boolean QuantLmHead(){check(); return NativeInferraxJNI.nbInferraxCheckpointQuantLmHead(handle)==1;}
 public void SetActQuant(int ord){check(); NativeInferraxJNI.nbInferraxCheckpointSetActQuant(handle,ord);}
 public int ActQuant(){check(); return NativeInferraxJNI.nbInferraxCheckpointActQuant(handle);}
 public String MemoryStatsJson(){check(); return NativeInferraxJNI.nbInferraxCheckpointMemoryStatsJson(handle);}
 public long Handle(){return handle;}
 @Override public void Close(){ if(handle!=0){NativeInferraxJNI.nbInferraxCheckpointDelete(handle); handle=0;} }
 public void close(){Close();}
}
