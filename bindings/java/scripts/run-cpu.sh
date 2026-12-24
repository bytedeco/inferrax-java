#!/bin/bash
set -euo pipefail
B=$(cd "$(dirname "$0")/.." && pwd)
CP=$(cat "$B/build/cp.txt")
J="java --enable-native-access=ALL-UNNAMED -Djava.library.path=$B/inferrax-native/src/main/resources -cp $B/build/classes:$CP"
$J Ex1QuantOlympics
$J Ex2MoeSlruCheckpoint /home/muller/models/Qwen3-0.6B
$J Ex3ContinuousBatchScheduler
$J ParityStress 50000
$J FullModuleParity
$J TensorInteropExample
echo ALL_CPU_PASS
