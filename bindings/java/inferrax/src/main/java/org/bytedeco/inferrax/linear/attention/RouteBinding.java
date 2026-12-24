package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.checkpoint.Matrix;
/** Transpiled from Rust `src/linear/attention.rs` enum RouteBinding (full field-for-field transpilation). */
public enum RouteBinding {
 Cached, // Rust payload: Cached(Rc<CachedRouteBindings>)
 Dynamic, // Rust payload: Dynamic {         attention: [Option<Matrix<'a>>; 5]
 AttentionLen,
 Mixers,
 Norms,
 NormBufs,
 Selector, // Rust payload: selector: Option<(usize, bool)>
}
