package org.bytedeco.inferrax.api;
/** experts.rs: two-segment SLRU (probation q0, protected q1=3/4 budget), ExpertStats. */
public interface IInferraxExperts {
 record Stats(long hits,long misses,long bytesRead,long evictions,long residentBytes,long probationBytes,long protectedBytes,int entries) {}
 interface SlruHandle extends AutoCloseable { void Insert(long id,long bytes); void Touch(long id); void TouchScan(long id); boolean Contains(long id); String StatsJson(); void Close(); default void close(){Close();} }
 SlruHandle NewSlru(long budgetBytes); int MaxResidentExperts();
}
