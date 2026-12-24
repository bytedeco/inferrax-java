package org.bytedeco.mistral5;
import org.bytedeco.qwen.Layer;
/** Transpiled from Rust `src/mistral5.rs` enum Engine (full field-for-field transpilation). */
public enum Engine {
 Gpu, // Rust payload: Gpu(Box<GpuMistral5>)
 Cpu, // Rust payload: Cpu(Vec<Layer>)
}
