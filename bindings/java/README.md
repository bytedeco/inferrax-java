# inferrax — Java bindings

Full Rust-to-Java transpilation **and** bit-exact pure-Java replication of
[inferrax 0.1.0](https://github.com/erfanzar/inferrax), fused with the JavaCPP
`tokenizers`, `safetensors` and `pytorch` (`Qwen3ForCausalLM`) stack.

- Maven: `org.bytedeco:inferrax:0.1.0-1.5.14` (+ `inferrax-native` classifier jar with `libinferrax_jni.so`)
- Entry points: `InferraxRouter` (backend-selecting, default transpiled Rust), `QwenFusionPipeline` (CUDA generation)
- All code under `org.bytedeco.inferrax.*` — transpiled JNI glue/structs at `org.bytedeco.inferrax[.module].*`, interfaces + `AbstractInferrax*` (concrete shared behaviour) + `Replica*` in `org.bytedeco.inferrax.core.*`. PascalCase APIs: `IInferrax*` ← `AbstractInferrax*` ← `<Module>` (transpiled) / `Replica<Module>`
- `pytorch.Tensor` interop via `InferraxTensor` (upstream 0.1.0 uses plain slices + SafeTensors views)

```bash
bash scripts/build.sh && bash scripts/run-cpu.sh && bash scripts/package.sh
MAIN=ChineseDialogueStress bash scripts/run-gpu.sh /path/to/Qwen3-0.6B 100 32 16   # 631.0 tok/s (697.5 first run) on RTX 4060
```

See [doc/USAGE.md](doc/USAGE.md) and [examples/](examples/).
