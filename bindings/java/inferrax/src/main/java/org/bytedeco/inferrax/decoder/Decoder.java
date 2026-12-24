package org.bytedeco.inferrax.decoder;
import org.bytedeco.inferrax.experts.State;
import org.bytedeco.inferrax.checkpoint.Checkpoint;
import org.bytedeco.inferrax.vision.PromptMultimodal;
/** Transpiled from Rust `src/decoder.rs` struct Decoder (full field-for-field transpilation). */
public final class Decoder {
 /** Rust field type: `&'a Checkpoint`. */ public Checkpoint Checkpoint;
 /** Rust field type: `State`. */ public State State;
 /** Rust field type: `usize`. */ public long Vocab;
 /** Rust field type: `Option<usize>`. */ public Long Position;
 /** Rust field type: `usize`. */ public long Limit;
 /** Rust field type: `Option<Arc<PromptMultimodal>>`. */ public PromptMultimodal Multimodal;
 public Decoder(){}
 public Decoder(Checkpoint p0, State p1, long p2, Long p3, long p4, PromptMultimodal p5){
  this.Checkpoint=p0;
  this.State=p1;
  this.Vocab=p2;
  this.Position=p3;
  this.Limit=p4;
  this.Multimodal=p5;
 }
 public Checkpoint GetCheckpoint(){return Checkpoint;} public void SetCheckpoint(Checkpoint v){this.Checkpoint=v;}
 public State GetState(){return State;} public void SetState(State v){this.State=v;}
 public long GetVocab(){return Vocab;} public void SetVocab(long v){this.Vocab=v;}
 public Long GetPosition(){return Position;} public void SetPosition(Long v){this.Position=v;}
 public long GetLimit(){return Limit;} public void SetLimit(long v){this.Limit=v;}
 public PromptMultimodal GetMultimodal(){return Multimodal;} public void SetMultimodal(PromptMultimodal v){this.Multimodal=v;}
}
