package org.bytedeco.inferrax.structs.server;
/** Transpiled from Rust `src/server.rs` struct Server (full field-for-field transpilation). */
public final class Server {
 /** Rust field type: `TcpListener`. */ public Object Listener;
 /** Rust field type: `SocketAddr`. */ public Object Addr;
 /** Rust field type: `Arc<SharedState>`. */ public Object Shared;
 /** Rust field type: `Arc<AtomicBool>`. */ public Object Shutdown;
 /** Rust field type: `Option<JoinHandle<()>>`. */ public Object EngineThread;
 public Server(){}
 public Server(Object p0, Object p1, Object p2, Object p3, Object p4){
  this.Listener=p0;
  this.Addr=p1;
  this.Shared=p2;
  this.Shutdown=p3;
  this.EngineThread=p4;
 }
 public Object GetListener(){return Listener;} public void SetListener(Object v){this.Listener=v;}
 public Object GetAddr(){return Addr;} public void SetAddr(Object v){this.Addr=v;}
 public Object GetShared(){return Shared;} public void SetShared(Object v){this.Shared=v;}
 public Object GetShutdown(){return Shutdown;} public void SetShutdown(Object v){this.Shutdown=v;}
 public Object GetEngineThread(){return EngineThread;} public void SetEngineThread(Object v){this.EngineThread=v;}
}
