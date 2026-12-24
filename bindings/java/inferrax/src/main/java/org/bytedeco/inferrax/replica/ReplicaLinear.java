package org.bytedeco.inferrax.replica;
import org.bytedeco.inferrax.api.AbstractInferraxLinear;
import java.nio.file.*;
public final class ReplicaLinear extends AbstractInferraxLinear {
 public boolean AllFinite(float[] v){for(float x:v)if(!Float.isFinite(x))return false;return true;}
 public String MemoryStatsJson(){
  long rss=0,peak=0;
  try{String[] f=Files.readString(Path.of("/proc/self/statm")).trim().split("\\s+");if(f.length>=2)rss=Long.parseLong(f[1])*4096;}catch(Exception ignored){}
  try{for(String line:Files.readAllLines(Path.of("/proc/self/status"))){if(line.startsWith("VmHWM:")){peak=Long.parseLong(line.substring(6).trim().split("\\s+")[0])*1024;break;}}}catch(Exception ignored){}
  if(peak==0)peak=rss;
  return "{\"phys_footprint_bytes\":"+rss+",\"phys_footprint_peak_bytes\":"+peak+",\"rss_peak_bytes\":"+peak+",\"metal_allocated_bytes\":0}";
 }
 public int PrefillMaxSlots(){return 8192;} public int PrefillOuterMax(){return 24576;} public int MaxRoutedRows(){return 16;}
}
