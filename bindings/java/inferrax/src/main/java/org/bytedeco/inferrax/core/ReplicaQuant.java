package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.quant.ActQuantMode;
import org.bytedeco.inferrax.core.AbstractInferraxQuant;
public final class ReplicaQuant extends AbstractInferraxQuant {
 public int FormatCount(){return 12;}
 public String ActQuantName(int ord){return switch(ord){case 0->"off";case 1->"auto";case 2->"int8";case 3->"fp8";case 4->"mxfp4";default->throw new IllegalArgumentException("unknown ActQuantMode "+ord);};}
 public int ActQuantParse(String s){return switch(s.trim().toLowerCase()){case "off","none","fp16","a16","disabled"->0;case "auto"->1;case "int8","i8","w8a8","w4a8","a8"->2;case "fp8","mxfp8","nvfp8"->3;case "mxfp4","fp4","w4a4","a4"->4;default->throw new IllegalArgumentException("unknown --act-quant mode '"+s+"' (expected off, auto, int8, fp8, mxfp4)");};}
}
