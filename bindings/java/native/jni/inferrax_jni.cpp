#include <jni.h>
#include "inferrax.h"
#include <cstdint>
#include <cstring>

extern "C" {

static void throw_err(JNIEnv* env){ const char* e=nb_inferrax_last_error(); jclass c=env->FindClass("java/lang/RuntimeException"); if(c) env->ThrowNew(c, e?e:"inferrax native error"); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatCount(JNIEnv* env, jclass clazz) {
  auto r=nb_inferrax_format_count();
  return (jint)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatName(JNIEnv* env, jclass clazz, jint a0) {
  const char* r=nb_inferrax_format_name(a0);
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatParse(JNIEnv* env, jclass clazz, jstring a0) {
  const char* s0= env->GetStringUTFChars(a0,nullptr);
  auto r=nb_inferrax_format_parse(s0);
  if(s0) env->ReleaseStringUTFChars(a0,s0);
  return (jint)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatBitsPerWeight(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_format_bits_per_weight(a0);
  return (jfloat)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatNominalBits(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_format_nominal_bits(a0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatColsAlignment(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_format_cols_alignment(a0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFormatHasNativeNax(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_format_has_native_nax(a0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxActquantParse(JNIEnv* env, jclass clazz, jstring a0) {
  const char* s0= env->GetStringUTFChars(a0,nullptr);
  auto r=nb_inferrax_actquant_parse(s0);
  if(s0) env->ReleaseStringUTFChars(a0,s0);
  return (jint)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxActquantName(JNIEnv* env, jclass clazz, jint a0) {
  const char* r=nb_inferrax_actquant_name(a0);
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxLastError(JNIEnv* env, jclass clazz) {
  const char* r=nb_inferrax_last_error();
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxLayout(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jlongArray a3) {
  jlong* l3= a3?env->GetLongArrayElements(a3,nullptr):nullptr;
  auto r=nb_inferrax_layout(a0, a1, a2, reinterpret_cast<int64_t*>(l3));
  if(l3) env->ReleaseLongArrayElements(a3,l3,0);
  return (jint)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxBf16ToF32(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_bf16_to_f32(a0);
  return (jfloat)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxF32ToBf16(JNIEnv* env, jclass clazz, jfloat a0) {
  auto r=nb_inferrax_f32_to_bf16(a0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxF32ToF16(JNIEnv* env, jclass clazz, jfloat a0) {
  auto r=nb_inferrax_f32_to_f16(a0);
  return (jint)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxF16ToF32(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_f16_to_f32(a0);
  return (jfloat)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxF32ToUe8m0Ceil(JNIEnv* env, jclass clazz, jfloat a0) {
  auto r=nb_inferrax_f32_to_ue8m0_ceil(a0);
  return (jint)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUe8m0ToF32(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_ue8m0_to_f32(a0);
  return (jfloat)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFp4E2m1ToF32(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_fp4_e2m1_to_f32(a0);
  return (jfloat)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxF32ToFp4E2m1(JNIEnv* env, jclass clazz, jfloat a0) {
  auto r=nb_inferrax_f32_to_fp4_e2m1(a0);
  return (jint)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFp8E4m3ToF32(JNIEnv* env, jclass clazz, jint a0) {
  auto r=nb_inferrax_fp8_e4m3_to_f32(a0);
  return (jfloat)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxF32ToFp8E4m3(JNIEnv* env, jclass clazz, jfloat a0) {
  auto r=nb_inferrax_f32_to_fp8_e4m3(a0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxGreedyToken(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1) {
  jfloat* f0= a0?env->GetFloatArrayElements(a0,nullptr):nullptr;
  auto r=nb_inferrax_greedy_token(f0, a1);
  if(f0) env->ReleaseFloatArrayElements(a0,f0,0);
  return (jint)r;
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantFromF32(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jfloatArray a3, jint a4) {
  jfloat* f3= a3?env->GetFloatArrayElements(a3,nullptr):nullptr;
  auto r=nb_inferrax_quant_from_f32(a0, a1, a2, f3, a4);
  if(f3) env->ReleaseFloatArrayElements(a3,f3,0);
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantFromBf16(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jbyteArray a3, jint a4) {
  jbyte* b3= a3?env->GetByteArrayElements(a3,nullptr):nullptr;
  auto r=nb_inferrax_quant_from_bf16(a0, a1, a2, reinterpret_cast<const uint8_t*>(b3), a4);
  if(b3) env->ReleaseByteArrayElements(a3,b3,0);
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantFromRawPlanes(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jbyteArray a3, jint a4, jbyteArray a5, jint a6, jfloat a7) {
  jbyte* b3= a3?env->GetByteArrayElements(a3,nullptr):nullptr;
  jbyte* b5= a5?env->GetByteArrayElements(a5,nullptr):nullptr;
  auto r=nb_inferrax_quant_from_raw_planes(a0, a1, a2, reinterpret_cast<const uint8_t*>(b3), a4, reinterpret_cast<const uint8_t*>(b5), a6, a7);
  if(b3) env->ReleaseByteArrayElements(a3,b3,0);
  if(b5) env->ReleaseByteArrayElements(a5,b5,0);
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantDelete(JNIEnv* env, jclass clazz, jlong a0) {
  nb_inferrax_quant_delete(reinterpret_cast<void*>((uintptr_t)a0));
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantRows(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_quant_rows(reinterpret_cast<void*>((uintptr_t)a0));
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantCols(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_quant_cols(reinterpret_cast<void*>((uintptr_t)a0));
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantFormatOrd(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_quant_format_ord(reinterpret_cast<void*>((uintptr_t)a0));
  return (jint)r;
}

JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantTensorScale(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_quant_tensor_scale(reinterpret_cast<void*>((uintptr_t)a0));
  return (jfloat)r;
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantBytesLen(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_quant_bytes_len(reinterpret_cast<void*>((uintptr_t)a0));
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantDequantize(JNIEnv* env, jclass clazz, jlong a0, jfloatArray a1, jint a2) {
  jfloat* f1= a1?env->GetFloatArrayElements(a1,nullptr):nullptr;
  auto r=nb_inferrax_quant_dequantize(reinterpret_cast<void*>((uintptr_t)a0), f1, a2);
  if(f1) env->ReleaseFloatArrayElements(a1,f1,0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantMatmul(JNIEnv* env, jclass clazz, jlong a0, jfloatArray a1, jint a2, jfloatArray a3, jint a4) {
  jfloat* f1= a1?env->GetFloatArrayElements(a1,nullptr):nullptr;
  jfloat* f3= a3?env->GetFloatArrayElements(a3,nullptr):nullptr;
  auto r=nb_inferrax_quant_matmul(reinterpret_cast<void*>((uintptr_t)a0), f1, a2, f3, a4);
  if(f1) env->ReleaseFloatArrayElements(a1,f1,0);
  if(f3) env->ReleaseFloatArrayElements(a3,f3,0);
  return (jint)r;
}

JNIEXPORT jdouble JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantSqnr(JNIEnv* env, jclass clazz, jlong a0, jfloatArray a1, jint a2) {
  jfloat* f1= a1?env->GetFloatArrayElements(a1,nullptr):nullptr;
  auto r=nb_inferrax_quant_sqnr(reinterpret_cast<void*>((uintptr_t)a0), f1, a2);
  if(f1) env->ReleaseFloatArrayElements(a1,f1,0);
  return (jdouble)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantAsBytesJson(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_quant_as_bytes_json(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantCopyBytes(JNIEnv* env, jclass clazz, jlong a0, jbyteArray a1, jint a2) {
  jbyte* b1= a1?env->GetByteArrayElements(a1,nullptr):nullptr;
  auto r=nb_inferrax_quant_copy_bytes(reinterpret_cast<void*>((uintptr_t)a0), reinterpret_cast<uint8_t*>(b1), a2);
  if(b1) env->ReleaseByteArrayElements(a1,b1,0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMoeReference(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jint a3, jfloatArray a4, jint a5, jbyteArray a6, jint a7, jfloatArray a8, jint a9, jfloatArray a10, jint a11, jfloatArray a12, jint a13) {
  jfloat* f4= a4?env->GetFloatArrayElements(a4,nullptr):nullptr;
  jbyte* b6= a6?env->GetByteArrayElements(a6,nullptr):nullptr;
  jfloat* f8= a8?env->GetFloatArrayElements(a8,nullptr):nullptr;
  jfloat* f10= a10?env->GetFloatArrayElements(a10,nullptr):nullptr;
  jfloat* f12= a12?env->GetFloatArrayElements(a12,nullptr):nullptr;
  auto r=nb_inferrax_moe_reference(a0, a1, a2, a3, f4, a5, reinterpret_cast<const uint8_t*>(b6), a7, f8, a9, f10, a11, f12, a13);
  if(f4) env->ReleaseFloatArrayElements(a4,f4,0);
  if(b6) env->ReleaseByteArrayElements(a6,b6,0);
  if(f8) env->ReleaseFloatArrayElements(a8,f8,0);
  if(f10) env->ReleaseFloatArrayElements(a10,f10,0);
  if(f12) env->ReleaseFloatArrayElements(a12,f12,0);
  return (jint)r;
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointOpen(JNIEnv* env, jclass clazz, jstring a0) {
  const char* s0= env->GetStringUTFChars(a0,nullptr);
  auto r=nb_inferrax_checkpoint_open(s0);
  if(s0) env->ReleaseStringUTFChars(a0,s0);
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointDelete(JNIEnv* env, jclass clazz, jlong a0) {
  nb_inferrax_checkpoint_delete(reinterpret_cast<void*>((uintptr_t)a0));
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSummary(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_checkpoint_summary(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointTensorsJson(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_checkpoint_tensors_json(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointHas(JNIEnv* env, jclass clazz, jlong a0, jstring a1) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  auto r=nb_inferrax_checkpoint_has(reinterpret_cast<void*>((uintptr_t)a0), s1);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  return (jint)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointShapeJson(JNIEnv* env, jclass clazz, jlong a0, jstring a1) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  const char* r=nb_inferrax_checkpoint_shape_json(reinterpret_cast<void*>((uintptr_t)a0), s1);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointEosJson(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_checkpoint_eos_json(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointIsEos(JNIEnv* env, jclass clazz, jlong a0, jint a1) {
  auto r=nb_inferrax_checkpoint_is_eos(reinterpret_cast<void*>((uintptr_t)a0), a1);
  return (jint)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointConfigJson(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_checkpoint_config_json(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointRow(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jint a2, jfloatArray a3, jint a4) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  jfloat* f3= a3?env->GetFloatArrayElements(a3,nullptr):nullptr;
  auto r=nb_inferrax_checkpoint_row(reinterpret_cast<void*>((uintptr_t)a0), s1, a2, f3, a4);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  if(f3) env->ReleaseFloatArrayElements(a3,f3,0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointLinear(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jfloatArray a2, jint a3, jfloatArray a4, jint a5) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  jfloat* f2= a2?env->GetFloatArrayElements(a2,nullptr):nullptr;
  jfloat* f4= a4?env->GetFloatArrayElements(a4,nullptr):nullptr;
  auto r=nb_inferrax_checkpoint_linear(reinterpret_cast<void*>((uintptr_t)a0), s1, f2, a3, f4, a5);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  if(f2) env->ReleaseFloatArrayElements(a2,f2,0);
  if(f4) env->ReleaseFloatArrayElements(a4,f4,0);
  return (jint)r;
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSetSharedCache(JNIEnv* env, jclass clazz, jlong a0, jlong a1) {
  nb_inferrax_checkpoint_set_shared_cache(reinterpret_cast<void*>((uintptr_t)a0), a1);
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSharedCacheBytes(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_checkpoint_shared_cache_bytes(reinterpret_cast<void*>((uintptr_t)a0));
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSetExpertCache(JNIEnv* env, jclass clazz, jlong a0, jlong a1) {
  nb_inferrax_checkpoint_set_expert_cache(reinterpret_cast<void*>((uintptr_t)a0), a1);
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointExpert(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jint a2, jfloatArray a3, jint a4, jfloatArray a5, jint a6) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  jfloat* f3= a3?env->GetFloatArrayElements(a3,nullptr):nullptr;
  jfloat* f5= a5?env->GetFloatArrayElements(a5,nullptr):nullptr;
  auto r=nb_inferrax_checkpoint_expert(reinterpret_cast<void*>((uintptr_t)a0), s1, a2, f3, a4, f5, a6);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  if(f3) env->ReleaseFloatArrayElements(a3,f3,0);
  if(f5) env->ReleaseFloatArrayElements(a5,f5,0);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointPrefetchExpert(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jint a2) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  auto r=nb_inferrax_checkpoint_prefetch_expert(reinterpret_cast<void*>((uintptr_t)a0), s1, a2);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  return (jint)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointExpertStatsJson(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_checkpoint_expert_stats_json(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointMatrixDims(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jint a2, jlongArray a3) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  jlong* l3= a3?env->GetLongArrayElements(a3,nullptr):nullptr;
  auto r=nb_inferrax_checkpoint_matrix_dims(reinterpret_cast<void*>((uintptr_t)a0), s1, a2, reinterpret_cast<int64_t*>(l3));
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  if(l3) env->ReleaseLongArrayElements(a3,l3,0);
  return (jint)r;
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerNew(JNIEnv* env, jclass clazz, jint a0, jstring a1, jlong a2, jint a3, jint a4, jint a5) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  auto r=nb_inferrax_scheduler_new(a0, s1, a2, a3, a4, a5);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  return (jlong)(uintptr_t)(r);
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerDelete(JNIEnv* env, jclass clazz, jlong a0) {
  nb_inferrax_scheduler_delete(reinterpret_cast<void*>((uintptr_t)a0));
}

JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerSubmit(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jintArray a2, jint a3, jint a4) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  jint* t2= a2?env->GetIntArrayElements(a2,nullptr):nullptr;
  auto r=nb_inferrax_scheduler_submit(reinterpret_cast<void*>((uintptr_t)a0), s1, reinterpret_cast<const uint32_t*>(t2), a3, a4);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  if(t2) env->ReleaseIntArrayElements(a2,t2,0);
  return (jlong)(int32_t)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerPlan(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_scheduler_plan(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerCommit(JNIEnv* env, jclass clazz, jlong a0, jstring a1) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  const char* r=nb_inferrax_scheduler_commit(reinterpret_cast<void*>((uintptr_t)a0), s1);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerCancel(JNIEnv* env, jclass clazz, jlong a0, jstring a1) {
  const char* s1= env->GetStringUTFChars(a1,nullptr);
  auto r=nb_inferrax_scheduler_cancel(reinterpret_cast<void*>((uintptr_t)a0), s1);
  if(s1) env->ReleaseStringUTFChars(a1,s1);
  return (jint)r;
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerIsEmpty(JNIEnv* env, jclass clazz, jlong a0) {
  auto r=nb_inferrax_scheduler_is_empty(reinterpret_cast<void*>((uintptr_t)a0));
  return (jint)r;
}

JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerStatsJson(JNIEnv* env, jclass clazz, jlong a0) {
  const char* r=nb_inferrax_scheduler_stats_json(reinterpret_cast<void*>((uintptr_t)a0));
  jstring out = r?env->NewStringUTF(r):nullptr;
  if(r) nb_inferrax_free_string(const_cast<char*>(r));
  return out;
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerSetPrefixCapacity(JNIEnv* env, jclass clazz, jlong a0, jint a1) {
  nb_inferrax_scheduler_set_prefix_capacity(reinterpret_cast<void*>((uintptr_t)a0), a1);
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerClearPrefix(JNIEnv* env, jclass clazz, jlong a0) {
  nb_inferrax_scheduler_clear_prefix(reinterpret_cast<void*>((uintptr_t)a0));
}

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFreeString(JNIEnv* env, jclass clazz, jlong a0) {
  nb_inferrax_free_string(reinterpret_cast<char*>((uintptr_t)a0));
}

JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerSubmitWithCache(JNIEnv* env, jclass clazz, jlong a0, jstring a1, jintArray a2, jint a3, jint a4, jlongArray a5) {
  const char* s1=env->GetStringUTFChars(a1,nullptr); jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; jlong* l5=a5?env->GetLongArrayElements(a5,nullptr):nullptr;
  auto r=nb_inferrax_scheduler_submit_with_cache(reinterpret_cast<void*>((uintptr_t)a0),s1,reinterpret_cast<uint32_t*>(l2),a3,a4,reinterpret_cast<int64_t*>(l5));
  if(s1) env->ReleaseStringUTFChars(a1,s1); if(l2) env->ReleaseIntArrayElements(a2,l2,0); if(l5) env->ReleaseLongArrayElements(a5,l5,0); return r;
}
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQuantMatmulBatch(JNIEnv* env, jclass clazz, jlong a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4, jint a5) {
  jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr;
  auto r=nb_inferrax_quant_matmul_batch(reinterpret_cast<void*>((uintptr_t)a0),a1,l2,a3,l4,a5);
  if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return r;
}
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointTextJson(JNIEnv* env, jclass clazz, jlong a0) { const char* r=nb_inferrax_checkpoint_text_json(reinterpret_cast<void*>((uintptr_t)a0)); jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSetKvFp16(JNIEnv* env, jclass clazz, jlong a0, jint a1) { nb_inferrax_checkpoint_set_kv_fp16(reinterpret_cast<void*>((uintptr_t)a0),a1); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointKvFp16(JNIEnv* env, jclass clazz, jlong a0) { return nb_inferrax_checkpoint_kv_fp16(reinterpret_cast<void*>((uintptr_t)a0)); }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSetTargetQuant(JNIEnv* env, jclass clazz, jlong a0, jint a1) { nb_inferrax_checkpoint_set_target_quant(reinterpret_cast<void*>((uintptr_t)a0),a1); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointTargetQuant(JNIEnv* env, jclass clazz, jlong a0) { return nb_inferrax_checkpoint_target_quant(reinterpret_cast<void*>((uintptr_t)a0)); }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSetQuantLmHead(JNIEnv* env, jclass clazz, jlong a0, jint a1) { nb_inferrax_checkpoint_set_quant_lm_head(reinterpret_cast<void*>((uintptr_t)a0),a1); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointQuantLmHead(JNIEnv* env, jclass clazz, jlong a0) { return nb_inferrax_checkpoint_quant_lm_head(reinterpret_cast<void*>((uintptr_t)a0)); }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointSetActQuant(JNIEnv* env, jclass clazz, jlong a0, jint a1) { nb_inferrax_checkpoint_set_act_quant(reinterpret_cast<void*>((uintptr_t)a0),a1); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointActQuant(JNIEnv* env, jclass clazz, jlong a0) { return nb_inferrax_checkpoint_act_quant(reinterpret_cast<void*>((uintptr_t)a0)); }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxCheckpointMemoryStatsJson(JNIEnv* env, jclass clazz, jlong a0) { const char* r=nb_inferrax_checkpoint_memory_stats_json(reinterpret_cast<void*>((uintptr_t)a0)); jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSiluVec(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; auto r=nb_inferrax_silu_vec(l0,a1,l2,a3); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSoftmax(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; auto r=nb_inferrax_softmax(l0,a1,l2,a3); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxGroupedRmsNorm(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jfloat a3, jfloatArray a4, jint a5) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_grouped_rms_norm(l0,a1,l2,a3,l4,a5); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxHcMix(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jfloatArray a3, jint a4) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l3=a3?env->GetFloatArrayElements(a3,nullptr):nullptr; auto r=nb_inferrax_hc_mix(l0,a1,l2,l3,a4); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l3) env->ReleaseFloatArrayElements(a3,l3,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxHcInject(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_hc_inject(l0,a1,l2,a3,l4); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPleGate(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jfloatArray a3, jfloatArray a4, jint a5) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l3=a3?env->GetFloatArrayElements(a3,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_ple_gate(l0,a1,l2,l3,l4,a5); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l3) env->ReleaseFloatArrayElements(a3,l3,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxRouteTopk(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jint a2, jint a3, jintArray a4, jfloatArray a5, jint a6) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jint* l4=a4?env->GetIntArrayElements(a4,nullptr):nullptr; jfloat* l5=a5?env->GetFloatArrayElements(a5,nullptr):nullptr; auto r=nb_inferrax_route_topk(l0,a1,a2,a3,l4,l5,a6); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l4) env->ReleaseIntArrayElements(a4,l4,0); if(l5) env->ReleaseFloatArrayElements(a5,l5,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFixture(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jfloatArray a3, jint a4, jbyteArray a5, jint a6, jfloatArray a7, jint a8, jfloatArray a9, jint a10) { jfloat* l3=a3?env->GetFloatArrayElements(a3,nullptr):nullptr; jbyte* l5=a5?env->GetByteArrayElements(a5,nullptr):nullptr; jfloat* l7=a7?env->GetFloatArrayElements(a7,nullptr):nullptr; jfloat* l9=a9?env->GetFloatArrayElements(a9,nullptr):nullptr; auto r=nb_inferrax_fixture(a0,a1,a2,l3,a4,reinterpret_cast<uint8_t*>(l5),a6,l7,a8,l9,a10); if(l3) env->ReleaseFloatArrayElements(a3,l3,0); if(l5) env->ReleaseByteArrayElements(a5,l5,0); if(l7) env->ReleaseFloatArrayElements(a7,l7,0); if(l9) env->ReleaseFloatArrayElements(a9,l9,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxShortconvPush(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jint a2, jint a3, jfloatArray a4, jint a5, jint a6, jfloatArray a7, jfloatArray a8, jint a9) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; jfloat* l7=a7?env->GetFloatArrayElements(a7,nullptr):nullptr; jfloat* l8=a8?env->GetFloatArrayElements(a8,nullptr):nullptr; auto r=nb_inferrax_shortconv_push(l0,a1,a2,a3,l4,a5,a6,l7,l8,a9); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); if(l7) env->ReleaseFloatArrayElements(a7,l7,0); if(l8) env->ReleaseFloatArrayElements(a8,l8,0); return r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxLookaheadPropose(JNIEnv* env, jclass clazz, jintArray a0, jint a1, jintArray a2, jint a3, jint a4, jint a5, jintArray a6, jintArray a7, jint a8) { jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; jint* l6=a6?env->GetIntArrayElements(a6,nullptr):nullptr; jint* l7=a7?env->GetIntArrayElements(a7,nullptr):nullptr; auto r=nb_inferrax_lookahead_propose(l0,a1,l2,a3,a4,a5,l6,l7,a8); if(l0) env->ReleaseIntArrayElements(a0,l0,0); if(l2) env->ReleaseIntArrayElements(a2,l2,0); if(l6) env->ReleaseIntArrayElements(a6,l6,0); if(l7) env->ReleaseIntArrayElements(a7,l7,0); return r; }

JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxRequestInterrupt(JNIEnv* env, jclass clazz) {  nb_inferrax_request_interrupt();  }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxClearInterrupt(JNIEnv* env, jclass clazz) {  nb_inferrax_clear_interrupt();  }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSigintCount(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_sigint_count();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxInterruptRequested(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_interrupt_requested();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxGenerationPositive(JNIEnv* env, jclass clazz, jstring a0, jstring a1, jint a2) { const char* s0=env->GetStringUTFChars(a0,nullptr); const char* s1=env->GetStringUTFChars(a1,nullptr); auto r=nb_inferrax_generation_positive(s0, s1, a2); if(s0) env->ReleaseStringUTFChars(a0,s0); if(s1) env->ReleaseStringUTFChars(a1,s1); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxIsHelpFlag(JNIEnv* env, jclass clazz, jstring a0) { const char* s0=env->GetStringUTFChars(a0,nullptr); auto r=nb_inferrax_is_help_flag(s0); if(s0) env->ReleaseStringUTFChars(a0,s0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxAllFinite(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_all_finite(l0, a1); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); return (jint)r; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMemoryStatsJson(JNIEnv* env, jclass clazz) {  const char* r=nb_inferrax_memory_stats_json();  jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxVerifyPrefixLen(JNIEnv* env, jclass clazz, jintArray a0, jint a1, jintArray a2, jint a3) { jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; auto r=nb_inferrax_verify_prefix_len(l0, a1, l2, a3); if(l0) env->ReleaseIntArrayElements(a0,l0,0); if(l2) env->ReleaseIntArrayElements(a2,l2,0); return (jint)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFixtureMaxError(JNIEnv* env, jclass clazz, jfloatArray a0, jfloatArray a1, jint a2) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l1=a1?env->GetFloatArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_fixture_max_error(l0, l1, a2); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l1) env->ReleaseFloatArrayElements(a1,l1,0); return (jfloat)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrismBlockValid(JNIEnv* env, jclass clazz, jint a0) {  auto r=nb_inferrax_prism_block_valid(a0);  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSignedHadamard(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jint a4, jint a5, jfloatArray a6, jint a7) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l6=a6?env->GetFloatArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_signed_hadamard(l0, a1, l2, a3, a4, a5, l6, a7); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l6) env->ReleaseFloatArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenRms(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jfloat a3, jfloat a4, jfloatArray a5, jint a6) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l5=a5?env->GetFloatArrayElements(a5,nullptr):nullptr; auto r=nb_inferrax_qwen_rms(l0, a1, l2, a3, a4, l5, a6); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l5) env->ReleaseFloatArrayElements(a5,l5,0); return (jint)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwen35NormOffset(JNIEnv* env, jclass clazz, jintArray a0, jint a1) { jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_qwen35_norm_offset(l0, a1); if(l0) env->ReleaseIntArrayElements(a0,l0,0); return (jfloat)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSigmoidScalar(JNIEnv* env, jclass clazz, jfloat a0) {  auto r=nb_inferrax_sigmoid_scalar(a0);  return (jfloat)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxShortconvPlanes(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jint a2, jint a3, jfloatArray a4, jint a5) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_shortconv_planes(l0, a1, a2, a3, l4, a5); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxNgramsRows(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jint a3, jlongArray a4, jint a5, jlongArray a6, jint a7, jlongArray a8, jint a9, jintArray a10, jint a11, jintArray a12, jint a13) { jlong* l4=a4?env->GetLongArrayElements(a4,nullptr):nullptr; jlong* l6=a6?env->GetLongArrayElements(a6,nullptr):nullptr; jlong* l8=a8?env->GetLongArrayElements(a8,nullptr):nullptr; jint* l10=a10?env->GetIntArrayElements(a10,nullptr):nullptr; jint* l12=a12?env->GetIntArrayElements(a12,nullptr):nullptr; auto r=nb_inferrax_ngrams_rows(a0, a1, a2, a3, reinterpret_cast<int64_t*>(l4), a5, reinterpret_cast<int64_t*>(l6), a7, reinterpret_cast<int64_t*>(l8), a9, l10, a11, l12, a13); if(l4) env->ReleaseLongArrayElements(a4,l4,0); if(l6) env->ReleaseLongArrayElements(a6,l6,0); if(l8) env->ReleaseLongArrayElements(a8,l8,0); if(l10) env->ReleaseIntArrayElements(a10,l10,0); if(l12) env->ReleaseIntArrayElements(a12,l12,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5RmsNorm(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jfloat a3, jfloatArray a4, jint a5) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_m5_rms_norm(l0, a1, l2, a3, l4, a5); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5Dot(JNIEnv* env, jclass clazz, jfloatArray a0, jfloatArray a1, jint a2) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l1=a1?env->GetFloatArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_m5_dot(l0, l1, a2); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l1) env->ReleaseFloatArrayElements(a1,l1,0); return (jfloat)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5Accumulate(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloat a4) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; auto r=nb_inferrax_m5_accumulate(l0, a1, l2, a3, a4); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5ReadStreams(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jint a4, jfloatArray a5, jint a6) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l5=a5?env->GetFloatArrayElements(a5,nullptr):nullptr; auto r=nb_inferrax_m5_read_streams(l0, a1, l2, a3, a4, l5, a6); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l5) env->ReleaseFloatArrayElements(a5,l5,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5WriteStreams(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4, jfloatArray a5, jint a6, jfloat a7) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; jfloat* l5=a5?env->GetFloatArrayElements(a5,nullptr):nullptr; auto r=nb_inferrax_m5_write_streams(l0, a1, l2, a3, l4, l5, a6, a7); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); if(l5) env->ReleaseFloatArrayElements(a5,l5,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5Activate(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloat a2, jfloatArray a3, jint a4) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l3=a3?env->GetFloatArrayElements(a3,nullptr):nullptr; auto r=nb_inferrax_m5_activate(l0, a1, a2, l3, a4); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l3) env->ReleaseFloatArrayElements(a3,l3,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5Route(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloat a4, jintArray a5, jfloatArray a6, jint a7) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jint* l5=a5?env->GetIntArrayElements(a5,nullptr):nullptr; jfloat* l6=a6?env->GetFloatArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_m5_route(l0, a1, l2, a3, a4, l5, l6, a7); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l5) env->ReleaseIntArrayElements(a5,l5,0); if(l6) env->ReleaseFloatArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5Convolve(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4, jint a5) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_m5_convolve(l0, a1, l2, a3, l4, a5); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5Decay(JNIEnv* env, jclass clazz, jfloat a0, jfloat a1, jfloat a2) {  auto r=nb_inferrax_m5_decay(a0, a1, a2);  return (jfloat)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5GatedNorm(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4, jint a5, jint a6, jfloat a7) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_m5_gated_norm(l0, a1, l2, a3, l4, a5, a6, a7); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5DeltaProduct(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4, jint a5, jfloatArray a6, jint a7, jfloat a8, jfloatArray a9, jint a10, jfloatArray a11, jint a12) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; jfloat* l6=a6?env->GetFloatArrayElements(a6,nullptr):nullptr; jfloat* l9=a9?env->GetFloatArrayElements(a9,nullptr):nullptr; jfloat* l11=a11?env->GetFloatArrayElements(a11,nullptr):nullptr; auto r=nb_inferrax_m5_delta_product(l0, a1, l2, a3, l4, a5, l6, a7, a8, l9, a10, l11, a12); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); if(l6) env->ReleaseFloatArrayElements(a6,l6,0); if(l9) env->ReleaseFloatArrayElements(a9,l9,0); if(l11) env->ReleaseFloatArrayElements(a11,l11,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5KvAttend(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jfloatArray a2, jint a3, jfloatArray a4, jint a5, jint a6, jfloatArray a7, jint a8) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; jfloat* l7=a7?env->GetFloatArrayElements(a7,nullptr):nullptr; auto r=nb_inferrax_m5_kv_attend(l0, a1, l2, a3, l4, a5, a6, l7, a8); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l2) env->ReleaseFloatArrayElements(a2,l2,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); if(l7) env->ReleaseFloatArrayElements(a7,l7,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2CpuTopk(JNIEnv* env, jclass clazz, jfloatArray a0, jint a1, jint a2, jintArray a3, jfloatArray a4, jint a5) { jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jint* l3=a3?env->GetIntArrayElements(a3,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_dflash2_cpu_topk(l0, a1, a2, l3, l4, a5); if(l0) env->ReleaseFloatArrayElements(a0,l0,0); if(l3) env->ReleaseIntArrayElements(a3,l3,0); if(l4) env->ReleaseFloatArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2DepthNew(JNIEnv* env, jclass clazz, jint a0) {  auto r=nb_inferrax_dflash2_depth_new(a0);  return (jlong)(uintptr_t)r; }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2DepthDelete(JNIEnv* env, jclass clazz, jlong a0) {  nb_inferrax_dflash2_depth_delete(reinterpret_cast<void*>((uintptr_t)a0));  }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2DepthObserve(JNIEnv* env, jclass clazz, jlong a0, jint a1, jint a2, jfloat a3) {  nb_inferrax_dflash2_depth_observe(reinterpret_cast<void*>((uintptr_t)a0), a1, a2, a3);  }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2DepthVerifyCost(JNIEnv* env, jclass clazz, jlong a0, jint a1) {  auto r=nb_inferrax_dflash2_depth_verify_cost(reinterpret_cast<void*>((uintptr_t)a0), a1);  return (jfloat)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2DepthRate(JNIEnv* env, jclass clazz, jlong a0) {  auto r=nb_inferrax_dflash2_depth_rate(reinterpret_cast<void*>((uintptr_t)a0));  return (jfloat)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2DepthState(JNIEnv* env, jclass clazz, jlong a0, jfloatArray a1, jint a2) { jfloat* l1=a1?env->GetFloatArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_dflash2_depth_state(reinterpret_cast<void*>((uintptr_t)a0), l1, a2); if(l1) env->ReleaseFloatArrayElements(a1,l1,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2ChooseDepth(JNIEnv* env, jclass clazz, jlong a0, jfloatArray a1, jint a2, jint a3, jfloat a4, jfloat a5) { jfloat* l1=a1?env->GetFloatArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_dflash2_choose_depth(reinterpret_cast<void*>((uintptr_t)a0), l1, a2, a3, a4, a5); if(l1) env->ReleaseFloatArrayElements(a1,l1,0); return (jint)r; }
JNIEXPORT jfloat JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDflash2ObserveVerification(JNIEnv* env, jclass clazz, jfloat a0, jfloatArray a1, jint a2, jint a3, jint a4, jint a5) { jfloat* l1=a1?env->GetFloatArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_dflash2_observe_verification(a0, l1, a2, a3, a4, a5); if(l1) env->ReleaseFloatArrayElements(a1,l1,0); return (jfloat)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxFnv1a64(JNIEnv* env, jclass clazz, jbyteArray a0, jint a1) { jbyte* l0=a0?env->GetByteArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_fnv1a_64(reinterpret_cast<uint8_t*>(l0), a1); if(l0) env->ReleaseByteArrayElements(a0,l0,0); return (jlong)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDecodeBase64(JNIEnv* env, jclass clazz, jstring a0, jbyteArray a1, jint a2) { const char* s0=env->GetStringUTFChars(a0,nullptr); jbyte* l1=a1?env->GetByteArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_decode_base64(s0, reinterpret_cast<uint8_t*>(l1), a2); if(s0) env->ReleaseStringUTFChars(a0,s0); if(l1) env->ReleaseByteArrayElements(a1,l1,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSmartResize(JNIEnv* env, jclass clazz, jint a0, jint a1, jint a2, jint a3, jint a4, jintArray a5, jint a6) { jint* l5=a5?env->GetIntArrayElements(a5,nullptr):nullptr; auto r=nb_inferrax_smart_resize(a0, a1, a2, a3, a4, l5, a6); if(l5) env->ReleaseIntArrayElements(a5,l5,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMropeAxisBits(JNIEnv* env, jclass clazz, jintArray a0, jint a1, jint a2, jint a3, jlongArray a4, jint a5) { jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jlong* l4=a4?env->GetLongArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_mrope_axis_bits(l0, a1, a2, a3, reinterpret_cast<int64_t*>(l4), a5); if(l0) env->ReleaseIntArrayElements(a0,l0,0); if(l4) env->ReleaseLongArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiVisibleLen(JNIEnv* env, jclass clazz, jstring a0) { const char* s0=env->GetStringUTFChars(a0,nullptr); auto r=nb_inferrax_ui_visible_len(s0); if(s0) env->ReleaseStringUTFChars(a0,s0); return (jint)r; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiTruncateAnsi(JNIEnv* env, jclass clazz, jstring a0, jint a1) { const char* s0=env->GetStringUTFChars(a0,nullptr); const char* r=nb_inferrax_ui_truncate_ansi(s0, a1); if(s0) env->ReleaseStringUTFChars(a0,s0); jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiFitAnsi(JNIEnv* env, jclass clazz, jstring a0, jint a1) { const char* s0=env->GetStringUTFChars(a0,nullptr); const char* r=nb_inferrax_ui_fit_ansi(s0, a1); if(s0) env->ReleaseStringUTFChars(a0,s0); jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiClockHms(JNIEnv* env, jclass clazz, jlong a0) {  const char* r=nb_inferrax_ui_clock_hms(a0);  jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiFmtUptime(JNIEnv* env, jclass clazz, jlong a0) {  const char* r=nb_inferrax_ui_fmt_uptime(a0);  jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiFmtBytes(JNIEnv* env, jclass clazz, jlong a0) {  const char* r=nb_inferrax_ui_fmt_bytes(a0);  jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiFmtNum(JNIEnv* env, jclass clazz, jlong a0) {  const char* r=nb_inferrax_ui_fmt_num(a0);  jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jdouble JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiComputeTokS(JNIEnv* env, jclass clazz, jint a0, jdouble a1, jdouble a2, jint a3) {  auto r=nb_inferrax_ui_compute_tok_s(a0, a1, a2, a3);  return (jdouble)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiSparklineLevels(JNIEnv* env, jclass clazz, jdoubleArray a0, jint a1, jint a2, jintArray a3, jint a4) { jdouble* l0=a0?env->GetDoubleArrayElements(a0,nullptr):nullptr; jint* l3=a3?env->GetIntArrayElements(a3,nullptr):nullptr; auto r=nb_inferrax_ui_sparkline_levels(l0, a1, a2, l3, a4); if(l0) env->ReleaseDoubleArrayElements(a0,l0,0); if(l3) env->ReleaseIntArrayElements(a3,l3,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxUiTermSize(JNIEnv* env, jclass clazz, jintArray a0, jint a1) { jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_ui_term_size(l0, a1); if(l0) env->ReleaseIntArrayElements(a0,l0,0); return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxTotalMemoryBytes(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_total_memory_bytes();  return (jlong)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDefaultExpertCacheBytes(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_default_expert_cache_bytes();  return (jlong)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSuffixPrefixOverlap(JNIEnv* env, jclass clazz, jstring a0, jstring a1) { const char* s0=env->GetStringUTFChars(a0,nullptr); const char* s1=env->GetStringUTFChars(a1,nullptr); auto r=nb_inferrax_suffix_prefix_overlap(s0, s1); if(s0) env->ReleaseStringUTFChars(a0,s0); if(s1) env->ReleaseStringUTFChars(a1,s1); return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruNew(JNIEnv* env, jclass clazz, jlong a0) {  auto r=nb_inferrax_slru_new(a0);  return (jlong)(uintptr_t)r; }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruDelete(JNIEnv* env, jclass clazz, jlong a0) {  nb_inferrax_slru_delete(reinterpret_cast<void*>((uintptr_t)a0));  }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruInsert(JNIEnv* env, jclass clazz, jlong a0, jlong a1, jlong a2) {  nb_inferrax_slru_insert(reinterpret_cast<void*>((uintptr_t)a0), a1, a2);  }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruTouch(JNIEnv* env, jclass clazz, jlong a0, jlong a1) {  nb_inferrax_slru_touch(reinterpret_cast<void*>((uintptr_t)a0), a1);  }
JNIEXPORT void JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruTouchScan(JNIEnv* env, jclass clazz, jlong a0, jlong a1) {  nb_inferrax_slru_touch_scan(reinterpret_cast<void*>((uintptr_t)a0), a1);  }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruContains(JNIEnv* env, jclass clazz, jlong a0, jlong a1) {  auto r=nb_inferrax_slru_contains(reinterpret_cast<void*>((uintptr_t)a0), a1);  return (jint)r; }
JNIEXPORT jstring JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSlruStatsJson(JNIEnv* env, jclass clazz, jlong a0) {  const char* r=nb_inferrax_slru_stats_json(reinterpret_cast<void*>((uintptr_t)a0));  jstring o=r?env->NewStringUTF(r):nullptr; if(r) nb_inferrax_free_string(const_cast<char*>(r)); return o; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecoreCdiv(JNIEnv* env, jclass clazz, jlong a0, jlong a1) {  auto r=nb_inferrax_surgecore_cdiv(a0, a1);  return (jlong)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecoreKindFromCode(JNIEnv* env, jclass clazz, jint a0, jlong a1) {  auto r=nb_inferrax_surgecore_kind_from_code(a0, a1);  return (jlong)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecorePagesPerShard(JNIEnv* env, jclass clazz, jint a0, jint a1, jintArray a2, jint a3) { jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; auto r=nb_inferrax_surgecore_pages_per_shard(a0, a1, l2, a3); if(l2) env->ReleaseIntArrayElements(a2,l2,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecorePutVarint(JNIEnv* env, jclass clazz, jlong a0, jbyteArray a1, jint a2) { jbyte* l1=a1?env->GetByteArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_surgecore_put_varint(a0, reinterpret_cast<uint8_t*>(l1), a2); if(l1) env->ReleaseByteArrayElements(a1,l1,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxVarintLen(JNIEnv* env, jclass clazz, jlong a0) {  auto r=nb_inferrax_varint_len(a0);  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecoreNextI64(JNIEnv* env, jclass clazz, jbyteArray a0, jint a1, jint a2, jlongArray a3) { jbyte* l0=a0?env->GetByteArrayElements(a0,nullptr):nullptr; jlong* l3=a3?env->GetLongArrayElements(a3,nullptr):nullptr; auto r=nb_inferrax_surgecore_next_i64(reinterpret_cast<uint8_t*>(l0), a1, a2, reinterpret_cast<int64_t*>(l3)); if(l0) env->ReleaseByteArrayElements(a0,l0,0); if(l3) env->ReleaseLongArrayElements(a3,l3,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecorePageKey(JNIEnv* env, jclass clazz, jlong a0, jlong a1, jintArray a2, jint a3, jlong a4, jlong a5, jlongArray a6, jint a7) { jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; jlong* l6=a6?env->GetLongArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_surgecore_page_key(a0, a1, l2, a3, a4, a5, reinterpret_cast<int64_t*>(l6), a7); if(l2) env->ReleaseIntArrayElements(a2,l2,0); if(l6) env->ReleaseLongArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSurgecoreChain(JNIEnv* env, jclass clazz, jintArray a0, jint a1, jint a2, jlong a3, jlong a4, jlongArray a5, jint a6) { jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jlong* l5=a5?env->GetLongArrayElements(a5,nullptr):nullptr; auto r=nb_inferrax_surgecore_chain(l0, a1, a2, a3, a4, reinterpret_cast<int64_t*>(l5), a6); if(l0) env->ReleaseIntArrayElements(a0,l0,0); if(l5) env->ReleaseLongArrayElements(a5,l5,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillMaxSlots(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_prefill_max_slots();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillOuterMax(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_prefill_outer_max();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5BatchTokens(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_m5_batch_tokens();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5PrefillOuterMax(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_m5_prefill_outer_max();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxM5PrefillMaxSlots(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_m5_prefill_max_slots();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwen4BatchTokens(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_qwen4_batch_tokens();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwen4BatchRows(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_qwen4_batch_rows();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMaxRoutedRows(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_max_routed_rows();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMaxResidentExperts(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_max_resident_experts();  return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMaxImageFileBytes(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_max_image_file_bytes();  return (jlong)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDefaultMaxPixelsCap(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_default_max_pixels_cap();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxRecordVersion(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_record_version();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxRecordMinVersion(JNIEnv* env, jclass clazz) {  auto r=nb_inferrax_record_min_version();  return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxLayoutChecked(JNIEnv* env,jclass clazz,jlong a0,jlong a1,jint a2,jlong a3,jlong a4,jlong a5,jlong a6,jlong a7,jlongArray a8,jfloatArray a9){ jlong* l8=a8?env->GetLongArrayElements(a8,nullptr):nullptr; jfloat* l9=a9?env->GetFloatArrayElements(a9,nullptr):nullptr; auto r=nb_inferrax_layout_checked(a0,a1,a2,a3,a4,a5,a6,a7,l8,l9); if(l8)env->ReleaseLongArrayElements(a8,l8,0); if(l9)env->ReleaseFloatArrayElements(a9,l9,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxStateValidate(JNIEnv* env,jclass clazz,jint a0,jint a1,jint a2,jint a3,jint a4,jint a5,jint a6,jint a7,jfloat a8,jfloat a9,jint a10,jint a11,jint a12,jint a13,jfloatArray a14,jint a15){ jfloat* l14=a14?env->GetFloatArrayElements(a14,nullptr):nullptr; auto r=nb_inferrax_state_validate(a0,a1,a2,a3,a4,a5,a6,a7,a8,a9,a10,a11,a12,a13,l14,a15); if(l14)env->ReleaseFloatArrayElements(a14,l14,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSwigluCpu(JNIEnv* env,jclass clazz,jfloatArray a0,jint a1,jint a2,jfloatArray a3,jfloatArray a4,jint a5,jfloatArray a6,jint a7,jfloatArray a8,jint a9){ jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l3=a3?env->GetFloatArrayElements(a3,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; jfloat* l6=a6?env->GetFloatArrayElements(a6,nullptr):nullptr; jfloat* l8=a8?env->GetFloatArrayElements(a8,nullptr):nullptr; auto r=nb_inferrax_swiglu_cpu(l0,a1,a2,l3,l4,a5,l6,a7,l8,a9); if(l0)env->ReleaseFloatArrayElements(a0,l0,0); if(l3)env->ReleaseFloatArrayElements(a3,l3,0); if(l4)env->ReleaseFloatArrayElements(a4,l4,0); if(l6)env->ReleaseFloatArrayElements(a6,l6,0); if(l8)env->ReleaseFloatArrayElements(a8,l8,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSwigluValidate(JNIEnv* env,jclass clazz,jlong a0){ return (jint)nb_inferrax_swiglu_validate(a0); }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDeltaLogBytes(JNIEnv* env,jclass clazz,jlong a0,jlong a1,jlong a2,jlong a3,jlong a4){ return (jlong)nb_inferrax_delta_log_bytes(a0,a1,a2,a3,a4); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxDeltaRecordFits(JNIEnv* env,jclass clazz,jlong a0,jlong a1,jlong a2,jlong a3,jlong a4,jlong a5,jlong a6){ return (jint)nb_inferrax_delta_record_fits(a0,a1,a2,a3,a4,a5,a6); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenConvolve(JNIEnv* env,jclass clazz,jfloatArray a0,jint a1,jfloatArray a2,jint a3,jint a4,jfloatArray a5,jint a6,jfloatArray a7,jint a8,jfloatArray a9,jint a10){ jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l5=a5?env->GetFloatArrayElements(a5,nullptr):nullptr; jfloat* l7=a7?env->GetFloatArrayElements(a7,nullptr):nullptr; jfloat* l9=a9?env->GetFloatArrayElements(a9,nullptr):nullptr; auto r=nb_inferrax_qwen_convolve(l0,a1,l2,a3,a4,l5,a6,l7,a8,l9,a10); if(l0)env->ReleaseFloatArrayElements(a0,l0,0); if(l2)env->ReleaseFloatArrayElements(a2,l2,0); if(l5)env->ReleaseFloatArrayElements(a5,l5,0); if(l7)env->ReleaseFloatArrayElements(a7,l7,0); if(l9)env->ReleaseFloatArrayElements(a9,l9,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenDeltaStep(JNIEnv* env,jclass clazz,jfloatArray a0,jint a1,jfloatArray a2,jint a3,jfloatArray a4,jint a5,jfloatArray a6,jint a7,jfloat a8,jfloat a9){ jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l4=a4?env->GetFloatArrayElements(a4,nullptr):nullptr; jfloat* l6=a6?env->GetFloatArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_qwen_delta_step(l0,a1,l2,a3,l4,a5,l6,a7,a8,a9); if(l0)env->ReleaseFloatArrayElements(a0,l0,0); if(l2)env->ReleaseFloatArrayElements(a2,l2,0); if(l4)env->ReleaseFloatArrayElements(a4,l4,0); if(l6)env->ReleaseFloatArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenRotate(JNIEnv* env,jclass clazz,jfloatArray a0,jint a1,jint a2,jfloat a3,jint a4){ jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_qwen_rotate(l0,a1,a2,a3,a4); if(l0)env->ReleaseFloatArrayElements(a0,l0,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenSoftmaxInplace(JNIEnv* env,jclass clazz,jfloatArray a0,jint a1){ jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_qwen_softmax_inplace(l0,a1); if(l0)env->ReleaseFloatArrayElements(a0,l0,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenSplitNext(JNIEnv* env,jclass clazz,jfloatArray a0,jint a1,jfloatArray a2,jint a3,jlong a4,jlong a5,jlong a6,jlong a7,jfloatArray a8,jfloatArray a9,jfloatArray a10,jfloatArray a11){ jfloat* l0=a0?env->GetFloatArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jfloat* l8=a8?env->GetFloatArrayElements(a8,nullptr):nullptr; jfloat* l9=a9?env->GetFloatArrayElements(a9,nullptr):nullptr; jfloat* l10=a10?env->GetFloatArrayElements(a10,nullptr):nullptr; jfloat* l11=a11?env->GetFloatArrayElements(a11,nullptr):nullptr; auto r=nb_inferrax_qwen_split_next(l0,a1,l2,a3,a4,a5,a6,a7,l8,l9,l10,l11); if(l0)env->ReleaseFloatArrayElements(a0,l0,0); if(l2)env->ReleaseFloatArrayElements(a2,l2,0); if(l8)env->ReleaseFloatArrayElements(a8,l8,0); if(l9)env->ReleaseFloatArrayElements(a9,l9,0); if(l10)env->ReleaseFloatArrayElements(a10,l10,0); if(l11)env->ReleaseFloatArrayElements(a11,l11,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenIsLinear(JNIEnv* env,jclass clazz,jint a0,jstring a1,jint a2,jlong a3,jlong a4){ const char* s1=a1?env->GetStringUTFChars(a1,nullptr):nullptr; auto r=nb_inferrax_qwen_is_linear(a0,s1,a2,a3,a4); if(s1)env->ReleaseStringUTFChars(a1,s1); return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenResidentSpan(JNIEnv* env,jclass clazz,jlong a0,jlong a1){ return (jlong)nb_inferrax_qwen_resident_span(a0,a1); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxQwenResidentLinearEligible(JNIEnv* env,jclass clazz,jstring a0,jlong a1,jlong a2,jlong a3,jlong a4,jlong a5,jint a6){ const char* s0=a0?env->GetStringUTFChars(a0,nullptr):nullptr; auto r=nb_inferrax_qwen_resident_linear_eligible(s0,a1,a2,a3,a4,a5,a6); if(s0)env->ReleaseStringUTFChars(a0,s0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMlpNextRoutes(JNIEnv* env,jclass clazz,jintArray a0,jint a1,jfloatArray a2,jintArray a3,jint a4,jintArray a5,jintArray a6,jint a7){ jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jint* l3=a3?env->GetIntArrayElements(a3,nullptr):nullptr; jint* l5=a5?env->GetIntArrayElements(a5,nullptr):nullptr; jint* l6=a6?env->GetIntArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_mlp_next_routes(l0,a1,l2,l3,a4,l5,l6,a7); if(l0)env->ReleaseIntArrayElements(a0,l0,0); if(l2)env->ReleaseFloatArrayElements(a2,l2,0); if(l3)env->ReleaseIntArrayElements(a3,l3,0); if(l5)env->ReleaseIntArrayElements(a5,l5,0); if(l6)env->ReleaseIntArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxMlpCompleteTriples(JNIEnv* env,jclass clazz,jintArray a0,jint a1){ jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_mlp_complete_triples(l0,a1); if(l0)env->ReleaseIntArrayElements(a0,l0,0); return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxShortconvFinishWindow(JNIEnv* env,jclass clazz,jlong a0,jlong a1,jlong a2,jlong a3){ return (jlong)nb_inferrax_shortconv_finish_window(a0,a1,a2,a3); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillAssignSlots(JNIEnv* env,jclass clazz,jintArray a0,jintArray a1,jfloatArray a2,jint a3,jintArray a4,jint a5,jint a6,jint a7,jintArray a8,jintArray a9,jfloatArray a10,jintArray a11,jint a12,jintArray a13,jint a14,jlongArray a15){ jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jint* l1=a1?env->GetIntArrayElements(a1,nullptr):nullptr; jfloat* l2=a2?env->GetFloatArrayElements(a2,nullptr):nullptr; jint* l4=a4?env->GetIntArrayElements(a4,nullptr):nullptr; jint* l8=a8?env->GetIntArrayElements(a8,nullptr):nullptr; jint* l9=a9?env->GetIntArrayElements(a9,nullptr):nullptr; jfloat* l10=a10?env->GetFloatArrayElements(a10,nullptr):nullptr; jint* l11=a11?env->GetIntArrayElements(a11,nullptr):nullptr; jint* l13=a13?env->GetIntArrayElements(a13,nullptr):nullptr; jlong* l15=a15?env->GetLongArrayElements(a15,nullptr):nullptr; auto r=nb_inferrax_prefill_assign_slots(l0,l1,l2,a3,l4,a5,a6,a7,l8,l9,l10,l11,a12,l13,a14,l15); if(l0)env->ReleaseIntArrayElements(a0,l0,0); if(l1)env->ReleaseIntArrayElements(a1,l1,0); if(l2)env->ReleaseFloatArrayElements(a2,l2,0); if(l4)env->ReleaseIntArrayElements(a4,l4,0); if(l8)env->ReleaseIntArrayElements(a8,l8,0); if(l9)env->ReleaseIntArrayElements(a9,l9,0); if(l10)env->ReleaseFloatArrayElements(a10,l10,0); if(l11)env->ReleaseIntArrayElements(a11,l11,0); if(l13)env->ReleaseIntArrayElements(a13,l13,0); if(l15)env->ReleaseLongArrayElements(a15,l15,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillGroupPlan(JNIEnv* env,jclass clazz,jint a0,jint a1,jint a2,jlong a3,jlong a4,jlong a5,jlongArray a6){ jlong* l6=a6?env->GetLongArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_prefill_group_plan(a0,a1,a2,a3,a4,a5,l6); if(l6)env->ReleaseLongArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillOuterSlabs(JNIEnv* env,jclass clazz,jlong a0,jlongArray a1,jint a2){ jlong* l1=a1?env->GetLongArrayElements(a1,nullptr):nullptr; auto r=nb_inferrax_prefill_outer_slabs(a0,l1,a2); if(l1)env->ReleaseLongArrayElements(a1,l1,0); return (jint)r; }
JNIEXPORT jlong JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillCaptureWindow(JNIEnv* env,jclass clazz,jlong a0,jlong a1){ return (jlong)nb_inferrax_prefill_capture_window(a0,a1); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxPrefillCaptureSlot(JNIEnv* env,jclass clazz,jintArray a0,jint a1,jint a2){ jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; auto r=nb_inferrax_prefill_capture_slot(l0,a1,a2); if(l0)env->ReleaseIntArrayElements(a0,l0,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerMultimodalLcp(JNIEnv* env,jclass clazz,jintArray a0,jint a1,jintArray a2,jint a3,jlongArray a4,jint a5,jlongArray a6,jint a7){ jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; jlong* l4=a4?env->GetLongArrayElements(a4,nullptr):nullptr; jlong* l6=a6?env->GetLongArrayElements(a6,nullptr):nullptr; auto r=nb_inferrax_scheduler_multimodal_lcp(l0,a1,l2,a3,l4,a5,l6,a7); if(l0)env->ReleaseIntArrayElements(a0,l0,0); if(l2)env->ReleaseIntArrayElements(a2,l2,0); if(l4)env->ReleaseLongArrayElements(a4,l4,0); if(l6)env->ReleaseLongArrayElements(a6,l6,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerTrimSnapshots(JNIEnv* env,jclass clazz,jlongArray a0,jint a1,jlong a2,jlongArray a3,jint a4){ jlong* l0=a0?env->GetLongArrayElements(a0,nullptr):nullptr; jlong* l3=a3?env->GetLongArrayElements(a3,nullptr):nullptr; auto r=nb_inferrax_scheduler_trim_snapshots(l0,a1,a2,l3,a4); if(l0)env->ReleaseLongArrayElements(a0,l0,0); if(l3)env->ReleaseLongArrayElements(a3,l3,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerSelectCheckpoints(JNIEnv* env,jclass clazz,jlongArray a0,jint a1,jlong a2,jlong a3,jlongArray a4,jint a5){ jlong* l0=a0?env->GetLongArrayElements(a0,nullptr):nullptr; jlong* l4=a4?env->GetLongArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_scheduler_select_checkpoints(l0,a1,a2,a3,l4,a5); if(l0)env->ReleaseLongArrayElements(a0,l0,0); if(l4)env->ReleaseLongArrayElements(a4,l4,0); return (jint)r; }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxSchedulerValidateOptions(JNIEnv* env,jclass clazz,jlong a0,jlong a1,jlong a2,jint a3,jlong a4){ return (jint)nb_inferrax_scheduler_validate_options(a0,a1,a2,a3,a4); }
JNIEXPORT jint JNICALL Java_org_bytedeco_inferrax_transpiled_NativeInferraxJNI_nbInferraxLookaheadCounters(JNIEnv* env,jclass clazz,jintArray a0,jint a1,jintArray a2,jlong a3,jintArray a4,jint a5){ jint* l0=a0?env->GetIntArrayElements(a0,nullptr):nullptr; jint* l2=a2?env->GetIntArrayElements(a2,nullptr):nullptr; jint* l4=a4?env->GetIntArrayElements(a4,nullptr):nullptr; auto r=nb_inferrax_lookahead_counters(l0,a1,l2,a3,l4,a5); if(l0)env->ReleaseIntArrayElements(a0,l0,0); if(l2)env->ReleaseIntArrayElements(a2,l2,0); if(l4)env->ReleaseIntArrayElements(a4,l4,0); return (jint)r; }

} // extern "C"
