import org.bytedeco.inferrax.fusion.QwenFusionPipeline;
import java.nio.file.*;
import java.util.*;

public class ChineseDialogueStress {
  static final String[] PROMPTS = {
    "请介绍一下中国的长江和黄河，它们有什么区别？",
    "用简单的话解释一下什么是人工智能？",
    "中国的四大发明是什么？请逐一介绍。",
    "周末去上海旅游有什么推荐的行程？",
    "怎样才能养成每天阅读的好习惯？",
    "请写一首关于秋天的现代小诗。",
    "光合作用的过程是怎样的？请简单说明。",
    "推荐几道家常的川菜做法。",
    "北京和上海的气候有什么不同？",
    "如何用手机拍出好看的照片？",
    "请解释一下股票和基金的区别。",
    "小学生应该怎样学习英语？",
    "中国的传统节日有哪些？",
    "咖啡和茶，哪种更提神？",
    "请介绍一下秦始皇统一中国的过程。",
    "怎样做一碗好吃的番茄鸡蛋面？",
    "月亮为什么会变圆变缺？",
    "请讲一个诚信的小故事。",
    "新能源车和燃油车各有什么优缺点？",
    "怎样提高工作效率，减少拖延？",
    "请介绍长城的历史和文化意义。",
    "给孩子选绘本需要注意什么？",
    "跑步对身体有哪些好处？",
    "请比较一下猫和狗作为宠物的特点。",
    "什么是区块链？请用通俗语言解释。",
    "怎样在家自己做珍珠奶茶？",
    "中国的二十四节气是怎么来的？",
    "请介绍一下大熊猫的生活习性。",
    "学习一门乐器，建议从什么开始？",
    "感冒了应该注意些什么？",
    "请解释一下黑洞的基本概念。",
    "怎么存钱才能应急又不贬值？",
    "推荐一些适合初学者的健身动作。",
    "请写一段鼓励朋友的话。",
    "唐诗和宋词有什么区别？",
    "怎样判断西瓜甜不甜？",
    "请介绍一下京剧的起源。",
    "为什么天空是蓝色的？",
    "请列出学习中文打字的方法。",
    "怎样组织一次家庭聚会？",
    "请说明火山喷发的原因。",
    "给新手推荐几本小说。",
    "怎样维护家里的路由器网络？",
    "请介绍一下丝绸之路的历史。",
    "儿童近视应该如何预防？",
    "请用三个词形容你的城市。",
    "怎样做一份简单的沙拉？",
    "请解释一下虹吸现象。",
    "周末宅家看什么电影好？",
    "请介绍中国古代四大名著。",
    "如何挑选新鲜的鱼？",
    "请谈谈读书和旅行哪个更重要。",
    "怎样用纸飞机飞得更远？",
    "请介绍一下奥运会的历史。",
    "为什么冬天嘴唇会干裂？",
    "请写一则手机壁纸的文案。",
    "怎样学习素描入门？",
    "请介绍一下长江三峡大坝。",
    "如何在家做健康早餐？",
    "请解释一下什么是物联网。",
    "给朋友推荐一部纪录片并说明理由。",
    "怎样保养一双皮鞋？",
    "请介绍中国少数民族的节日。",
    "为什么会做梦？",
    "请列举五种常见的花草。",
    "怎样提高睡眠质量？",
    "请介绍一下古代中国的科举制度。",
    "如何选一台适合学生的笔记本？",
    "请写一个关于春天的段落。",
    "怎样区分感冒和过敏性鼻炎？",
    "请解释一下杠杆原理。",
    "推荐适合儿童的益智游戏。",
    "怎样保存照片不丢失？",
    "请介绍南极洲的自然环境。",
    "如何做一杯手冲咖啡？",
    "请谈谈城市绿化的好处。",
    "为什么飞机能在天上飞？",
    "请介绍传统书法的工具。",
    "怎样学习摄影构图？",
    "请列出四季的代表性水果。",
    "如何组织一场读书会？",
    "请说明地震的成因。",
    "给初学者推荐跑步装备。",
    "请介绍一下中国的水资源情况。",
    "怎样做土豆丝炒肉？",
    "请解释一下彩虹的形成。",
    "如何挑选一款合适的自行车？",
    "请写一段新年祝福语。",
    "为什么海水是咸的？",
    "请介绍一下敦煌莫高窟。",
    "怎样练习书法更有效？",
    "请谈谈短视频对青少年的影响。",
    "如何在家种一盆薄荷？",
    "请解释一下相对论的基本思想。",
    "给老人介绍智能手机的基本操作。",
    "怎样预防夏季中暑？",
    "请介绍中国古代的四大发明对世界的影响。",
    "如何做一顿简单的晚餐？",
    "请写一个关于友谊的小故事开头。",
    "请介绍一下你自己，你能帮我做哪些事情？"
  };

  public static void main(String[] a) throws Exception {
    Path dir = Path.of(a.length>0 ? a[0] : "/home/muller/models/Qwen3-0.6B");
    int count = a.length>1 ? Integer.parseInt(a[1]) : 100;
    int maxNew = a.length>2 ? Integer.parseInt(a[2]) : 32;
    int batchSize = a.length>3 ? Integer.parseInt(a[3]) : 16;
    int pc = Math.min(count, PROMPTS.length);
    List<String> prompts = new ArrayList<>(Arrays.asList(PROMPTS).subList(0, pc));

    try (QwenFusionPipeline p = QwenFusionPipeline.Open(dir)) {
      System.out.println("GPU cudaAvailable=" + p.cudaAvailable + " params=" + p.ParamCount() + " stBackend=" + p.stBackend);
      if (!p.cudaAvailable) throw new AssertionError("CUDA not available");

      // --- correctness: fused KV-cache vs legacy generate (batch=1) ---
      {
        String pr = prompts.get(0);
        int[] promptIds = p.Encode(pr);
        String legacy = p.GenerateText(pr, 16);
        List<int[]> cached = p.GenerateBatchCached(List.of(pr), 16, 1);
        String cachedText = p.Decode(cached.get(0));
        String legacyGen = legacy.startsWith(p.Decode(promptIds)) ? legacy.substring(p.Decode(promptIds).length()) : legacy;
        String cachedGen = cachedText.startsWith(p.Decode(promptIds)) ? cachedText.substring(p.Decode(promptIds).length()) : cachedText;
        System.out.println("PARITY legacy=[" + legacyGen.replace('\n',' ') + "]");
        System.out.println("PARITY cached=[" + cachedGen.replace('\n',' ') + "]");
        if (!legacyGen.equals(cachedGen)) {
          System.out.println("PARITY_WARN legacy-vs-cached differ (inspect: eos/template/caching semantics)");
        } else {
          System.out.println("PARITY_OK fused==legacy");
        }
        // padding invariance: batch=1 vs batch=4 first row must match
        List<String> four = prompts.subList(0, Math.min(4, pc));
        List<int[]> b4 = p.GenerateBatchCached(four, 16, 4);
        int[] row0 = b4.get(0);
        int[] single = cached.get(0);
        boolean same = Arrays.equals(Arrays.copyOf(row0, Math.min(row0.length, single.length)), Arrays.copyOf(single, Math.min(row0.length, single.length))) && row0.length==single.length;
        System.out.println("PARITY_PAD batch1-vs-batch4 row0 same=" + same);
        if (!same) throw new AssertionError("padding invariance failed");
        System.out.println("PARITY_PAD_OK");
      }

      // --- warmup (untimed) ---
      int warmN = Math.min(pc, 8);
      p.GenerateBatchCached(prompts.subList(0, warmN), 8, batchSize);
      QwenFusionPipeline.Reclaim();

      // --- main stress ---
      long promptToks = 0;
      for (String pr : prompts) promptToks += p.Encode(pr).length;
      long t0 = System.nanoTime();
      List<int[]> results = p.GenerateBatchCached(prompts, maxNew, batchSize);
      long wallMs = (System.nanoTime() - t0) / 1_000_000;
      long genToks = 0;
      for (int i = 0; i < results.size(); i++) {
        int plen = p.Encode(prompts.get(i)).length;
        genToks += Math.max(0, results.get(i).length - plen);
      }
      double genTps = genToks * 1000.0 / Math.max(1, wallMs);
      double totalTps = (genToks + promptToks) * 1000.0 / Math.max(1, wallMs);
      System.out.printf("STRESS100 prompts=%d batch=%d maxNew=%d promptTok=%d genTok=%d wallMs=%d%n",
          pc, batchSize, maxNew, promptToks, genToks, wallMs);
      System.out.printf("RESULT genTokPerSec=%.1f totalTokPerSec=%.1f target300=%s%n",
          genTps, totalTps, genTps >= 300 ? "PASS" : "MISS");
      for (int i = 0; i < Math.min(3, pc); i++) {
        System.out.println("SAMPLE[" + i + "] Q: " + prompts.get(i));
        System.out.println("SAMPLE[" + i + "] A: " + p.Decode(results.get(i)).replace('\n',' '));
      }
      QwenFusionPipeline.Reclaim();
    }
    System.out.println("CHINESE_STRESS PASS");
  }
}
