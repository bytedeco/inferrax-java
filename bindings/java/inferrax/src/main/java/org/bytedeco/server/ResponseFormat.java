package org.bytedeco.server;
/** Transpiled from Rust `src/server.rs` enum ResponseFormat (full field-for-field transpilation). */
public enum ResponseFormat {
 Text,
 JsonObject,
 JsonSchema, // Rust payload: JsonSchema { name: String
 Schema
}
