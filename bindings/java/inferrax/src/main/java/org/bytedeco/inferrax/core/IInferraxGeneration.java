package org.bytedeco.inferrax.core;
/** generation.rs: SIGINT bridge counters + CLI positive-arg parsing. */
public interface IInferraxGeneration {
 void RequestInterrupt(); void ClearInterrupt(); int SigintCount(); boolean InterruptRequested();
 int Positive(String name,String value,int max); boolean IsHelpFlag(String s);
}
