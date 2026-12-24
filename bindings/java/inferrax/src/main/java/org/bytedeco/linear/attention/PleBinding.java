package org.bytedeco.linear.attention;
import org.bytedeco.checkpoint.Matrix;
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
