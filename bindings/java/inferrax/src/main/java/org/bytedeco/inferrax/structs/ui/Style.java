package org.bytedeco.inferrax.structs.ui;
/** Transpiled from Rust `src/ui.rs` struct Style (full field-for-field transpilation). */
public final class Style {
 /** Rust field type: `bool`. */ public boolean Color;
 /** Rust field type: `bool`. */ public boolean Truecolor;
 /** Rust field type: `bool`. */ public boolean Tty;
 public Style(){}
 public Style(boolean p0, boolean p1, boolean p2){
  this.Color=p0;
  this.Truecolor=p1;
  this.Tty=p2;
 }
 public boolean GetColor(){return Color;} public void SetColor(boolean v){this.Color=v;}
 public boolean GetTruecolor(){return Truecolor;} public void SetTruecolor(boolean v){this.Truecolor=v;}
 public boolean GetTty(){return Tty;} public void SetTty(boolean v){this.Tty=v;}
}
