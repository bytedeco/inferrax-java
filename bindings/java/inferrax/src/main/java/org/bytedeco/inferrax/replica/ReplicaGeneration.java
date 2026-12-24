package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.AbstractInferraxGeneration;
import java.util.concurrent.atomic.*;
public final class ReplicaGeneration extends AbstractInferraxGeneration {
 private static final AtomicInteger SIGINT=new AtomicInteger(0);
 private static final AtomicBoolean FLAG=new AtomicBoolean(false);
 public void RequestInterrupt(){SIGINT.incrementAndGet();FLAG.set(true);}
 public void ClearInterrupt(){SIGINT.set(0);FLAG.set(false);}
 public int SigintCount(){return SIGINT.get();}
 public boolean InterruptRequested(){return FLAG.get();}
 public int Positive(String name,String value,int max){try{long n=Long.parseLong(value.trim());if(n>=1&&n<=max)return (int)n;}catch(Exception ignored){} throw new IllegalArgumentException(name+" must be between 1 and "+max);}
 public boolean IsHelpFlag(String s){return "-h".equals(s)||"--help".equals(s);}
}
