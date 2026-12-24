package org.bytedeco.inferrax.surgecore.engine.sched;
import org.bytedeco.inferrax.checkpoint.Entry;
/** Transpiled from Rust `vendor/surgecore/src/engine/sched/queue.rs` enum Queue (full field-for-field transpilation). */
public enum Queue {
 Fcfs, // Rust payload: Fcfs(VecDeque<Handle>)
 Priority, // Rust payload: Priority(Vec<Entry>, u64)
}
