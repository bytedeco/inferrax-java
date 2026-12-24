package org.bytedeco.inferrax.core;
/** generation.rs pure helpers: CLI positive-arg parsing (1..max) and help-flag recognition. Interrupt counters are backend state. */
public abstract class AbstractInferraxGeneration implements IInferraxGeneration {
 public int Positive(String name,String value,int max){
  try{long n=Long.parseLong(value.trim());if(n>=1&&n<=max)return (int)n;}catch(Exception ignored){}
  throw new IllegalArgumentException(name+" must be between 1 and "+max);
 }
 public boolean IsHelpFlag(String s){return "-h".equals(s)||"--help".equals(s);}
}
