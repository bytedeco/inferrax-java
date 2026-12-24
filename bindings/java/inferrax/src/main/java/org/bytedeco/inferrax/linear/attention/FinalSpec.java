package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.checkpoint.Matrix;
/** Transpiled from Rust `src/linear/attention.rs` enum FinalSpec: Cached{bindings:CachedFinalBindings,head_last_only:bool,need_hidden:bool}, Dynamic{down:Matrix,up:Matrix,norm:Vec<f32>,norm_buf:LmHeadBuf,lm_head:Matrix,head_last_only:bool,need_hidden:bool}. */
public enum FinalSpec { Cached, Dynamic }
