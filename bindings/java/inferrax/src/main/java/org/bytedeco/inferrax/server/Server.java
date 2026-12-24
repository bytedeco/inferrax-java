package org.bytedeco.inferrax.server;
import org.bytedeco.inferrax.experts.Shared;
import java.net.ServerSocket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicBoolean;
/** Transpiled from Rust `src/server.rs` struct Server (full field-for-field transpilation). */
public final class Server {
 /** Rust field type: `TcpListener`. */ public ServerSocket Listener;
 /** Rust field type: `SocketAddr`. */ public SocketAddress Addr;
 /** Rust field type: `Arc<SharedState>`. */ public SharedState Shared;
 /** Rust field type: `Arc<AtomicBool>`. */ public AtomicBoolean Shutdown;
 /** Rust field type: `Option<JoinHandle<()>>`. */ public Thread EngineThread;
 public Server(){}
 public Server(ServerSocket p0, SocketAddress p1, SharedState p2, AtomicBoolean p3, Thread p4){
  this.Listener=p0;
  this.Addr=p1;
  this.Shared=p2;
  this.Shutdown=p3;
  this.EngineThread=p4;
 }
 public ServerSocket GetListener(){return Listener;} public void SetListener(ServerSocket v){this.Listener=v;}
 public SocketAddress GetAddr(){return Addr;} public void SetAddr(SocketAddress v){this.Addr=v;}
 public SharedState GetShared(){return Shared;} public void SetShared(SharedState v){this.Shared=v;}
 public AtomicBoolean GetShutdown(){return Shutdown;} public void SetShutdown(AtomicBoolean v){this.Shutdown=v;}
 public Thread GetEngineThread(){return EngineThread;} public void SetEngineThread(Thread v){this.EngineThread=v;}
}
