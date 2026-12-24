# inferrax Java bindings — Usage

Java bindings for **inferrax 0.1.0** (`erfanzar/inferrax`, `Cargo.toml: version = "0.1.0"`, edition 2024).
Two legs, one unified PascalCase API, defaulting to the transpiled Rust backend:

| Leg | Package | Implementation |
|---|---|---|
| Transpiled | `org.bytedeco.inferrax.transpiled` | Rust portable cores → C ABI (`libnb_inferrax.a`) → JNI (`libinferrax_jni.so`) |
| Replica | `org.bytedeco.inferrax.replica` | Pure-Java bit-exact replication (no native code) |
| Router | `org.bytedeco.inferrax.router.InferraxRouter` | Backend selection, default `TRANSPILED`; maps to `SafetensorsRouter.Backend` |
| Fusion | `org.bytedeco.inferrax.fusion.QwenFusionPipeline` | `FastTokenizer` + zero-copy `WeightLoader` + `Qwen3ForCausalLM` (CUDA) |
| API | `org.bytedeco.inferrax.api` | `IInferrax{QuantMatrix,Checkpoint,Scheduler,Codecs}`, `AbstractInferrax*`, `InferraxTensor`, `InferraxVersion` |

Inheritance: `IInferrax*` ← `AbstractInferrax*` ← `Transpiled*` / `Replica*`.
All public interface methods are PascalCase (`Rows()`, `Matmul()`, `Submit()`, `Plan()`, `Commit()`, …);
only JDK/external receivers keep lowercase (`close()`, `Map.isEmpty()`, `FastTokenizer.decode()`).

## Version alignment (verified against upstream 0.1.0)

- Artifact: `org.bytedeco:inferrax:0.1.0-1.5.14` (`InferraxVersion.ArtifactVersion`), shim crate `nb_inferrax 0.1.0`.
- Covered (portable, platform-independent): all 12 `QuantFormat`s + 256-byte plane layout, scalar codecs
  (BF16/FP16/UE8M0/FP4-E2M1/FP8-E4M3), greedy token, MoE reference + SLRU expert cache, checkpoint
  (SafeTensors mmap reader, affine/native-quant metadata, KV-FP16/target-quant/act-quant settings),
  continuous-batching scheduler (FCFS token budget, LCP prefix cache, plan/commit), Qwen4 math
  (grouped RMSNorm, HC mix/inject, PLE gate), ShortConv, lookahead proposal, fixture generation.
- Not covered: Metal 4.1 GPU kernels/UI/server (`native/*.metal`, `server.rs`, `ui.rs`) — Apple-Silicon only;
  GPU execution on Linux goes through PyTorch CUDA (`QwenFusionPipeline`) instead.

## Tensor interoperability

Upstream inferrax 0.1.0 has **no standalone Tensor type** — portable cores take `&[f32]`/`&[u8]` slices and
checkpoint views are `safetensors::Dtype`/`SafeTensors`. The Java side therefore bridges plain arrays with
`org.bytedeco.pytorch.Tensor` via `org.bytedeco.inferrax.api.InferraxTensor` (PascalCase):

```java
Tensor w = InferraxTensor.FromFloatArray(weights, rows, cols);   // float[] -> Tensor (caller owns it)
float[] host = InferraxTensor.ToFloatArray(w);                    // Tensor -> float[] (detach/cpu/contiguous)
IInferraxQuantMatrix m = InferraxRouter.QuantFromF32(fmt, rows, cols, host); // either backend
Tensor packed = InferraxTensor.FromBytes(m.Bytes(), m.BytesLen()); // quantized planes -> Tensor
byte[] planes = InferraxTensor.ToByteArray(packed);
```

SafeTensors-backed flows need no conversion: `InferraxRouter.OpenCheckpoint(dir)` returns an
`IInferraxCheckpoint` whose `Row(...)`/`Linear(...)` return `float[]` ready for `InferraxTensor`.

## Quick start

```java
import org.bytedeco.inferrax.router.*;
import org.bytedeco.inferrax.api.*;
import org.bytedeco.inferrax.transpiled.QuantFormat;

try (IInferraxQuantMatrix m = InferraxRouter.QuantFromF32(QuantFormat.MXFP4, 8, 128, w)) {
  float[] y = m.Matmul(x);
}
try (IInferraxScheduler s = InferraxRouter.CreateScheduler(151936, List.of(151645), 4096, 2, 100, 8)) {
  s.Submit("a", new int[]{1,2,3}, 32);
  var feeds = s.Plan(); var events = s.Commit(Map.of("a", 42));
}
```

## Build, package, run

```bash
bash scripts/build.sh       # native .so + javac (glue + examples) -> build/classes, BUILD_OK
bash scripts/run-cpu.sh     # Ex1/Ex2/Ex3 + ParityStress + TensorInteropExample on both backends
bash scripts/package.sh     # build-native + mvn install -> ~/.m2 org.bytedeco:inferrax{,-native}:0.1.0-1.5.14
MAIN=ChineseDialogueStress bash scripts/run-gpu.sh /path/to/Qwen3-0.6B 100 32 16
```

`run-gpu.sh` requires a CUDA PyTorch JavaCPP runtime and a Hugging Face Qwen3 checkpoint directory
(tokenizer + safetensors). `Ex2MoeSlruCheckpoint` likewise takes a checkpoint dir argument.

## GPU benchmark (measured)

Qwen3-0.6B (0.75B params), RTX 4060 Laptop 8 GiB, BF16, batch 16, fused KV-cache batched decoding
(preallocated `[B,8,maxLen,128]` cache, fused SDPA, left-pad with negative RoPE offsets):

```
STRESS100 prompts=100 batch=16 maxNew=32 promptTok=734 genTok=3200 wallMs=5071 (fork re-run; 4588 first run)
RESULT genTokPerSec=631.0 totalTokPerSec=775.8 target300=PASS
PARITY_OK fused==legacy (bit-identical greedy continuation)  PARITY_PAD_OK
```

See `examples/ChineseDialogueStress.java` (100 Chinese dialogues),
`examples/Ex1QuantOlympics.java` (12-format matrix olympics),
`examples/Ex2MoeSlruCheckpoint.java` (MoE reference + checkpoint/SLRU),
`examples/Ex3ContinuousBatchScheduler.java` (scheduler lifecycle),
`examples/TensorInteropExample.java` (`pytorch.Tensor` interop).
