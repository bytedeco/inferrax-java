#!/usr/bin/env bash
# Build native .so then Maven-install org.bytedeco:inferrax{-native}:0.1.0-1.5.14 to ~/.m2
set -euo pipefail
cd "$(dirname "$0")/.."
bash scripts/build-native.sh
mvn -q clean install -DskipTests
echo "== artifacts =="
ls -lh inferrax/target/*.jar inferrax-native/target/*.jar
