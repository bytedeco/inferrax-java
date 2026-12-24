package org.bytedeco.inferrax.structs.mistral5;
/** Transpiled from Rust `src/mistral5.rs` enum Engine (full field-for-field transpilation). */
public enum Engine {
 Gpu, // Rust payload: Gpu(Box<GpuMistral5>)
 Cpu, // Rust payload: Cpu(Vec<Layer>)
}
