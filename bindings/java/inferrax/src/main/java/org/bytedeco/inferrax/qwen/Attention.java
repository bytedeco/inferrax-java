package org.bytedeco.inferrax.qwen;
import org.bytedeco.inferrax.linear.Linear;
import org.bytedeco.inferrax.qwen.resident.Block;
/** Transpiled from Rust `src/qwen.rs` enum Attention: Linear{config:DeltaConfig,state:DeltaState}, Full{config:FullConfig,state:KvState}, Resident(resident::Block). */
public enum Attention { Linear, Full, Resident }
