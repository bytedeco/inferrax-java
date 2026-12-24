package org.bytedeco.inferrax;
final class ModuleSupport {
 private ModuleSupport(){}
 static RuntimeException Err(){return new IllegalStateException(NativeInferraxJNI.nbInferraxLastError());}
 static int Checked(int rc){if(rc<0)throw Err();return rc;}
 static float[] Checked(float[] out,int rc){if(rc!=out.length)throw Err();return out;}
}
