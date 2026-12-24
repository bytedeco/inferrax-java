package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` enum HttpReadErr (full field-for-field transpilation). */
public enum HttpReadErr {
 Closed,
 BadRequest, // Rust payload: BadRequest(String)
 TooLarge, // Rust payload: TooLarge(String)
 Io
}
