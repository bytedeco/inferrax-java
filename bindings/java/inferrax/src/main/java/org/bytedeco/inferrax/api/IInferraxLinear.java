package org.bytedeco.inferrax.api;
/** linear.rs (+attention/prefill): all_finite, process MemoryStats, prefill constants. */
public interface IInferraxLinear {
 boolean AllFinite(float[] values); String MemoryStatsJson();
 int PrefillMaxSlots(); int PrefillOuterMax(); int MaxRoutedRows();
}
