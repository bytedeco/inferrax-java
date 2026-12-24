/* nb_inferrax C ABI — hand-mirrored from native/shim/src/lib.rs exports. */
#ifndef NB_INFERRAX_H
#define NB_INFERRAX_H
#include <stdbool.h>
#include <stdint.h>
#include <stdlib.h>
#ifdef __cplusplus
extern "C" {
#endif
int32_t nb_inferrax_format_count(void);
const char *nb_inferrax_format_name(uint32_t ord);
int32_t nb_inferrax_format_parse(const char *s);
float nb_inferrax_format_bits_per_weight(uint32_t ord);
int32_t nb_inferrax_format_nominal_bits(uint32_t ord);
int32_t nb_inferrax_format_cols_alignment(uint32_t ord);
int32_t nb_inferrax_format_has_native_nax(uint32_t ord);
int32_t nb_inferrax_actquant_parse(const char *s);
const char *nb_inferrax_actquant_name(uint32_t ord);
const char *nb_inferrax_last_error(void);
int32_t nb_inferrax_layout(uint32_t ord,int32_t rows,int32_t cols,int64_t *out);
float nb_inferrax_bf16_to_f32(uint16_t bits);
uint16_t nb_inferrax_f32_to_bf16(float v);
uint16_t nb_inferrax_f32_to_f16(float v);
float nb_inferrax_f16_to_f32(uint16_t bits);
uint8_t nb_inferrax_f32_to_ue8m0_ceil(float v);
float nb_inferrax_ue8m0_to_f32(uint8_t e);
float nb_inferrax_fp4_e2m1_to_f32(uint8_t c);
uint8_t nb_inferrax_f32_to_fp4_e2m1(float v);
float nb_inferrax_fp8_e4m3_to_f32(uint8_t c);
uint8_t nb_inferrax_f32_to_fp8_e4m3(float v);
int32_t nb_inferrax_greedy_token(const float *p,int32_t n);
void *nb_inferrax_quant_from_f32(uint32_t ord,int32_t rows,int32_t cols,const float *w,int32_t n);
void *nb_inferrax_quant_from_bf16(uint32_t ord,int32_t rows,int32_t cols,const uint8_t *b,int32_t n);
void *nb_inferrax_quant_from_raw_planes(uint32_t ord,int32_t rows,int32_t cols,const uint8_t *d,int32_t dn,const uint8_t *s,int32_t sn,float ts);
void nb_inferrax_quant_delete(void *h);
int32_t nb_inferrax_quant_rows(void *h);
int32_t nb_inferrax_quant_cols(void *h);
int32_t nb_inferrax_quant_format_ord(void *h);
float nb_inferrax_quant_tensor_scale(void *h);
int64_t nb_inferrax_quant_bytes_len(void *h);
int32_t nb_inferrax_quant_dequantize(void *h,float *out,int32_t cap);
int32_t nb_inferrax_quant_matmul(void *h,const float *x,int32_t xn,float *out,int32_t cap);
double nb_inferrax_quant_sqnr(void *h,const float *r,int32_t n);
const char *nb_inferrax_quant_as_bytes_json(void *h);
int32_t nb_inferrax_quant_copy_bytes(void *h,uint8_t *out,int32_t cap);
int32_t nb_inferrax_moe_reference(int32_t width,int32_t hidden,int32_t experts,int32_t top_k,
  const float *router,int32_t rn,const uint8_t *packed,int32_t pn,const float *scales,int32_t sn,
  const float *input,int32_t inn,float *out,int32_t cap);
void *nb_inferrax_checkpoint_open(const char *dir);
void nb_inferrax_checkpoint_delete(void *h);
const char *nb_inferrax_checkpoint_summary(void *h);
const char *nb_inferrax_checkpoint_tensors_json(void *h);
int32_t nb_inferrax_checkpoint_has(void *h,const char *name);
const char *nb_inferrax_checkpoint_shape_json(void *h,const char *name);
const char *nb_inferrax_checkpoint_eos_json(void *h);
int32_t nb_inferrax_checkpoint_is_eos(void *h,uint32_t tok);
const char *nb_inferrax_checkpoint_config_json(void *h);
int32_t nb_inferrax_checkpoint_row(void *h,const char *base,int32_t row,float *out,int32_t cap);
int32_t nb_inferrax_checkpoint_linear(void *h,const char *base,const float *x,int32_t xn,float *out,int32_t cap);
void nb_inferrax_checkpoint_set_shared_cache(void *h,int64_t bytes);
int64_t nb_inferrax_checkpoint_shared_cache_bytes(void *h);
void nb_inferrax_checkpoint_set_expert_cache(void *h,int64_t bytes);
int32_t nb_inferrax_checkpoint_expert(void *h,const char *base,int32_t expert,const float *x,int32_t xn,float *out,int32_t cap);
int32_t nb_inferrax_checkpoint_prefetch_expert(void *h,const char *base,int32_t expert);
const char *nb_inferrax_checkpoint_expert_stats_json(void *h);
int32_t nb_inferrax_checkpoint_matrix_dims(void *h,const char *base,int32_t expert,int64_t *out);
void *nb_inferrax_scheduler_new(int32_t vocab,const char *stop_json,int64_t ctx,int32_t max_seq,int32_t budget,int32_t cap);
void nb_inferrax_scheduler_delete(void *h);
int32_t nb_inferrax_scheduler_submit(void *h,const char *id,const uint32_t *toks,int32_t n,int32_t max_new);
const char *nb_inferrax_scheduler_plan(void *h);
const char *nb_inferrax_scheduler_commit(void *h,const char *next_json);
int32_t nb_inferrax_scheduler_cancel(void *h,const char *id);
int32_t nb_inferrax_scheduler_is_empty(void *h);
const char *nb_inferrax_scheduler_stats_json(void *h);
void nb_inferrax_scheduler_set_prefix_capacity(void *h,int32_t cap);
void nb_inferrax_scheduler_clear_prefix(void *h);

int32_t nb_inferrax_quant_matmul_batch(void *h,int32_t batch,const float *x,int32_t xn,float *out,int32_t cap);
const char *nb_inferrax_checkpoint_text_json(void *h);
void nb_inferrax_checkpoint_set_kv_fp16(void *h,int32_t v);
int32_t nb_inferrax_checkpoint_kv_fp16(void *h);
void nb_inferrax_checkpoint_set_target_quant(void *h,int32_t ord);
int32_t nb_inferrax_checkpoint_target_quant(void *h);
void nb_inferrax_checkpoint_set_quant_lm_head(void *h,int32_t v);
int32_t nb_inferrax_checkpoint_quant_lm_head(void *h);
void nb_inferrax_checkpoint_set_act_quant(void *h,int32_t ord);
int32_t nb_inferrax_checkpoint_act_quant(void *h);
const char *nb_inferrax_checkpoint_memory_stats_json(void *h);
int32_t nb_inferrax_scheduler_submit_with_cache(void *h,const char *id,const uint32_t *toks,int32_t n,int32_t max_new,int64_t *out);
int32_t nb_inferrax_silu_vec(const float *x,int32_t n,float *out,int32_t cap);
int32_t nb_inferrax_softmax(const float *x,int32_t n,float *out,int32_t cap);
int32_t nb_inferrax_grouped_rms_norm(const float *x,int32_t n,const float *off,float eps,float *out,int32_t cap);
int32_t nb_inferrax_hc_mix(const float *normed,int32_t n,const float *up,float *out,int32_t cap);
int32_t nb_inferrax_hc_inject(float *residual,int32_t rn,const float *x,int32_t xn,const float *logits);
int32_t nb_inferrax_ple_gate(const float *key,int32_t n,const float *query,const float *value,float *out,int32_t cap);
int32_t nb_inferrax_route_topk(const float *logits,int32_t n,int32_t k,int32_t normalize,int32_t *out_ids,float *out_probs,int32_t cap);
int32_t nb_inferrax_fixture(int32_t width,int32_t hidden,int32_t experts,float *router_out,int32_t rcap,uint8_t *packed_out,int32_t pcap,float *scales_out,int32_t scap,float *input_out,int32_t icap);
int32_t nb_inferrax_shortconv_push(const float *weights,int32_t wn,int32_t kernel,int32_t dilation,const float *history,int32_t hn,int32_t channels,const float *x,float *out,int32_t cap);
int32_t nb_inferrax_lookahead_propose(const int32_t *history,int32_t hn,const int32_t *new_toks,int32_t nn,int32_t cap,int32_t vocab,const int32_t *digits,int32_t *out,int32_t out_cap);
void nb_inferrax_free_string(char *p);
#ifdef __cplusplus
}
#endif
#endif
