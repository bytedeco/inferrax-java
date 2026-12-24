package org.bytedeco.inferrax;
public final class Triple<A,B,C>{
 public A First; public B Second; public C Third;
 public Triple(){}
 public Triple(A a,B b,C c){First=a;Second=b;Third=c;}
 public A GetFirst(){return First;} public void SetFirst(A v){First=v;}
 public B GetSecond(){return Second;} public void SetSecond(B v){Second=v;}
 public C GetThird(){return Third;} public void SetThird(C v){Third=v;}
}
