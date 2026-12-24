#!/usr/bin/env bash
# Build libinferrax_jni.so from this bindings' Rust shim + JNI bridge.
set -euo pipefail
cd "$(dirname "$0")/.."
export PATH="$HOME/.cargo/bin:$PATH"
JAVA_HOME="${JAVA_HOME:-$(dirname $(dirname $(readlink -f $(which javac))))}"
echo "== [1/3] cargo build --release (native/shim, crate nb_inferrax 0.1.0) =="
cargo build --release --manifest-path native/shim/Cargo.toml
STATIC_LIB=native/shim/target/release/libnb_inferrax.a
test -f "$STATIC_LIB" || { echo "missing $STATIC_LIB"; exit 1; }
echo "== [2/3] link JNI bridge =="
OUT=inferrax-native/src/main/resources/libinferrax_jni.so
mkdir -p "$(dirname "$OUT")"
g++ -O2 -fPIC -shared -std=c++17 -I"$JAVA_HOME/include" -I"$JAVA_HOME/include/linux" -Inative/include native/jni/inferrax_jni.cpp "$STATIC_LIB" -lpthread -ldl -o "$OUT"
echo "== [3/3] verify =="
ls -lh "$OUT"; nm -D "$OUT" > /tmp/inferrax_symbols.txt || true; grep -E " T Java_org_bytedeco_inferrax_NativeInferraxJNI" /tmp/inferrax_symbols.txt | head -5 || true
echo "native build OK -> $OUT"
