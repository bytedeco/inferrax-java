package org.bytedeco.inferrax;
public final class Pair<A,B>{
 public A First; public B Second;
 public Pair(){}
 public Pair(A a,B b){First=a;Second=b;}
 public A GetFirst(){return First;} public void SetFirst(A v){First=v;}
 public B GetSecond(){return Second;} public void SetSecond(B v){Second=v;}
}
