package org.bytedeco.inferrax.core;
/** vision.rs pure helpers: FNV-1a64, HF smart_resize, image-size caps. Base64/MRoPE/multimodal layout are backend primitives. */
public abstract class AbstractInferraxVision implements IInferraxVision {
 public long Fnv1a64(byte[] bytes){
  long h=0xcbf29ce484222325L;
  for(byte b:bytes){h^=(b&0xffL);h*=0x100000001b3L;}
  return h;
 }
 public int[] SmartResize(int height,int width,int factor,int minPixels,int maxPixels){
  if(height<=0||width<=0||factor<=0)throw new IllegalArgumentException("invalid image or factor dimensions");
  double hi=Math.max(height,width),lo=Math.min(height,width);
  if(hi/lo>200.0)throw new IllegalArgumentException(String.format("image aspect ratio %.1f exceeds 200:1 limit",hi/lo));
  double f=factor,hf=height,wf=width;
  long hb=(long)(Math.max(1,Math.round(hf/f)))*(long)factor;
  long wb=(long)(Math.max(1,Math.round(wf/f)))*(long)factor;
  if(hb*wb>maxPixels){double beta=Math.sqrt((hf*wf)/maxPixels);hb=(long)(Math.max(1,Math.floor(hf/beta/f)))*factor;wb=(long)(Math.max(1,Math.floor(wf/beta/f)))*factor;}
  else if(hb*wb<minPixels){double beta=Math.sqrt(((double)minPixels)/(hf*wf));hb=(long)(Math.max(1,Math.ceil(hf/f*beta)))*factor;wb=(long)(Math.max(1,Math.ceil(wf/beta/f)))*factor;}
  return new int[]{(int)hb,(int)wb};
 }
 public long MaxImageFileBytes(){return 32L<<20;}
 public int DefaultMaxPixelsCap(){return 4194304;}
}
