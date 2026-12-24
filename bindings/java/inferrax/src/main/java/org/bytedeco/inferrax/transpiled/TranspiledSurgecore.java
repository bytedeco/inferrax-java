package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.*;
import java.util.Arrays;
public final class TranspiledSurgecore extends AbstractInferraxSurgecore {
 public long Cdiv(long a,long b){return NativeInferraxJNI.nbInferraxSurgecoreCdiv(a,b);}
 public int KindFromCode(int code,long w){long r=NativeInferraxJNI.nbInferraxSurgecoreKindFromCode(code,w);return (int)r;}
 public int PagesPerShard(int n,int dp){int[] o=new int[1];int rc=NativeInferraxJNI.nbInferraxSurgecorePagesPerShard(n,dp,o,o.length);if(rc!=1)throw TranspiledModuleSupport.Err();return o[0];}
 public byte[] PutVarint(long v){byte[] o=new byte[10];int rc=NativeInferraxJNI.nbInferraxSurgecorePutVarint(v,o,o.length);if(rc<0)throw TranspiledModuleSupport.Err();return Arrays.copyOf(o,rc);}
 public int VarintLen(long v){return NativeInferraxJNI.nbInferraxVarintLen(v);}
 public NextResult NextI64(byte[] b,int pos){long[] o=new long[1];int np=NativeInferraxJNI.nbInferraxSurgecoreNextI64(b,b.length,pos,o);if(np<0)throw TranspiledModuleSupport.Err();return new NextResult(o[0],np);}
 public long[] PageKey(long plo,long phi,int[] toks,long elo,long ehi){long[] o=new long[2];int rc=NativeInferraxJNI.nbInferraxSurgecorePageKey(plo,phi,toks,toks.length,elo,ehi,o,o.length);if(rc!=2)throw TranspiledModuleSupport.Err();return o;}
 public long[] Chain(int[] toks,int ps,long elo,long ehi){int pages=toks.length/Math.max(1,ps);long[] o=new long[Math.max(2,pages*2)];int rc=NativeInferraxJNI.nbInferraxSurgecoreChain(toks,toks.length,ps,elo,ehi,o,o.length);if(rc<0)throw TranspiledModuleSupport.Err();return Arrays.copyOf(o,rc);}
 public int RecordVersion(){return NativeInferraxJNI.nbInferraxRecordVersion();}
 public int RecordMinVersion(){return NativeInferraxJNI.nbInferraxRecordMinVersion();}
}
