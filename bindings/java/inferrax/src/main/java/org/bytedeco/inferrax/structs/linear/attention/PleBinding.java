package org.bytedeco.inferrax.structs.linear.attention;
/** Transpiled from Rust `src/linear/attention.rs` enum PleBinding (full field-for-field transpilation). */
public enum PleBinding {
 Cached, // Rust payload: Cached(CachedPleBindings)
 Dynamic, // Rust payload: Dynamic {         key_proj: Matrix<'a>
 ValueProj,
 NormKeyBuf,
 NormQueryBuf,
 NormConvBuf,
 ConvWBuf
}
