package org.bytedeco.inferrax.core;
/** experts.rs shared cap: at most 512 resident expert entries (SLRU itself is a backend primitive). */
public abstract class AbstractInferraxExperts implements IInferraxExperts {
 public final int MaxResidentExperts(){return 512;}
}
