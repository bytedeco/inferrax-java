package org.bytedeco.inferrax.dflash2;
import org.bytedeco.inferrax.decoder.State;
/** Transpiled from Rust `src/dflash2.rs` struct Session (full field-for-field transpilation). */
public final class Session {
 /** Rust field type: `NonNull<c_void>`. */ public long State;
 /** Rust field type: `usize`. */ public long Fed;
 /** Rust field type: `Vec<f32>`. */ public float[] Pending;
 /** Rust field type: `usize`. */ public long ConcatDim;
 /** Rust field type: `usize`. */ public long Window;
 /** Rust field type: `f32`. */ public float Sharp;
 /** Rust field type: `f32`. */ public float EstDraftMs;
 /** Rust field type: `DepthModel`. */ public DepthModel DepthModel;
 /** Rust field type: `f32`. */ public float EmaChosen;
 /** Rust field type: `u8`. */ public int FullAcceptStreak;
 /** Rust field type: `[f32; 8]`. */ public float[] LastProbs;
 /** Rust field type: `usize`. */ public long LastProposed;
 /** Rust field type: `u32`. */ public int SeenMaxRegular;
 /** Rust field type: `u32`. */ public int TailStart;
 /** Rust field type: `Vec<f32>`. */ public float[] BlockEmbeds;
 /** Rust field type: `Vec<f32>`. */ public float[] OutProj;
 /** Rust field type: `Vec<u32>`. */ public int[] TopkIds;
 /** Rust field type: `Vec<f32>`. */ public float[] TopkVals;
 /** Rust field type: `Vec<f32>`. */ public float[] Ph;
 public Session(){}
 public Session(long p0, long p1, float[] p2, long p3, long p4, float p5, float p6, DepthModel p7, float p8, int p9, float[] p10, long p11, int p12, int p13, float[] p14, float[] p15, int[] p16, float[] p17, float[] p18){
  this.State=p0;
  this.Fed=p1;
  this.Pending=p2;
  this.ConcatDim=p3;
  this.Window=p4;
  this.Sharp=p5;
  this.EstDraftMs=p6;
  this.DepthModel=p7;
  this.EmaChosen=p8;
  this.FullAcceptStreak=p9;
  this.LastProbs=p10;
  this.LastProposed=p11;
  this.SeenMaxRegular=p12;
  this.TailStart=p13;
  this.BlockEmbeds=p14;
  this.OutProj=p15;
  this.TopkIds=p16;
  this.TopkVals=p17;
  this.Ph=p18;
 }
 public long GetState(){return State;} public void SetState(long v){this.State=v;}
 public long GetFed(){return Fed;} public void SetFed(long v){this.Fed=v;}
 public float[] GetPending(){return Pending;} public void SetPending(float[] v){this.Pending=v;}
 public long GetConcatDim(){return ConcatDim;} public void SetConcatDim(long v){this.ConcatDim=v;}
 public long GetWindow(){return Window;} public void SetWindow(long v){this.Window=v;}
 public float GetSharp(){return Sharp;} public void SetSharp(float v){this.Sharp=v;}
 public float GetEstDraftMs(){return EstDraftMs;} public void SetEstDraftMs(float v){this.EstDraftMs=v;}
 public DepthModel GetDepthModel(){return DepthModel;} public void SetDepthModel(DepthModel v){this.DepthModel=v;}
 public float GetEmaChosen(){return EmaChosen;} public void SetEmaChosen(float v){this.EmaChosen=v;}
 public int GetFullAcceptStreak(){return FullAcceptStreak;} public void SetFullAcceptStreak(int v){this.FullAcceptStreak=v;}
 public float[] GetLastProbs(){return LastProbs;} public void SetLastProbs(float[] v){this.LastProbs=v;}
 public long GetLastProposed(){return LastProposed;} public void SetLastProposed(long v){this.LastProposed=v;}
 public int GetSeenMaxRegular(){return SeenMaxRegular;} public void SetSeenMaxRegular(int v){this.SeenMaxRegular=v;}
 public int GetTailStart(){return TailStart;} public void SetTailStart(int v){this.TailStart=v;}
 public float[] GetBlockEmbeds(){return BlockEmbeds;} public void SetBlockEmbeds(float[] v){this.BlockEmbeds=v;}
 public float[] GetOutProj(){return OutProj;} public void SetOutProj(float[] v){this.OutProj=v;}
 public int[] GetTopkIds(){return TopkIds;} public void SetTopkIds(int[] v){this.TopkIds=v;}
 public float[] GetTopkVals(){return TopkVals;} public void SetTopkVals(float[] v){this.TopkVals=v;}
 public float[] GetPh(){return Ph;} public void SetPh(float[] v){this.Ph=v;}
}
