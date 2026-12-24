package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/group.rs` enum Kind (full field-for-field transpilation). */
public enum Kind {
 Full,
 Sliding, // Rust payload: Sliding(i64)
 Chunked, // Rust payload: Chunked(i64)
}
