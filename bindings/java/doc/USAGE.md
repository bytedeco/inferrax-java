# inferrax Java bindings — Usage

Java bindings for **inferrax 0.1.0** (`erfanzar/inferrax`, `Cargo.toml: version = "0.1.0"`, edition 2024).
Two legs, one unified PascalCase API, defaulting to the transpiled Rust backend:

| Leg | Package | Implementation |
|---|---|---|
| Transpiled | `org.bytedeco.inferrax` (JNI glue) | Rust portable cores → C ABI (`libnb_inferrax.a`) → JNI (`libinferrax_jni.so`) |
| Replica | `org.bytedeco.inferrax.core.Replica*` | Pure-Java bit-exact replication (no native code) |
| Router | `org.bytedeco.inferrax.InferraxRouter` | Backend selection, default `TRANSPILED`; maps to `SafetensorsRouter.Backend` |
| Fusion | `org.bytedeco.inferrax.QwenFusionPipeline` | `FastTokenizer` + zero-copy `WeightLoader` + `Qwen3ForCausalLM` (CUDA) |
| API | `org.bytedeco.inferrax.core` (interfaces/abstract) + `org.bytedeco.inferrax` (glue, structs in subpackages) | `IInferrax{QuantMatrix,Checkpoint,Scheduler,Codecs,Decoder,Generation,Linear,Prism,Qwen,Qwen35,Qwen4,Fixture,Quant,Mistral5,Dflash2,Experts,Vision,Ui,Server,Surgecore}`, `AbstractInferrax*`, `InferraxTensor`, `InferraxVersion` |

Inheritance: `org.bytedeco.inferrax.core.IInferrax*` ← `org.bytedeco.inferrax.core.AbstractInferrax*` (concrete shared behaviour: validation, delegate/replica-oracle defaults) ← `org.bytedeco.inferrax.<Module>` (transpiled JNI) / `org.bytedeco.inferrax.core.Replica<Module>` (pure Java). All code lives under `org.bytedeco.inferrax.*`; structs are flattened under `org.bytedeco.inferrax.<module>.*`.
All public interface methods are PascalCase (`Rows()`, `Matmul()`, `Submit()`, `Plan()`, `Commit()`, …);
only JDK/external receivers keep lowercase (`close()`, `Map.isEmpty()`, `FastTokenizer.decode()`).

## Version alignment (verified against upstream 0.1.0)

- Artifact: `org.bytedeco:inferrax:0.1.0-1.5.14` (`InferraxVersion.ArtifactVersion`), shim crate `nb_inferrax 0.1.0`.
- Covered (full-module transpilation, every `src/` + `vendor/surgecore/src/` module): all 12 `QuantFormat`s
  + 256-byte plane layout, scalar codecs (BF16/FP16/UE8M0/FP4-E2M1/FP8-E4M3), checkpoint, scheduler,
  and one PascalCase `IInferrax<Module>` / `AbstractInferrax<Module>` / `<Module>` (transpiled) / `Replica<Module>`
  quartet per module — `decoder` (greedy, verify-prefix), `generation` (SIGINT bridge, CLI positive parsing),
  `linear` (all-finite, MemoryStats, prefill constants), `prism` (Sylvester-Walsh signed Hadamard 512–4096),
  `qwen` (RMSNorm offset), `qwen35` (norm-offset convention), `qwen4` (sigmoid, ShortConv planes, NGram rows),
  `fixture` (xorshift32 fixture + max-error tolerance), `quant` (format count, ActQuantMode names),
  `mistral5` (wide residual streams, GDP delta-product, gated RMSNorm, clamped squared-ReLU, MoE routing,
  depthwise conv, decay, KV-attend), `dflash2` (CPU top-k, sharpness calibration, EWLS DepthModel + Dinkelbach
  depth choice), `experts` (two-segment SLRU probation/protected cache), `vision` (FNV-1a64, base64 decode,
  HF smart_resize, 2-bit MRoPE axis bits, multimodal positions), `ui` (ANSI visible/truncate/fit, clock/bytes/num
  formatting, tok/s, sparkline levels, terminal size), `server` (total memory, default expert-cache sizing,
  suffix/prefix streaming overlap), `surgecore` (cdiv, kind-from-code, pages-per-shard, LEB128 zigzag varint,
  128-bit chained page keys). Each module is reachable via `InferraxRouter.<Module>(Backend)` (and no-arg defaults).
  Bit-exactness of every module is asserted by `examples/FullModuleParity.java` (`FULL_MODULE_PARITY PASS`).
- Native JAR: `scripts/package.sh` now packs `libinferrax_jni.so` into BOTH the default
  `inferrax-native-0.1.0-1.5.14.jar` and the `linux-x86_64` classifier JAR (verified with `jar tf`);
  previously the default JAR excluded `**/*.so`. Upstream GPU kernels that are Apple-Silicon-only
  (`.metal` shaders) are not transpiled — on Linux GPU execution goes through PyTorch CUDA (`QwenFusionPipeline`).

## Tensor interoperability

Upstream inferrax 0.1.0 has **no standalone Tensor type** — portable cores take `&[f32]`/`&[u8]` slices and
checkpoint views are `safetensors::Dtype`/`SafeTensors`. The Java side therefore bridges plain arrays with
`org.bytedeco.pytorch.Tensor` via `org.bytedeco.inferrax.InferraxTensor` (PascalCase):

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
import org.bytedeco.inferrax.*;
import org.bytedeco.inferrax.core.*;
import org.bytedeco.inferrax.QuantFormat;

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
bash scripts/run-cpu.sh     # Ex1/Ex2/Ex3 + ParityStress + FullModuleParity + TensorInteropExample on both backends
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
RESULT genTokPerSec=609.8 totalTokPerSec=749.6 target300=PASS  (full-module re-run, wallMs=5248)
PARITY_OK fused==legacy (bit-identical greedy continuation)  PARITY_PAD_OK
```

See `examples/ChineseDialogueStress.java` (100 Chinese dialogues),
`examples/Ex1QuantOlympics.java` (12-format matrix olympics),
`examples/Ex2MoeSlruCheckpoint.java` (MoE reference + checkpoint/SLRU),
`examples/Ex3ContinuousBatchScheduler.java` (scheduler lifecycle),
`examples/TensorInteropExample.java` (`pytorch.Tensor` interop),
`examples/FullModuleParity.java` (bit-exact transpiled-vs-replica parity for all 16 modules).
