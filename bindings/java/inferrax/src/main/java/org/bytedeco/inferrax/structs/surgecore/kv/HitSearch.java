package org.bytedeco.inferrax.structs.surgecore.kv;
/** Transpiled from Rust `vendor/surgecore/src/kv/search.rs` enum HitSearch (full field-for-field transpilation). */
public enum HitSearch {
 NoCache,
 Unitary,
 Hybrid, // Rust payload: Hybrid {                  full: Vec<u32>
 Other,
 FullFirst,
 Grouped
}
