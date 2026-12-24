package org.bytedeco.inferrax.structs.experts;
/** Transpiled from Rust `src/experts.rs` enum State (full field-for-field transpilation). */
public enum State {
 Pending, // Rust payload: Pending(mpsc::Receiver<Loaded>)
 Ready, // Rust payload: Ready(Rc<Payload>)
 Failed, // Rust payload: Failed(String)
}
