package org.bytedeco.inferrax.structs.ui;
/** Transpiled from Rust `src/ui.rs` struct WinSize (full field-for-field transpilation). */
public final class WinSize {
 /** Rust field type: `u16`. */ public int WsRow;
 /** Rust field type: `u16`. */ public int WsCol;
 /** Rust field type: `u16`. */ public int WsXpixel;
 /** Rust field type: `u16`. */ public int WsYpixel;
 public WinSize(){}
 public WinSize(int p0, int p1, int p2, int p3){
  this.WsRow=p0;
  this.WsCol=p1;
  this.WsXpixel=p2;
  this.WsYpixel=p3;
 }
 public int GetWsRow(){return WsRow;} public void SetWsRow(int v){this.WsRow=v;}
 public int GetWsCol(){return WsCol;} public void SetWsCol(int v){this.WsCol=v;}
 public int GetWsXpixel(){return WsXpixel;} public void SetWsXpixel(int v){this.WsXpixel=v;}
 public int GetWsYpixel(){return WsYpixel;} public void SetWsYpixel(int v){this.WsYpixel=v;}
}
