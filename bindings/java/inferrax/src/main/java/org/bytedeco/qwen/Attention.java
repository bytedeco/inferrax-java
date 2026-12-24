package org.bytedeco.qwen;
import org.bytedeco.linear.Linear;
import org.bytedeco.qwen.resident.Block;
/** Transpiled from Rust `src/qwen.rs` enum Attention: Linear{config:DeltaConfig,state:DeltaState}, Full{config:FullConfig,state:KvState}, Resident(resident::Block). */
public enum Attention { Linear, Full, Resident }
