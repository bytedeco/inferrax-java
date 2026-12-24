package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.surgecore.kv.Kind;
/** vendor/surgecore: kv/group cdiv+Kind codes, kv/pool pages_per_shard, engine/record zigzag varint, 128-bit chained page keys (deterministic SplitMix64 chain; upstream RandomState keys are per-core random so only equality semantics are portable). */
public interface IInferraxSurgecore {
 long Cdiv(long a,long b); int KindFromCode(int code,long windowOrChunk); int PagesPerShard(int numPages,int dp);
 byte[] PutVarint(long v); int VarintLen(long v); record NextResult(long value,int pos) {} NextResult NextI64(byte[] bytes,int pos);
 long[] PageKey(long parentLo,long parentHi,int[] tokens,long extraLo,long extraHi); long[] Chain(int[] tokens,int pageSize,long extraLo,long extraHi);
 int RecordVersion(); int RecordMinVersion();
}
