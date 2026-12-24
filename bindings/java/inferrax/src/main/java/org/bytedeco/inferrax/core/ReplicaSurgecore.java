package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import java.io.*;
public final class ReplicaSurgecore extends AbstractInferraxSurgecore {
 public long Cdiv(long a,long b){if(b==0)return 0;return Math.floorDiv(a+b-1,b);}
 public int KindFromCode(int code,long w){return switch(code){case 0,1,2->code;default->-1;};}
 public int PagesPerShard(int numPages,int dp){int d=dp==0?1:dp;if(d<=1||numPages<=0||numPages%d!=0)return -1;return numPages/d;}
 public byte[] PutVarint(long v){ByteArrayOutputStream o=new ByteArrayOutputStream();long z=(v<<1)^(v>>63);while(true){int b=(int)(z&0x7f);z>>>=7;if(z!=0)o.write(b|0x80);else{o.write(b);break;}}return o.toByteArray();}
 public int VarintLen(long v){return PutVarint(v).length;}
 public NextResult NextI64(byte[] bytes,int pos){
  long z=0;int shift=0,p=pos;
  while(true){if(p>=bytes.length)throw new IllegalArgumentException("truncated varint stream");
   int b=bytes[p++]&0xff;if(shift>=64)throw new IllegalArgumentException("varint too long");
   z|=((long)(b&0x7f))<<shift;if((b&0x80)==0)return new NextResult((z>>>1)^-(z&1),p);shift+=7;}}
 static long splitmix(long x){long z=x+0x9e3779b97f4a7c15L;z=(z^(z>>>30))*0xbf58476d1ce4e5b9L;z=(z^(z>>>27))*0x94d049bb133111ebL;return z^(z>>>31);}
 public long[] PageKey(long plo,long phi,int[] toks,long elo,long ehi){
  long lo=splitmix(plo^0xa24baed4963ee407L),hi=splitmix(phi^0x9fb21c651e98df25L);
  lo=splitmix(lo^elo);hi=splitmix(hi^ehi);
  lo=splitmix(lo^(long)toks.length);hi=splitmix(hi^((long)toks.length*0x9e3779b97f4a7c15L));
  for(int t:toks){lo=splitmix(lo^(t&0xffffffffL));hi=splitmix(hi^(long)t);}
  if(lo==0&&hi==0)lo=1;return new long[]{lo,hi};}
 public long[] Chain(int[] toks,int ps,long elo,long ehi){
  if(ps<=0)return new long[0];
  int pages=toks.length/ps;long[] o=new long[pages*2];long plo=0,phi=0;
  for(int p=0;p<pages;p++){int[] page=java.util.Arrays.copyOfRange(toks,p*ps,(p+1)*ps);long[] k=PageKey(plo,phi,page,elo,ehi);o[p*2]=k[0];o[p*2+1]=k[1];plo=k[0];phi=k[1];}
  return o;}
 public int RecordVersion(){return 5;} public int RecordMinVersion(){return 4;}
}
