package org.bytedeco.inferrax.experts;
import org.bytedeco.inferrax.linear.ExpertBuffer;
/** Transpiled from Rust `src/experts.rs` enum Payload (full field-for-field transpilation). */
public enum Payload {
 Host, // Rust payload: Host(Vec<u8>)
 Metal, // Rust payload: Metal(ExpertBuffer)
}
