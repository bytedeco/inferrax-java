package org.bytedeco.inferrax.api;
import org.bytedeco.inferrax.transpiled.QuantFormat;
public abstract class AbstractInferraxQuantMatrix implements IInferraxQuantMatrix {
 protected final QuantFormat format; protected final int rows; protected final int cols; protected boolean closed;
 protected AbstractInferraxQuantMatrix(QuantFormat f,int r,int c){ if(f==null) throw new IllegalArgumentException("format"); format=f; rows=r; cols=c; }
 public final QuantFormat Format(){return format;} public final int Rows(){return rows;} public final int Cols(){return cols;}
 public final boolean IsClosed(){return closed;}
 protected final void CheckOpen(){ if(closed) throw new IllegalStateException("closed"); }
 public float[][] MatmulBatch(float[][] xs){ float[][] o=new float[xs.length][]; for(int i=0;i<xs.length;i++) o[i]=Matmul(xs[i]); return o; }
 @Override public void Close(){ closed=true; }
}
