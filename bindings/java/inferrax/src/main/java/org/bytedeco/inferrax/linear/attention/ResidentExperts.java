package org.bytedeco.inferrax.linear.attention;
import org.bytedeco.inferrax.Triple;
import org.bytedeco.inferrax.linear.Packed;
/** Transpiled from Rust `src/linear/attention.rs` struct ResidentExperts (full field-for-field transpilation). */
public final class ResidentExperts {
 /** Rust field type: `Cow<'a, [[u64; 3]]>`. */ public long[][] Addrs;
 /** Rust field type: `Option<Rc<super::Packed>>`. */ public Packed TableBuf;
 /** Rust field type: `Option<(u64, [u64; 3], Rc<[[u32; 3]; 256]>)>`. */ public Triple<Long, long[], Object[]> SlotMap;
 /** Rust field type: `Cow<'a, [*mut c_void]>`. */ public long[] Resources;
 /** Rust field type: `usize`. */ public long Hidden;
 /** Rust field type: `usize`. */ public long K;
 /** Rust field type: `bool`. */ public boolean Normalize;
 /** Rust field type: `u32`. */ public int Flags;
 /** Rust field type: `usize`. */ public long SelectedStart;
 /** Rust field type: `usize`. */ public long SelectedEnd;
 public ResidentExperts(){}
 public ResidentExperts(long[][] p0, Packed p1, Triple<Long, long[], Object[]> p2, long[] p3, long p4, long p5, boolean p6, int p7, long p8, long p9){
  this.Addrs=p0;
  this.TableBuf=p1;
  this.SlotMap=p2;
  this.Resources=p3;
  this.Hidden=p4;
  this.K=p5;
  this.Normalize=p6;
  this.Flags=p7;
  this.SelectedStart=p8;
  this.SelectedEnd=p9;
 }
 public long[][] GetAddrs(){return Addrs;} public void SetAddrs(long[][] v){this.Addrs=v;}
 public Packed GetTableBuf(){return TableBuf;} public void SetTableBuf(Packed v){this.TableBuf=v;}
 public Triple<Long, long[], Object[]> GetSlotMap(){return SlotMap;} public void SetSlotMap(Triple<Long, long[], Object[]> v){this.SlotMap=v;}
 public long[] GetResources(){return Resources;} public void SetResources(long[] v){this.Resources=v;}
 public long GetHidden(){return Hidden;} public void SetHidden(long v){this.Hidden=v;}
 public long GetK(){return K;} public void SetK(long v){this.K=v;}
 public boolean GetNormalize(){return Normalize;} public void SetNormalize(boolean v){this.Normalize=v;}
 public int GetFlags(){return Flags;} public void SetFlags(int v){this.Flags=v;}
 public long GetSelectedStart(){return SelectedStart;} public void SetSelectedStart(long v){this.SelectedStart=v;}
 public long GetSelectedEnd(){return SelectedEnd;} public void SetSelectedEnd(long v){this.SelectedEnd=v;}
}
