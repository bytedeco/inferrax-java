package org.bytedeco.inferrax.core;
/** ui.rs: ANSI visible_len/truncate/fit, clock/uptime/bytes/num formatting, tok/s, sparkline levels, term size. */
public interface IInferraxUi {
 int VisibleLen(String s); String TruncateAnsi(String s,int maxCols); String FitAnsi(String s,int width);
 String ClockHms(long epochSecs); String FmtUptime(long secs); String FmtBytes(long bytes); String FmtNum(long n);
 double ComputeTokS(int outputTokens,double elapsedMs,double ttftMs,boolean hasTtft);
 int[] SparklineLevels(double[] samples,int maxCols); int[] TermSize();
}
