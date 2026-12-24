package org.bytedeco.inferrax.transpiled;
final class TranspiledModuleSupport {
 private TranspiledModuleSupport(){}
 static RuntimeException Err(){return new IllegalStateException(NativeInferraxJNI.nbInferraxLastError());}
 static int Checked(int rc){if(rc<0)throw Err();return rc;}
 static float[] Checked(float[] out,int rc){if(rc!=out.length)throw Err();return out;}
}
