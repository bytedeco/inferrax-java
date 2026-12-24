package org.bytedeco.inferrax.transpiled;
import org.bytedeco.inferrax.api.AbstractInferraxUi;
public final class TranspiledUi extends AbstractInferraxUi {
 public int VisibleLen(String s){return NativeInferraxJNI.nbInferraxUiVisibleLen(s);}
 public String TruncateAnsi(String s,int m){return NativeInferraxJNI.nbInferraxUiTruncateAnsi(s,m);}
 public String FitAnsi(String s,int w){return NativeInferraxJNI.nbInferraxUiFitAnsi(s,w);}
 public String ClockHms(long s){return NativeInferraxJNI.nbInferraxUiClockHms(s);}
 public String FmtUptime(long s){return NativeInferraxJNI.nbInferraxUiFmtUptime(s);}
 public String FmtBytes(long b){return NativeInferraxJNI.nbInferraxUiFmtBytes(b);}
 public String FmtNum(long n){return NativeInferraxJNI.nbInferraxUiFmtNum(n);}
 public double ComputeTokS(int t,double e,double ttft,boolean has){return NativeInferraxJNI.nbInferraxUiComputeTokS(t,e,ttft,has?1:0);}
 public int[] SparklineLevels(double[] s,int m){int cap=Math.max(0,Math.min(m,s.length));if(s.length==0)cap=Math.min(m,16);int[] o=new int[Math.max(cap,1)];int rc=NativeInferraxJNI.nbInferraxUiSparklineLevels(s,s.length,m,o,o.length);if(rc<0)throw TranspiledModuleSupport.Err();return java.util.Arrays.copyOf(o,rc);}
 public int[] TermSize(){int[] o=new int[2];int rc=NativeInferraxJNI.nbInferraxUiTermSize(o,o.length);if(rc!=2)throw TranspiledModuleSupport.Err();return o;}
}
