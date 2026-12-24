package org.bytedeco.inferrax.core;
/** ui.rs ANSI-visible formatting, clock/uptime/bytes/number formatting, tok/s, sparkline levels and terminal size (env COLUMNS/LINES fallback 116x34). */
public abstract class AbstractInferraxUi implements IInferraxUi {
 public int VisibleLen(String s){
  int len=0;
  for(int i=0;i<s.length();){
   char c=s.charAt(i);
   if(c=='\u001b'&&i+1<s.length()&&s.charAt(i+1)=='['){i+=2;while(i<s.length()){char nc=s.charAt(i++);if(nc>='@'&&nc<='~')break;}}
   else{len++;i++;}
  }
  return len;
 }
 public String TruncateAnsi(String s,int maxCols){
  if(VisibleLen(s)<=maxCols)return s;if(maxCols<=0)return "";
  StringBuilder out=new StringBuilder();int vis=0;boolean has=false;int limit=maxCols-1;
  for(int i=0;i<s.length();){
   char c=s.charAt(i);
   if(c=='\u001b'&&i+1<s.length()&&s.charAt(i+1)=='['){has=true;out.append(c);i++;if(i<s.length())out.append(s.charAt(i++));while(i<s.length()){char nc=s.charAt(i++);out.append(nc);if(nc>='@'&&nc<='~')break;}}
   else{if(vis>=limit){out.append('\u2026');break;}out.append(c);vis++;i++;}
  }
  if(has)out.append(String.valueOf((char)27)+"[0m");return out.toString();
 }
 public String FitAnsi(String s,int width){String t=TruncateAnsi(s,width);int vis=VisibleLen(t);if(vis<width)t+=" ".repeat(width-vis);return t;}
 public String ClockHms(long epochSecs){long d=Math.floorMod(epochSecs,86400L);return String.format("%02d:%02d:%02d",d/3600,(d%3600)/60,d%60);}
 public String FmtUptime(long secs){long s=Math.max(0,secs);return String.format("%02d:%02d:%02d",s/3600,(s%3600)/60,s%60);}
 public String FmtBytes(long bytes){
  if(bytes<=0)return "0 B";
  double gib=bytes/(1024.0*1024.0*1024.0);
  if(gib>=1.0)return String.format("%.2f GiB",gib);
  return String.format("%.1f MiB",bytes/(1024.0*1024.0));
 }
 public String FmtNum(long n){
  String s=Long.toString(n);StringBuilder o=new StringBuilder();
  for(int i=0;i<s.length();i++){if(i>0&&(s.length()-i)%3==0)o.append(',');o.append(s.charAt(i));}
  return o.toString();
 }
 public double ComputeTokS(int outputTokens,double elapsedMs,double ttftMs,boolean hasTtft){
  if(outputTokens<=0||elapsedMs<=0)return 0;
  double dm=(hasTtft&&outputTokens>1&&elapsedMs>ttftMs)?elapsedMs-ttftMs:elapsedMs;
  double nn=(hasTtft&&outputTokens>1)?outputTokens-1:outputTokens;
  return nn/Math.max(dm/1000.0,1e-6);
 }
 public int[] SparklineLevels(double[] samples,int maxCols){
  if(maxCols<=0)return new int[0];
  if(samples.length==0){int n=Math.min(maxCols,16);int[] o=new int[n];java.util.Arrays.fill(o,-1);return o;}
  double[] slice=samples.length>maxCols?java.util.Arrays.copyOfRange(samples,samples.length-maxCols,samples.length):samples;
  double mx=1e-6;for(double v:slice)if(Double.isFinite(v))mx=Math.max(mx,v);
  int[] o=new int[slice.length];
  for(int i=0;i<slice.length;i++){double v=slice[i];double norm=(Double.isFinite(v)&&v>0)?Math.clamp(v/mx,0,1):0;o[i]=Math.min(7,(int)Math.round(norm*7));}
  return o;
 }
 public int[] TermSize(){
  int cols=116,rows=34;
  try{int c=Integer.parseInt(System.getenv("COLUMNS"));if(c>=40)cols=c;}catch(Exception ignored){}
  try{int r=Integer.parseInt(System.getenv("LINES"));if(r>=12)rows=r;}catch(Exception ignored){}
  return new int[]{cols,rows};
 }
}
