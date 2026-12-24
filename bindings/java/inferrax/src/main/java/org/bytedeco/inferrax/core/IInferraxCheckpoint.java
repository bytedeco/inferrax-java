package org.bytedeco.inferrax.core;
public interface IInferraxCheckpoint extends AutoCloseable {
 String Summary(); String TensorsJson(); String ConfigJson(); String EosJson(); boolean Has(String name);
 String ShapeJson(String name); boolean IsEos(int token); String TextJson();
 float[] Row(String base,int row); float[] Linear(String base,float[] x); long[] MatrixDims(String base,int expert);
 void SetSharedCacheBytes(long bytes); long SharedCacheBytes(); void SetExpertCacheBytes(long bytes);
 int PrefetchExpert(String base,int expert); float[] ExpertLinear(String base,int expert,float[] x); String ExpertStatsJson();
 void SetKvFp16(boolean enabled); boolean KvFp16(); void SetTargetQuant(int formatOrd); int TargetQuant(); boolean HasTargetQuant();
 void SetQuantLmHead(boolean enabled); boolean QuantLmHead(); void SetActQuant(int modeOrd); int ActQuant();
 boolean HasMistral5Mtp(); String MemoryStatsJson();
 void Close(); default void close(){Close();}
}
