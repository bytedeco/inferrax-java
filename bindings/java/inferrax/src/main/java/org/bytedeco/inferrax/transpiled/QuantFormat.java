package org.bytedeco.inferrax.transpiled;
public enum QuantFormat {
 FP16(0,"fp16",16f,16,16,true), BF16(1,"bf16",16f,16,16,true),
 INT8_AFFINE(2,"int8-g64",8.5f,8,64,false), INT8_ROW(3,"int8-row",8f,8,16,true),
 MXINT8(4,"mxint8",8.25f,8,32,true), INT4_AFFINE(5,"int4-g64",4.5f,4,64,false),
 MXINT4(6,"mxint4",4.25f,4,32,true), MXFP8(7,"mxfp8",8.25f,8,32,true),
 MXFP4(8,"mxfp4",4.25f,4,32,true), NVFP8(9,"nvfp8",8f,8,16,true),
 NVFP4(10,"nvfp4",4.5f,4,32,false), INT4_ROW(11,"int4-row",4f,4,32,true);
 public final int ord; public final String wireName; public final float bitsPerWeight; public final int nominalBits; public final int colsAlignment; public final boolean hasNativeNax;
 QuantFormat(int o,String n,float b,int nb,int a,boolean nax){ord=o;wireName=n;bitsPerWeight=b;nominalBits=nb;colsAlignment=a;hasNativeNax=nax;}
 public static QuantFormat FromOrd(int o){ for(QuantFormat f:values()) if(f.ord==o) return f; throw new IllegalArgumentException("unknown ordinal "+o); }
 public static QuantFormat Parse(String s){ int o=NativeInferraxJNI.nbInferraxFormatParse(s); if(o<0) throw new IllegalArgumentException("unknown quant format '"+s+"'"); return FromOrd(o); }
 public String toString(){return wireName;} public int Ord(){return ord;} public String WireName(){return wireName;} public float BitsPerWeight(){return bitsPerWeight;} public int NominalBits(){return nominalBits;} public int ColsAlignment(){return colsAlignment;} public boolean HasNativeNax(){return hasNativeNax;}
}
