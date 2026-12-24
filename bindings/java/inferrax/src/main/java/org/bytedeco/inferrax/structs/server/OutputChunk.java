package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` enum OutputChunk (full field-for-field transpilation). */
public enum OutputChunk {
 Thinking, // Rust payload: Thinking(String)
 Text, // Rust payload: Text(String)
 ToolCall, // Rust payload: ToolCall(ToolCall)
}
