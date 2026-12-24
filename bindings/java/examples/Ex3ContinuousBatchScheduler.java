
import org.bytedeco.inferrax.transpiled.*;
import org.bytedeco.inferrax.replica.*;
import org.bytedeco.inferrax.router.InferraxRouter;
import java.util.*;
public class Ex3ContinuousBatchScheduler {
 static List<String> runScenario(org.bytedeco.inferrax.api.IInferraxScheduler s){
  List<String> log=new ArrayList<>();
  s.Submit("a", new int[]{1,2,3,4,5}, 3);
  s.Submit("b", new int[]{1,2,3,9,9}, 2);
  s.Submit("c", new int[]{7,7}, 1);
  for(int turn=0;turn<12 && !s.IsEmpty();turn++){
    var plan=s.Plan();
    Map<String,Integer> next=new HashMap<>();
    for(var f: plan){ log.add("plan "+f.Id()+" tok="+Arrays.toString(f.Tokens())+" emit="+f.Emit()); if(f.Emit()) next.put(f.Id(), f.Id().equals("a")?42: f.Id().equals("b")?43: 99); }
    var ev=s.Commit(next);
    for(var e: ev) log.add("event "+e.Id()+" tok="+e.Token()+" fin="+e.Finished()+" err="+e.Error());
  }
  log.add("stats "+s.StatsJson());
  // prefix-cache hit: resubmit a's prompt prefix (a finished tokens 1,2,3,4,5 cached)
  int cached=s.Submit("d", new int[]{1,2,3,4,5,6}, 1);
  log.add("resubmit d cached="+cached);
  for(int turn=0;turn<4 && !s.IsEmpty();turn++){ var plan=s.Plan(); Map<String,Integer> next=new HashMap<>(); for(var f:plan){ if(f.Emit())next.put(f.Id(),42);} var ev=s.Commit(next); for(var e:ev)log.add("event2 "+e); }
  log.add("stats2 "+s.StatsJson());
  // cancel path
  s.Submit("x", new int[]{5,5,5}, 5);
  s.Cancel("x");
  var plan=s.Plan(); var ev=s.Commit(Map.of());
  for(var e:ev) log.add("cancel-event "+e);
  log.add("empty="+s.IsEmpty()+" stats3="+s.StatsJson());
  return log;
 }
 public static void main(String[] a){
  List<String> lt, lr;
  try(var s=InferraxRouter.CreateScheduler(100, List.of(99), 4096, 2, 4, 8, InferraxRouter.Backend.TRANSPILED)){ lt=runScenario(s); }
  try(var s=InferraxRouter.CreateScheduler(100, List.of(99), 4096, 2, 4, 8, InferraxRouter.Backend.REPLICA)){ lr=runScenario(s); }
  System.out.println("EX3 transpiled log:"); lt.forEach(l->System.out.println("  T "+l));
  System.out.println("EX3 replica log:"); lr.forEach(l->System.out.println("  R "+l));
  // normalize: stats keys order may differ; compare event/plan lines only
  List<String> ft=lt.stream().filter(l->l.startsWith("plan")||l.startsWith("event")||l.startsWith("resubmit")||l.startsWith("cancel")||l.startsWith("empty")).toList();
  List<String> fr=lr.stream().filter(l->l.startsWith("plan")||l.startsWith("event")||l.startsWith("resubmit")||l.startsWith("cancel")||l.startsWith("empty")).toList();
  // strip stats suffix from empty line (contains statsJson in both, may differ in hit counters naming only)
  ft=ft.stream().map(l->l.startsWith("empty")?"empty":l).toList(); fr=fr.stream().map(l->l.startsWith("empty")?"empty":l).toList();
  if(!ft.equals(fr)){ System.out.println("EX3 DIFF transpiled vs replica"); for(int i=0;i<Math.max(ft.size(),fr.size());i++){ String x=i<ft.size()?ft.get(i):"<none>", y=i<fr.size()?fr.get(i):"<none>"; if(!x.equals(y)) System.out.println("  ["+i+"] T="+x+"  R="+y); } throw new AssertionError("scheduler parity mismatch"); }
  System.out.println("EX3 PASS");
 }
}
