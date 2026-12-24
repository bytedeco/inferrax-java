package org.bytedeco.inferrax.decoder;
import org.bytedeco.inferrax.mistral5.Mistral5;
import org.bytedeco.inferrax.mistral5.Mistral5PromptSnap;
import org.bytedeco.inferrax.qwen35.Qwen35;
import org.bytedeco.inferrax.qwen35.Qwen35PromptSnap;
import org.bytedeco.inferrax.qwen4.Qwen4;
import org.bytedeco.inferrax.qwen4.Qwen4PromptSnap;
/** Transpiled from Rust `src/decoder.rs` enum PromptSnapshot (full field-for-field transpilation). */
public enum PromptSnapshot {
 Mistral5, // Rust payload: Mistral5(Mistral5PromptSnap)
 Qwen4, // Rust payload: Qwen4(Qwen4PromptSnap)
 Qwen35, // Rust payload: Qwen35(Qwen35PromptSnap)
}
