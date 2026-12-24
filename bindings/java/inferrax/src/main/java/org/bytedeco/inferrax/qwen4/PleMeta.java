package org.bytedeco.inferrax.qwen4;
import org.bytedeco.inferrax.linear.attention.CachedPleBindings;
/** Transpiled from Rust `src/qwen4.rs` struct PleMeta (full field-for-field transpilation). */
public final class PleMeta {
 /** Rust field type: `Vec<String>`. */ public String[] ShardNames;
 /** Rust field type: `Vec<Option<usize>>`. */ public Long[] ShardIds;
 /** Rust field type: `String`. */ public String KeyName;
 /** Rust field type: `Option<usize>`. */ public Long KeyId;
 /** Rust field type: `String`. */ public String ValueName;
 /** Rust field type: `Option<usize>`. */ public Long ValueId;
 /** Rust field type: `String`. */ public String NormKeyName;
 /** Rust field type: `Option<usize>`. */ public Long NormKeyId;
 /** Rust field type: `String`. */ public String NormQueryName;
 /** Rust field type: `Option<usize>`. */ public Long NormQueryId;
 /** Rust field type: `String`. */ public String NormConvName;
 /** Rust field type: `Option<usize>`. */ public Long NormConvId;
 /** Rust field type: `String`. */ public String ConvWName;
 /** Rust field type: `Option<usize>`. */ public Long ConvWId;
 /** Rust field type: `usize`. */ public long RowsPerShard;
 /** Rust field type: `usize`. */ public long HeadDim;
 /** Rust field type: `usize`. */ public long EmbedDim;
 /** Rust field type: `usize`. */ public long Kernel;
 /** Rust field type: `usize`. */ public long Dilation;
 /** Rust field type: `usize`. */ public long RingCap;
 /** Rust field type: `std::cell::Cell<Option<(u64, u64, CachedPleBindings)>>`. */ public org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.linear.attention.CachedPleBindings>> CachedBinding;
 public PleMeta(){}
 public PleMeta(String[] p0, Long[] p1, String p2, Long p3, String p4, Long p5, String p6, Long p7, String p8, Long p9, String p10, Long p11, String p12, Long p13, long p14, long p15, long p16, long p17, long p18, long p19, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.linear.attention.CachedPleBindings>> p20){
  this.ShardNames=p0;
  this.ShardIds=p1;
  this.KeyName=p2;
  this.KeyId=p3;
  this.ValueName=p4;
  this.ValueId=p5;
  this.NormKeyName=p6;
  this.NormKeyId=p7;
  this.NormQueryName=p8;
  this.NormQueryId=p9;
  this.NormConvName=p10;
  this.NormConvId=p11;
  this.ConvWName=p12;
  this.ConvWId=p13;
  this.RowsPerShard=p14;
  this.HeadDim=p15;
  this.EmbedDim=p16;
  this.Kernel=p17;
  this.Dilation=p18;
  this.RingCap=p19;
  this.CachedBinding=p20;
 }
 public String[] GetShardNames(){return ShardNames;} public void SetShardNames(String[] v){this.ShardNames=v;}
 public Long[] GetShardIds(){return ShardIds;} public void SetShardIds(Long[] v){this.ShardIds=v;}
 public String GetKeyName(){return KeyName;} public void SetKeyName(String v){this.KeyName=v;}
 public Long GetKeyId(){return KeyId;} public void SetKeyId(Long v){this.KeyId=v;}
 public String GetValueName(){return ValueName;} public void SetValueName(String v){this.ValueName=v;}
 public Long GetValueId(){return ValueId;} public void SetValueId(Long v){this.ValueId=v;}
 public String GetNormKeyName(){return NormKeyName;} public void SetNormKeyName(String v){this.NormKeyName=v;}
 public Long GetNormKeyId(){return NormKeyId;} public void SetNormKeyId(Long v){this.NormKeyId=v;}
 public String GetNormQueryName(){return NormQueryName;} public void SetNormQueryName(String v){this.NormQueryName=v;}
 public Long GetNormQueryId(){return NormQueryId;} public void SetNormQueryId(Long v){this.NormQueryId=v;}
 public String GetNormConvName(){return NormConvName;} public void SetNormConvName(String v){this.NormConvName=v;}
 public Long GetNormConvId(){return NormConvId;} public void SetNormConvId(Long v){this.NormConvId=v;}
 public String GetConvWName(){return ConvWName;} public void SetConvWName(String v){this.ConvWName=v;}
 public Long GetConvWId(){return ConvWId;} public void SetConvWId(Long v){this.ConvWId=v;}
 public long GetRowsPerShard(){return RowsPerShard;} public void SetRowsPerShard(long v){this.RowsPerShard=v;}
 public long GetHeadDim(){return HeadDim;} public void SetHeadDim(long v){this.HeadDim=v;}
 public long GetEmbedDim(){return EmbedDim;} public void SetEmbedDim(long v){this.EmbedDim=v;}
 public long GetKernel(){return Kernel;} public void SetKernel(long v){this.Kernel=v;}
 public long GetDilation(){return Dilation;} public void SetDilation(long v){this.Dilation=v;}
 public long GetRingCap(){return RingCap;} public void SetRingCap(long v){this.RingCap=v;}
 public org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.linear.attention.CachedPleBindings>> GetCachedBinding(){return CachedBinding;} public void SetCachedBinding(org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.Pair<Long, org.bytedeco.inferrax.linear.attention.CachedPleBindings>> v){this.CachedBinding=v;}
}
