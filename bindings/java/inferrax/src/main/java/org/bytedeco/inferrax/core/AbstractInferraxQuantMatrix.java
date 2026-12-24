package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.QuantFormat;
public abstract class AbstractInferraxQuantMatrix implements IInferraxQuantMatrix {
 protected final QuantFormat format; protected final int rows; protected final int cols; protected boolean closed;
 protected AbstractInferraxQuantMatrix(QuantFormat f,int r,int c){ if(f==null) throw new IllegalArgumentException("format"); format=f; rows=r; cols=c; }
 public final QuantFormat Format(){return format;} public final int Rows(){return rows;} public final int Cols(){return cols;}
 public final boolean IsClosed(){return closed;}
 protected final void CheckOpen(){ if(closed) throw new IllegalStateException("closed"); }
 public float[][] MatmulBatch(float[][] xs){ float[][] o=new float[xs.length][]; for(int i=0;i<xs.length;i++) o[i]=Matmul(xs[i]); return o; }
 public double Sqnr(float[] ref){ CheckOpen(); float[] d=Dequantize(); double sig=0,err=0; for(int i=0;i<Math.min(ref.length,d.length);i++){double rf=ref[i],df=rf-d[i];sig+=rf*rf;err+=df*df;} return 10*Math.log10(sig/(err+1e-30)); }
 public long BytesLen(){ return Bytes().length; }
 @Override public void Close(){ closed=true; }
}
