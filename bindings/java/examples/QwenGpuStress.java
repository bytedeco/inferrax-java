
import org.bytedeco.inferrax.fusion.QwenFusionPipeline;
import java.nio.file.*;
public class QwenGpuStress {
 public static void main(String[] a)throws Exception{
  Path dir=Path.of(a.length>0?a[0]:"/home/muller/models/Qwen3-0.6B");
  int maxNew=a.length>1?Integer.parseInt(a[1]):32;
  int reps=a.length>2?Integer.parseInt(a[2]):5;
  try(QwenFusionPipeline p=QwenFusionPipeline.Open(dir)){
    System.out.println("GPU cudaAvailable="+p.cudaAvailable+" params="+p.ParamCount()+" stBackend="+p.stBackend);
    String[] prompts={"The capital of France is","Hello, my name is","Water is made of hydrogen and"};
    long totalTok=0; long t0=System.nanoTime();
    for(int r=0;r<reps;r++) for(String pr:prompts){
      String out=p.GenerateText(pr,maxNew);
      totalTok+=maxNew;
      System.out.println("GEN_OUT ["+pr+"] -> "+out.replace('\n',' '));
    }
    // greedy-next path (single forward + inferrax greedy)
    int[] ids=p.Encode("The capital of France is");
    long g0=System.nanoTime(); int nxt=p.GreedyNext(ids); long gms=(System.nanoTime()-g0)/1000000;
    System.out.println("GREEDY_NEXT "+nxt+" tok='"+p.Decode(new int[]{nxt})+"' forwardMs="+gms);
    long wall=(System.nanoTime()-t0)/1000000;
    System.out.printf("GPU_STRESS totalGen=%d wallMs=%d genTokPerSec=%.1f%n", totalTok, wall, totalTok*1000.0/Math.max(1,wall));
  }
  System.out.println("QWEN_GPU_STRESS PASS");
 }
}
