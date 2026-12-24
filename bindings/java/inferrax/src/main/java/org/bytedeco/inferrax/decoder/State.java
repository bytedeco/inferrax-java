package org.bytedeco.inferrax.decoder;
import org.bytedeco.inferrax.mistral5.Mistral5;
import org.bytedeco.inferrax.qwen35.Qwen35;
import org.bytedeco.inferrax.qwen4.Qwen4;
/** Transpiled from Rust `src/decoder.rs` enum State (full field-for-field transpilation). */
public enum State {
 Qwen35, // Rust payload: Qwen35(Qwen35)
 Qwen4, // Rust payload: Qwen4(Qwen4)
 Mistral5, // Rust payload: Mistral5(Mistral5)
}
