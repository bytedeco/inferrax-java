package org.bytedeco.inferrax;
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
public final class Experts extends AbstractInferraxExperts {
 public SlruHandle NewSlru(long budget){long h=NativeInferraxJNI.nbInferraxSlruNew(budget);if(h==0)throw ModuleSupport.Err();return new Slru(h);}
 static final class Slru implements SlruHandle{
  long h; Slru(long h){this.h=h;} void check(){if(h==0)throw new IllegalStateException("closed");}
  public void Insert(long id,long bytes){check();NativeInferraxJNI.nbInferraxSlruInsert(h,id,bytes);}
  public void Touch(long id){check();NativeInferraxJNI.nbInferraxSlruTouch(h,id);}
  public void TouchScan(long id){check();NativeInferraxJNI.nbInferraxSlruTouchScan(h,id);}
  public boolean Contains(long id){check();return NativeInferraxJNI.nbInferraxSlruContains(h,id)!=0;}
  public String StatsJson(){check();return NativeInferraxJNI.nbInferraxSlruStatsJson(h);}
  public void Close(){if(h!=0){NativeInferraxJNI.nbInferraxSlruDelete(h);h=0;}}
 }
}
