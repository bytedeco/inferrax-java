
import org.bytedeco.inferrax.transpiled.*;
import org.bytedeco.inferrax.replica.*;
import org.bytedeco.inferrax.router.InferraxRouter;
import java.util.*;
public final class Common {
  static final Random R=new Random(20261224L);
  static float gauss(){ double u1=Math.max(1e-12,R.nextDouble()),u2=R.nextDouble(); return (float)(Math.sqrt(-2*Math.log(u1))*Math.cos(2*Math.PI*u2)); }
  static float[] mat(int n, float scale){ float[] w=new float[n]; for(int i=0;i<n;i++) w[i]=gauss()*scale; return w; }
  static void assertClose(String name,float a,float b,float eps){ if(!(Math.abs(a-b)<=eps)) throw new AssertionError(name+" transpiled="+a+" replica="+b+" diff="+(a-b)); }
  static void assertBits(String name,float a,float b){ if(Float.floatToRawIntBits(a)!=Float.floatToRawIntBits(b)) throw new AssertionError(name+" bits differ "+a+" vs "+b); }
  static void assertEq(String name,long a,long b){ if(a!=b) throw new AssertionError(name+" "+a+" != "+b); }
  static float maxAbsDiff(float[] a,float[] b){ float m=0; for(int i=0;i<a.length;i++) m=Math.max(m,Math.abs(a[i]-b[i])); return m; }
  static String hex(float[] a){ StringBuilder sb=new StringBuilder(); for(float v:a) sb.append(Integer.toHexString(Float.floatToRawIntBits(v))).append(' '); return sb.toString(); }
}
