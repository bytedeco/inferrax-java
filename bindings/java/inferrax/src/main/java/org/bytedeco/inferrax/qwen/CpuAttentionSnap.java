package org.bytedeco.inferrax.qwen;
import org.bytedeco.inferrax.linear.Linear;
/** Transpiled from Rust `src/qwen.rs` enum CpuAttentionSnap (full field-for-field transpilation). */
public enum CpuAttentionSnap {
 Linear, // Rust payload: Linear { history: Vec<f32>
 Memory,
 Full, // Rust payload: Full { keys: Vec<f32>
 Values,
 QsaRawK,
 QsaBlockK
}
