package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` enum EngineMsg: Submit{id,prompt,checkpoints,multimodal,max_tokens,ack,tx}, EncodeImages{images}, Ack, Cancel{id}, Shutdown. */
public enum EngineMsg { Submit, EncodeImages, Ack, Cancel, Shutdown }
