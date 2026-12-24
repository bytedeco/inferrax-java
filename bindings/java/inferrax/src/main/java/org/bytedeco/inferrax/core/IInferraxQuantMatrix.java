package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.QuantFormat;
import org.bytedeco.inferrax.linear.Layout;
public interface IInferraxQuantMatrix extends AutoCloseable {
 QuantFormat Format(); int Rows(); int Cols(); float TensorScale(); long BytesLen(); byte[] Bytes();
 float[] Dequantize(); float[] Matmul(float[] x); float[][] MatmulBatch(float[][] xs); double Sqnr(float[] ref);
 void Close(); default void close(){Close();}
 record Layout(long dataBytes,long scalesOffset,long scalesBytes,long biasesOffset,long biasesBytes,long totalBytes){}
 Layout LayoutOf();
}
