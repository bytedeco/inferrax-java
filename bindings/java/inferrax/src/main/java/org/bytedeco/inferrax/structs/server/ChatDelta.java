package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` enum ChatDelta (full field-for-field transpilation). */
public enum ChatDelta {
 Thinking, // Rust payload: Thinking(String)
 Text, // Rust payload: Text(String)
 ToolCall, // Rust payload: ToolCall { name: String
 ArgumentsJson
}
