#!/bin/bash
set -euo pipefail
B=$(cd "$(dirname "$0")/.." && pwd)
bash "$B/scripts/build-native.sh"
M2=$HOME/.m2/repository
CP="$M2/org/bytedeco/pytorch/2.16.0-1.5.14/pytorch-2.16.0-1.5.14.jar:$M2/org/bytedeco/safetensors/0.9.0-1.5.14/safetensors-0.9.0-1.5.14.jar:$M2/org/json/json/20260814/json-20260814.jar:$M2/org/bytedeco/javacpp/1.5.14/javacpp-1.5.14.jar:$M2/org/bytedeco/javacpp/1.5.14/javacpp-1.5.14-linux-x86_64.jar:$M2/org/bytedeco/tokenizers/0.22.1-1.5.14/tokenizers-0.22.1-1.5.14.jar:$M2/org/bytedeco/openblas/0.3.34-1.5.14/openblas-0.3.34-1.5.14.jar:$M2/org/bytedeco/openblas/0.3.34-1.5.14/openblas-0.3.34-1.5.14-linux-x86_64.jar:$M2/org/bytedeco/pytorch/2.16.0-1.5.14/pytorch-2.16.0-1.5.14-linux-x86_64.jar:$M2/org/bytedeco/pytorch/2.16.0-1.5.14/pytorch-2.16.0-1.5.14-linux-x86_64-gpu.jar"
mkdir -p "$B/build"; echo "$CP" > "$B/build/cp.txt"; mkdir -p "$B/build/classes"
javac -cp "$CP" -d "$B/build/classes" $(find "$B/inferrax/src" -name "*.java") $(find "$B/examples" -name "*.java")
echo BUILD_OK
