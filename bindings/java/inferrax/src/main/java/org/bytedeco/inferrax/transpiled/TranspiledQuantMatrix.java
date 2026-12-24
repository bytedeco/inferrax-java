package org.bytedeco.inferrax.transpiled;
import java.util.Arrays;
public final class TranspiledQuantMatrix extends org.bytedeco.inferrax.api.AbstractInferraxQuantMatrix {
 private long handle;
 private TranspiledQuantMatrix(long h,QuantFormat f,int r,int c){super(f,r,c);handle=h;}
 private void check(){ if(handle==0) throw new IllegalStateException("closed"); }
 public static TranspiledQuantMatrix FromF32(QuantFormat f,int rows,int cols,float[] w){
   long h=NativeInferraxJNI.nbInferraxQuantFromF32(f.ord,rows,cols,w,w.length);
   if(h==0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return new TranspiledQuantMatrix(h,f,rows,cols); }
 public static TranspiledQuantMatrix FromBf16(QuantFormat f,int rows,int cols,byte[] bf16){
   long h=NativeInferraxJNI.nbInferraxQuantFromBf16(f.ord,rows,cols,bf16,bf16.length);
   if(h==0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return new TranspiledQuantMatrix(h,f,rows,cols); }
 public static TranspiledQuantMatrix FromRawPlanes(QuantFormat f,int rows,int cols,byte[] data,byte[] scales,float tensorScale){
   long h=NativeInferraxJNI.nbInferraxQuantFromRawPlanes(f.ord,rows,cols,data,data.length,scales,scales.length,tensorScale);
   if(h==0) throw new IllegalArgumentException(NativeInferraxJNI.nbInferraxLastError()); return new TranspiledQuantMatrix(h,f,rows,cols); }
  public float TensorScale(){check(); return NativeInferraxJNI.nbInferraxQuantTensorScale(handle);}
 public long BytesLen(){check(); return NativeInferraxJNI.nbInferraxQuantBytesLen(handle);}
 public byte[] Bytes(){check(); byte[] b=new byte[(int)BytesLen()]; int n=NativeInferraxJNI.nbInferraxQuantCopyBytes(handle,b,b.length); if(n!=b.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return b; }
 public float[] Dequantize(){check(); float[] o=new float[rows*cols]; int n=NativeInferraxJNI.nbInferraxQuantDequantize(handle,o,o.length); if(n!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public float[] Matmul(float[] x){check(); if(x.length!=cols) throw new IllegalArgumentException("x len "+x.length+" != cols "+cols); float[] o=new float[rows]; int n=NativeInferraxJNI.nbInferraxQuantMatmul(handle,x,x.length,o,o.length); if(n!=o.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); return o; }
 public double Sqnr(float[] ref){check(); return NativeInferraxJNI.nbInferraxQuantSqnr(handle,ref,ref.length); }
 public org.bytedeco.inferrax.api.IInferraxQuantMatrix.Layout LayoutOf(){ long[] l=TranspiledCodecs.Layout(format,rows,cols); return new org.bytedeco.inferrax.api.IInferraxQuantMatrix.Layout(l[0],l[1],l[2],l[3],l[4],l[5]); }
 public float[][] MatmulBatch(float[][] xs){ check(); if(xs==null||xs.length==0) return new float[0][]; float flat[]=new float[xs.length*cols]; for(int i=0;i<xs.length;i++){ if(xs[i].length!=cols) throw new IllegalArgumentException("x len "+xs[i].length+" != cols "+cols); System.arraycopy(xs[i],0,flat,i*cols,cols);} float out[]=new float[xs.length*rows]; int n=NativeInferraxJNI.nbInferraxQuantMatmulBatch(handle,xs.length,flat,flat.length,out,out.length); if(n!=out.length) throw new IllegalStateException(NativeInferraxJNI.nbInferraxLastError()); float[][] r=new float[xs.length][]; for(int i=0;i<xs.length;i++) r[i]=java.util.Arrays.copyOfRange(out,i*rows,(i+1)*rows); return r; }
 public long Handle(){return handle;}
 @Override public void Close(){ if(handle!=0){NativeInferraxJNI.nbInferraxQuantDelete(handle); handle=0;} closed=true; }
 public void close(){Close();}
 public String toString(){return "TranspiledQuantMatrix["+format+" "+rows+"x"+cols+"]";}
}
