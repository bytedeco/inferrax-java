package org.bytedeco;
import org.bytedeco.server.StreamParser;
/** server.rs: total_memory_bytes (Linux /proc/meminfo; macOS hw.memsize upstream), default_expert_cache_bytes tiers, StreamParser suffix_prefix_overlap. */
public interface IInferraxServer {
 long TotalMemoryBytes(); long DefaultExpertCacheBytes(); int SuffixPrefixOverlap(String haystack,String needle);
}
