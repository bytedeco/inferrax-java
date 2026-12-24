#!/bin/bash
set -euo pipefail
B=$(cd "$(dirname "$0")/.." && pwd)
RCP="$B/build/classes:$(cat $B/build/cp.txt)"
[ -f /tmp/ep_cp.txt ] && RCP="$RCP:$(cat /tmp/ep_cp.txt)"
L=$HOME/.javacpp/cache/pytorch-2.16.0-1.5.14-linux-x86_64-gpu.jar/org/bytedeco/pytorch/linux-x86_64-gpu
[ -f "$L/libcupti.so.13" ] && export LD_PRELOAD="$L/libcupti.so.13:/usr/lib/x86_64-linux-gnu/libmpi.so.40"
export LD_LIBRARY_PATH=$L:/usr/lib/x86_64-linux-gnu/openmpi/lib:$HOME/.javacpp/cache/tokenizers-0.22.1-1.5.14-linux-x86_64.jar/org/bytedeco/tokenizers/linux-x86_64:$B/inferrax-native/src/main/resources:${LD_LIBRARY_PATH:-}
export PYTORCH_CUDA_ALLOC_CONF=expandable_segments:True
java --enable-native-access=ALL-UNNAMED -Xmx8g -cp "$RCP" -Djava.library.path="$LD_LIBRARY_PATH" ${MAIN:-QwenGpuStress} "$@"
