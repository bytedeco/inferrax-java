package org.bytedeco.inferrax.mistral5;
import org.bytedeco.inferrax.linear.Linear;
/** Transpiled from Rust `src/mistral5.rs` enum Attention (full field-for-field transpilation). */
public enum Attention {
 Full, // Rust payload: Full(Kv)
 Linear, // Rust payload: Linear(Gdp)
}
