package org.bytedeco.inferrax.structs.qwen.mlp;
/** Transpiled from Rust `src/qwen/mlp.rs` struct Routing (full field-for-field transpilation). */
public final class Routing {
 /** Rust field type: `usize`. */ public long Experts;
 /** Rust field type: `usize`. */ public long TopK;
 /** Rust field type: `bool`. */ public boolean Normalize;
 public Routing(){}
 public Routing(long p0,long p1,boolean p2){this.Experts=p0;this.TopK=p1;this.Normalize=p2;}
 public long GetExperts(){return Experts;} public void SetExperts(long v){this.Experts=v;}
 public long GetTopK(){return TopK;} public void SetTopK(long v){this.TopK=v;}
 public boolean GetNormalize(){return Normalize;} public void SetNormalize(boolean v){this.Normalize=v;}
}
