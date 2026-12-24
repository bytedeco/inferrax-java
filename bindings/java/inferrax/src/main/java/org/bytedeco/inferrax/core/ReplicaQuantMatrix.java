package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.linear.Layout;
import org.bytedeco.inferrax.QuantFormat;
import java.nio.*;
import java.util.Arrays;
public final class ReplicaQuantMatrix extends org.bytedeco.inferrax.core.AbstractInferraxQuantMatrix {
 public record Layout(long dataBytes,long scalesOffset,long scalesBytes,long biasesOffset,long biasesBytes,long totalBytes){}
 private final Layout layout; private float tensorScale=1f; private final byte[] bytes;
 private ReplicaQuantMatrix(QuantFormat f,int r,int c,Layout l,float ts,byte[] b){super(f,r,c);layout=l;tensorScale=ts;bytes=b;}
 public static Layout LayoutOf(QuantFormat f,int rows,int cols){
  if(rows<=0||cols<=0) throw new IllegalArgumentException("invalid quantized matrix shape ["+rows+", "+cols+"]");
  int align=f.colsAlignment; if(cols%align!=0) throw new IllegalArgumentException(f.wireName+" requires cols ("+cols+") to be a multiple of "+align);
  long data,scales=0,biases=0;
  switch(f){case FP16,BF16->data=(long)rows*cols*2; case INT8_AFFINE->{data=(long)rows*cols; scales=(long)rows*(cols/64)*2; biases=scales;}
   case INT8_ROW,NVFP8->{data=(long)rows*cols; scales=(long)rows*4;}
   case MXINT8,MXFP8->{data=(long)rows*cols; scales=(long)rows*(cols/32);}
   case INT4_AFFINE->{data=(long)rows*cols/2; scales=(long)rows*(cols/64)*2; biases=scales;}
   case MXINT4,MXFP4->{data=(long)rows*cols/2; scales=(long)rows*(cols/32);}
   case NVFP4->{data=(long)rows*cols/2; scales=(long)rows*(cols/16);}
   case INT4_ROW->{data=(long)rows*cols/2; scales=(long)rows*4;}
   default->throw new AssertionError();}
  long so=align256(data); long bo=so+(scales>0?align256(scales):0); long tot=bo+(biases>0?align256(biases):0);
  return new Layout(data,so,scales,bo,biases,tot);
 }
 static long align256(long n){return (n+255)&~255L;}
 private static void put16(byte[] b,int off,int v){b[off]=(byte)v;b[off+1]=(byte)(v>>>8);}
 private static void putF(byte[] b,int off,float v){int x=Float.floatToRawIntBits(v);b[off]=(byte)x;b[off+1]=(byte)(x>>>8);b[off+2]=(byte)(x>>>16);b[off+3]=(byte)(x>>>24);}
 private static float getF(byte[] b,int off){return Float.intBitsToFloat((b[off]&255)|((b[off+1]&255)<<8)|((b[off+2]&255)<<16)|((b[off+3]&255)<<24));}
 private static int get16(byte[] b,int off){return (b[off]&255)|((b[off+1]&255)<<8);}
 private static float rc(float v,float lo,float hi){float r=ReplicaCodecs.rustRound(v);return Math.max(lo,Math.min(hi,r));}
 private static float amax(float[] s,int off,int n){float m=0;for(int i=0;i<n;i++)m=Math.max(m,Math.abs(s[off+i]));return m;}
 public static ReplicaQuantMatrix FromF32(QuantFormat fmt,int rows,int cols,float[] w){
  Layout lay=LayoutOf(fmt,rows,cols);
  if(w.length!=rows*cols) throw new IllegalArgumentException("weight length "+w.length+" != rows*cols ("+rows*cols+")");
  for(float v:w) if(!Float.isFinite(v)) throw new IllegalArgumentException("quantization weights must be finite");
  byte[] bytes=new byte[(int)lay.totalBytes]; float ts=1f;
  int so=(int)lay.scalesOffset, bo=(int)lay.biasesOffset;
  switch(fmt){
   case FP16->{for(int i=0;i<w.length;i++)put16(bytes,i*2,ReplicaCodecs.F32ToF16(w[i]));}
   case BF16->{for(int i=0;i<w.length;i++)put16(bytes,i*2,ReplicaCodecs.F32ToBf16(w[i]));}
   case INT8_AFFINE->{int groups=cols/64; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*64; float mn=w[base],mx=mn; for(int j=1;j<64;j++){mn=Math.min(mn,w[base+j]);mx=Math.max(mx,w[base+j]);} int sb=ReplicaCodecs.F32ToBf16((mx-mn)/255f); int bb=ReplicaCodecs.F32ToBf16(mn); float sf=ReplicaCodecs.Bf16ToF32(sb),bf=ReplicaCodecs.Bf16ToF32(bb); int gi=(r*groups+g)*2; put16(bytes,so+gi,sb); put16(bytes,bo+gi,bb); for(int j=0;j<64;j++) bytes[base+j]=(byte)(sf>0?(int)rc((w[base+j]-bf)/sf,0,255):0);}}
   case INT8_ROW->{for(int r=0;r<rows;r++){int base=r*cols; float am=amax(w,base,cols); float sc=am>0?am/127f:1f; putF(bytes,so+r*4,sc); float inv=1f/sc; for(int c=0;c<cols;c++) bytes[base+c]=(byte)(int)rc(w[base+c]*inv,-127,127);}}
   case MXINT8->{int groups=cols/32; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*32; float am=amax(w,base,32); int e=ReplicaCodecs.F32ToUe8m0Ceil(am/127f); bytes[so+r*groups+g]=(byte)e; float inv=1f/ReplicaCodecs.Ue8m0ToF32(e); for(int j=0;j<32;j++) bytes[base+j]=(byte)(int)rc(w[base+j]*inv,-127,127);}}
   case INT4_AFFINE->{int groups=cols/64; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*64; float mn=w[base],mx=mn; for(int j=1;j<64;j++){mn=Math.min(mn,w[base+j]);mx=Math.max(mx,w[base+j]);} int sb=ReplicaCodecs.F32ToBf16((mx-mn)/15f); int bb=ReplicaCodecs.F32ToBf16(mn); float sf=ReplicaCodecs.Bf16ToF32(sb),bf=ReplicaCodecs.Bf16ToF32(bb); int gi=(r*groups+g)*2; put16(bytes,so+gi,sb); put16(bytes,bo+gi,bb); for(int j=0;j<64;j+=2){int q0=sf>0?(int)rc((w[base+j]-bf)/sf,0,15):0; int q1=sf>0?(int)rc((w[base+j+1]-bf)/sf,0,15):0; bytes[(base+j)/2]=(byte)((q0&15)|((q1&15)<<4));}}}
   case MXINT4->{int groups=cols/32; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*32; float am=amax(w,base,32); int e=ReplicaCodecs.F32ToUe8m0Ceil(am/7f); bytes[so+r*groups+g]=(byte)e; float inv=1f/ReplicaCodecs.Ue8m0ToF32(e); for(int j=0;j<32;j+=2){int q0=(int)rc(w[base+j]*inv,-7,7); int q1=(int)rc(w[base+j+1]*inv,-7,7); bytes[(base+j)/2]=(byte)(((q0&15))|(((q1&15)<<4)));}}}
   case MXFP8->{int groups=cols/32; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*32; float am=amax(w,base,32); int e=ReplicaCodecs.F32ToUe8m0Ceil(am/448f); bytes[so+r*groups+g]=(byte)e; float inv=1f/ReplicaCodecs.Ue8m0ToF32(e); for(int j=0;j<32;j++) bytes[base+j]=(byte)ReplicaCodecs.F32ToFp8E4m3(w[base+j]*inv);}}
   case MXFP4->{int groups=cols/32; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*32; float am=amax(w,base,32); int e=ReplicaCodecs.F32ToUe8m0Ceil(am/6f); bytes[so+r*groups+g]=(byte)e; float inv=1f/ReplicaCodecs.Ue8m0ToF32(e); for(int j=0;j<32;j+=2){int q0=ReplicaCodecs.F32ToFp4E2m1(w[base+j]*inv); int q1=ReplicaCodecs.F32ToFp4E2m1(w[base+j+1]*inv); bytes[(base+j)/2]=(byte)(q0|(q1<<4));}}}
   case NVFP8->{for(int r=0;r<rows;r++){int base=r*cols; float am=amax(w,base,cols); float sc=am>0?am/448f:1f; putF(bytes,so+r*4,sc); float inv=1f/sc; for(int c=0;c<cols;c++) bytes[base+c]=(byte)ReplicaCodecs.F32ToFp8E4m3(w[base+c]*inv);}}
   case NVFP4->{float gam=amax(w,0,w.length); ts=gam>0?gam/(6f*448f):1f; int groups=cols/16; for(int r=0;r<rows;r++)for(int g=0;g<groups;g++){int base=r*cols+g*16; float am=amax(w,base,16); int sb=ReplicaCodecs.F32ToFp8E4m3(am/(6f*ts)); if((sb&0x7f)==0)sb=1; bytes[so+r*groups+g]=(byte)sb; float inv=1f/(ReplicaCodecs.Fp8E4m3ToF32(sb)*ts); for(int j=0;j<16;j+=2){int q0=ReplicaCodecs.F32ToFp4E2m1(w[base+j]*inv); int q1=ReplicaCodecs.F32ToFp4E2m1(w[base+j+1]*inv); bytes[(base+j)/2]=(byte)(q0|(q1<<4));}}}
   case INT4_ROW->{for(int r=0;r<rows;r++){int base=r*cols; float am=amax(w,base,cols); float sc=am>0?am/7f:1f; putF(bytes,so+r*4,sc); float inv=1f/sc; for(int c=0;c<cols;c+=2){int q0=(int)rc(w[base+c]*inv,-7,7); int q1=(int)rc(w[base+c+1]*inv,-7,7); bytes[(base+c)/2]=(byte)((q0&15)|((q1&15)<<4));}}}
  }
  return new ReplicaQuantMatrix(fmt,rows,cols,lay,ts,bytes);
 }
 public static ReplicaQuantMatrix FromBf16(QuantFormat fmt,int rows,int cols,byte[] bf16){
  if(bf16.length!=rows*cols*2) throw new IllegalArgumentException("BF16 byte length "+bf16.length+" != expected "+rows*cols*2);
  if(fmt==QuantFormat.BF16){ byte[] b=new byte[(int)LayoutOf(fmt,rows,cols).totalBytes]; System.arraycopy(bf16,0,b,0,bf16.length); return new ReplicaQuantMatrix(fmt,rows,cols,LayoutOf(fmt,rows,cols),1f,b); }
  float[] w=new float[rows*cols]; for(int i=0;i<w.length;i++)w[i]=ReplicaCodecs.Bf16ToF32(get16(bf16,i*2)); return FromF32(fmt,rows,cols,w);
 }
 public static ReplicaQuantMatrix FromRawPlanes(QuantFormat fmt,int rows,int cols,byte[] data,byte[] scales,float tensorScale){
  Layout lay=LayoutOf(fmt,rows,cols);
  if(data.length!=lay.dataBytes||scales.length!=lay.scalesBytes) throw new IllegalArgumentException("raw "+fmt.wireName+" plane size mismatch for ["+rows+", "+cols+"]: data="+data.length+" (want "+lay.dataBytes+"), scales="+scales.length+" (want "+lay.scalesBytes+")");
  if(!Float.isFinite(tensorScale)||tensorScale<=0) throw new IllegalArgumentException("invalid "+fmt.wireName+" tensor_scale "+tensorScale);
  byte[] b=new byte[(int)lay.totalBytes]; System.arraycopy(data,0,b,0,data.length); if(lay.scalesBytes>0)System.arraycopy(scales,0,b,(int)lay.scalesOffset,scales.length);
  return new ReplicaQuantMatrix(fmt,rows,cols,lay,tensorScale,b);
 }
 public float[] Dequantize(){
  float[] out=new float[rows*cols]; byte[] b=bytes; int so=(int)layout.scalesOffset, bo=(int)layout.biasesOffset;
  switch(format){
   case FP16->{for(int i=0;i<out.length;i++)out[i]=ReplicaCodecs.F16ToF32(get16(b,i*2));}
   case BF16->{for(int i=0;i<out.length;i++)out[i]=ReplicaCodecs.Bf16ToF32(get16(b,i*2));}
   case INT8_AFFINE->{int g=cols/64; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){int gi=(r*g+gg)*2; float s=ReplicaCodecs.Bf16ToF32(get16(b,so+gi)),bias=ReplicaCodecs.Bf16ToF32(get16(b,bo+gi)); int base=r*cols+gg*64; for(int j=0;j<64;j++)out[base+j]=(b[base+j]&255)*s+bias;}}
   case INT8_ROW->{for(int r=0;r<rows;r++){float s=getF(b,so+r*4); for(int c=0;c<cols;c++)out[r*cols+c]=b[r*cols+c]*s;}}
   case MXINT8->{int g=cols/32; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){float s=ReplicaCodecs.Ue8m0ToF32(b[so+r*g+gg]&255); int base=r*cols+gg*32; for(int j=0;j<32;j++)out[base+j]=b[base+j]*s;}}
   case INT4_AFFINE->{int g=cols/64; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){int gi=(r*g+gg)*2; float s=ReplicaCodecs.Bf16ToF32(get16(b,so+gi)),bias=ReplicaCodecs.Bf16ToF32(get16(b,bo+gi)); int base=r*cols+gg*64; for(int j=0;j<64;j+=2){int pk=b[(base+j)/2]&255; out[base+j]=(pk&15)*s+bias; out[base+j+1]=((pk>>>4)&15)*s+bias;}}}
   case MXINT4->{int g=cols/32; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){float s=ReplicaCodecs.Ue8m0ToF32(b[so+r*g+gg]&255); int base=r*cols+gg*32; for(int j=0;j<32;j+=2){int pk=b[(base+j)/2]&255; int q0=((byte)((pk&15)<<4)>>4); int q1=((byte)(((pk>>>4)&15)<<4)>>4); out[base+j]=q0*s; out[base+j+1]=q1*s;}}}
   case MXFP8->{int g=cols/32; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){float s=ReplicaCodecs.Ue8m0ToF32(b[so+r*g+gg]&255); int base=r*cols+gg*32; for(int j=0;j<32;j++)out[base+j]=ReplicaCodecs.Fp8E4m3ToF32(b[base+j]&255)*s;}}
   case MXFP4->{int g=cols/32; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){float s=ReplicaCodecs.Ue8m0ToF32(b[so+r*g+gg]&255); int base=r*cols+gg*32; for(int j=0;j<32;j+=2){int pk=b[(base+j)/2]&255; out[base+j]=ReplicaCodecs.Fp4E2m1ToF32(pk&15)*s; out[base+j+1]=ReplicaCodecs.Fp4E2m1ToF32((pk>>>4)&15)*s;}}}
   case NVFP8->{for(int r=0;r<rows;r++){float s=getF(b,so+r*4); for(int c=0;c<cols;c++)out[r*cols+c]=ReplicaCodecs.Fp8E4m3ToF32(b[r*cols+c]&255)*s;}}
   case NVFP4->{int g=cols/16; for(int r=0;r<rows;r++)for(int gg=0;gg<g;gg++){float s=ReplicaCodecs.Fp8E4m3ToF32(b[so+r*g+gg]&255)*tensorScale; int base=r*cols+gg*16; for(int j=0;j<16;j+=2){int pk=b[(base+j)/2]&255; out[base+j]=ReplicaCodecs.Fp4E2m1ToF32(pk&15)*s; out[base+j+1]=ReplicaCodecs.Fp4E2m1ToF32((pk>>>4)&15)*s;}}}
   case INT4_ROW->{for(int r=0;r<rows;r++){float s=getF(b,so+r*4); int base=r*cols; for(int c=0;c<cols;c+=2){int pk=b[(base+c)/2]&255; int lo=((byte)((pk&15)<<4)>>4),hi=((byte)(((pk>>>4)&15)<<4)>>4); out[base+c]=lo*s; out[base+c+1]=hi*s;}}}
  }
  return out;
 }
 public float[] Matmul(float[] x){ if(x.length!=cols)throw new IllegalArgumentException("matmul input len "+x.length+" != cols "+cols); float[] w=Dequantize(); float[] y=new float[rows]; for(int r=0;r<rows;r++){float s=0; for(int c=0;c<cols;c++)s+=w[r*cols+c]*x[c]; y[r]=s;} ReplicaCodecs.checkFinite(y); return y; }
 public double Sqnr(float[] ref){ float[] d=Dequantize(); double sig=0,err=0; for(int i=0;i<Math.min(ref.length,d.length);i++){double rf=ref[i],df=rf-d[i]; sig+=rf*rf; err+=df*df;} return 10*Math.log10(sig/(err+1e-30)); }
 public float TensorScale(){return tensorScale;} public Layout Layout(){return layout;} public org.bytedeco.inferrax.core.IInferraxQuantMatrix.Layout LayoutOf(){return new org.bytedeco.inferrax.core.IInferraxQuantMatrix.Layout(layout.dataBytes(),layout.scalesOffset(),layout.scalesBytes(),layout.biasesOffset(),layout.biasesBytes(),layout.totalBytes());}
 public byte[] Bytes(){return Arrays.copyOf(bytes,bytes.length);} public long BytesLen(){return bytes.length;}
 @Override public void Close(){closed=true;} public void close(){Close();}
}
