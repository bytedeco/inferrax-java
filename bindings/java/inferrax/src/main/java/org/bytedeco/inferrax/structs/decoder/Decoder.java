package org.bytedeco.inferrax.structs.decoder;
/** Transpiled from Rust `src/decoder.rs` struct Decoder (full field-for-field transpilation). */
public final class Decoder {
 /** Rust field type: `&'a Checkpoint`. */ public Object Checkpoint;
 /** Rust field type: `State`. */ public Object State;
 /** Rust field type: `usize`. */ public long Vocab;
 /** Rust field type: `Option<usize>`. */ public Long Position;
 /** Rust field type: `usize`. */ public long Limit;
 /** Rust field type: `Option<Arc<PromptMultimodal>>`. */ public Object Multimodal;
 public Decoder(){}
 public Decoder(Object p0, Object p1, long p2, Long p3, long p4, Object p5){
  this.Checkpoint=p0;
  this.State=p1;
  this.Vocab=p2;
  this.Position=p3;
  this.Limit=p4;
  this.Multimodal=p5;
 }
 public Object GetCheckpoint(){return Checkpoint;} public void SetCheckpoint(Object v){this.Checkpoint=v;}
 public Object GetState(){return State;} public void SetState(Object v){this.State=v;}
 public long GetVocab(){return Vocab;} public void SetVocab(long v){this.Vocab=v;}
 public Long GetPosition(){return Position;} public void SetPosition(Long v){this.Position=v;}
 public long GetLimit(){return Limit;} public void SetLimit(long v){this.Limit=v;}
 public Object GetMultimodal(){return Multimodal;} public void SetMultimodal(Object v){this.Multimodal=v;}
}
