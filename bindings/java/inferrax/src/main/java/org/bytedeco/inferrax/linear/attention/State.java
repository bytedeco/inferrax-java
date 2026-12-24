package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.lib.Shape;
import org.bytedeco.inferrax.lib.Weights;
import org.bytedeco.inferrax.linear.Packed;
import org.bytedeco.inferrax.linear.attention.prefix.Recording;
/** Transpiled from Rust `src/linear/attention.rs` struct State (full field-for-field transpilation). */
public final class State {
 /** Rust field type: `Shape`. */ public Shape Shape;
 /** Rust field type: `QsaShape`. */ public QsaShape Qsa;
 /** Rust field type: `Rc<Vec<f32>>`. */ public float[] Weights;
 /** Rust field type: `Option<Rc<super::Packed>>`. */ public Packed WeightsBuf;
 /** Rust field type: `*mut c_void`. */ public long Pool;
 /** Rust field type: `*mut c_void`. */ public long Memory;
 /** Rust field type: `*mut c_void`. */ public long Backup;
 /** Rust field type: `*mut c_void`. */ public long QsaRawK;
 /** Rust field type: `*mut c_void`. */ public long QsaBlockK;
 /** Rust field type: `u32`. */ public int QkSlot;
 /** Rust field type: `u32`. */ public int BackupQkSlot;
 /** Rust field type: `Option<Recording>`. */ public Recording Recording;
 /** Rust field type: `bool`. */ public boolean FromBackup;
 /** Rust field type: `bool`. */ public boolean Poisoned;
 /** Rust field type: `usize`. */ public long MaxPos;
 public State(){}
 public State(Shape p0, QsaShape p1, float[] p2, Packed p3, long p4, long p5, long p6, long p7, long p8, int p9, int p10, Recording p11, boolean p12, boolean p13, long p14){
  this.Shape=p0;
  this.Qsa=p1;
  this.Weights=p2;
  this.WeightsBuf=p3;
  this.Pool=p4;
  this.Memory=p5;
  this.Backup=p6;
  this.QsaRawK=p7;
  this.QsaBlockK=p8;
  this.QkSlot=p9;
  this.BackupQkSlot=p10;
  this.Recording=p11;
  this.FromBackup=p12;
  this.Poisoned=p13;
  this.MaxPos=p14;
 }
 public Shape GetShape(){return Shape;} public void SetShape(Shape v){this.Shape=v;}
 public QsaShape GetQsa(){return Qsa;} public void SetQsa(QsaShape v){this.Qsa=v;}
 public float[] GetWeights(){return Weights;} public void SetWeights(float[] v){this.Weights=v;}
 public Packed GetWeightsBuf(){return WeightsBuf;} public void SetWeightsBuf(Packed v){this.WeightsBuf=v;}
 public long GetPool(){return Pool;} public void SetPool(long v){this.Pool=v;}
 public long GetMemory(){return Memory;} public void SetMemory(long v){this.Memory=v;}
 public long GetBackup(){return Backup;} public void SetBackup(long v){this.Backup=v;}
 public long GetQsaRawK(){return QsaRawK;} public void SetQsaRawK(long v){this.QsaRawK=v;}
 public long GetQsaBlockK(){return QsaBlockK;} public void SetQsaBlockK(long v){this.QsaBlockK=v;}
 public int GetQkSlot(){return QkSlot;} public void SetQkSlot(int v){this.QkSlot=v;}
 public int GetBackupQkSlot(){return BackupQkSlot;} public void SetBackupQkSlot(int v){this.BackupQkSlot=v;}
 public Recording GetRecording(){return Recording;} public void SetRecording(Recording v){this.Recording=v;}
 public boolean GetFromBackup(){return FromBackup;} public void SetFromBackup(boolean v){this.FromBackup=v;}
 public boolean GetPoisoned(){return Poisoned;} public void SetPoisoned(boolean v){this.Poisoned=v;}
 public long GetMaxPos(){return MaxPos;} public void SetMaxPos(long v){this.MaxPos=v;}
}
