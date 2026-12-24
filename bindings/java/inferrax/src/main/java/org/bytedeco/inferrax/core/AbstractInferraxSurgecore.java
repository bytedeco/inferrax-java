package org.bytedeco.inferrax.core;
/** vendor/surgecore pure oracles: cdiv, Kind codes, pages-per-shard, zigzag varint, record versions. PageKey chain is a backend primitive. */
public abstract class AbstractInferraxSurgecore implements IInferraxSurgecore {
 public long Cdiv(long a,long b){if(b==0)return 0;return Math.floorDiv(a+b-1,b);}
 public int KindFromCode(int code,long windowOrChunk){return switch(code){case 0,1,2->code;default->-1;};}
 public int PagesPerShard(int numPages,int dp){int d=dp==0?1:dp;if(d<=1||numPages<=0||numPages%d!=0)return -1;return numPages/d;}
 public byte[] PutVarint(long v){
  java.io.ByteArrayOutputStream o=new java.io.ByteArrayOutputStream();
  long z=(v<<1)^(v>>63);
  while(true){int b=(int)(z&0x7f);z>>>=7;if(z!=0)o.write(b|0x80);else{o.write(b);break;}}
  return o.toByteArray();
 }
 public int VarintLen(long v){return PutVarint(v).length;}
 public NextResult NextI64(byte[] bytes,int pos){
  long z=0;int shift=0,p=pos;
  while(true){
   if(p>=bytes.length)throw new IllegalArgumentException("truncated varint stream");
   int b=bytes[p++]&0xff;if(shift>=64)throw new IllegalArgumentException("varint too long");
   z|=((long)(b&0x7f))<<shift;if((b&0x80)==0)return new NextResult((z>>>1)^-(z&1),p);shift+=7;
  }
 }
 public int RecordVersion(){return 5;}
 public int RecordMinVersion(){return 4;}
}
