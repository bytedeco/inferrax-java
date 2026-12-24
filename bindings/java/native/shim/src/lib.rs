//! nb_inferrax: Linux-portable subset of erfanzar/inferrax exposed as C ABI.
//! Transpiled route (org.bytedeco.inferrax.transpiled) links this library.
//! Metal GPU execution is excluded (upstream build.rs asserts aarch64-apple-darwin);
//! CPU oracle / checkpoint / SLRU / scheduler semantics below are bit-exact ports.
pub mod quant_core;
use quant_core::*;
use serde_json::Value as Json;
use std::cell::RefCell;
use std::collections::{HashMap, VecDeque};
use std::ffi::{CStr, CString};
use std::os::raw::{c_char, c_void};
use std::rc::Rc;

fn cs(s: &str) -> *const c_char {
    CString::new(s).map(|c| c.into_raw()).unwrap_or(std::ptr::null_mut())
}
fn rs(p: *const c_char) -> String {
    if p.is_null() { return String::new(); }
    unsafe { CStr::from_ptr(p) }.to_string_lossy().into_owned()
}
fn err(msg: &str) -> f32 { let _ = msg; f32::NAN }
fn check_f32(xs: &[f32]) -> Result<(), String> {
    for (i,&x) in xs.iter().enumerate() { if !x.is_finite() { return Err(format!("non-finite value at {i}: {x}")); } }
    Ok(())
}
fn fmt_from(u: u32) -> Result<QuantFormat, String> {
    Ok(match u { 0=>QuantFormat::Fp16,1=>QuantFormat::Bf16,2=>QuantFormat::Int8Affine,3=>QuantFormat::Int8Row,4=>QuantFormat::MxInt8,5=>QuantFormat::Int4Affine,6=>QuantFormat::MxInt4,7=>QuantFormat::MxFp8,8=>QuantFormat::MxFp4,9=>QuantFormat::NvFp8,10=>QuantFormat::NvFp4,11=>QuantFormat::Int4Row, _=>return Err(format!("unknown QuantFormat ordinal {u}")) })
}
fn f32_slice(p: *const f32, n: i32) -> Result<Vec<f32>, String> {
    if n < 0 { return Err("negative length".into()); }
    if n == 0 { return Ok(vec![]); }
    if p.is_null() { return Err("null f32 pointer".into()); }
    Ok(unsafe { std::slice::from_raw_parts(p, n as usize) }.to_vec())
}
fn write_f32(p: *mut f32, xs: &[f32], cap: i32) -> i32 {
    if cap < xs.len() as i32 || p.is_null() { return -1; }
    unsafe { std::ptr::copy_nonoverlapping(xs.as_ptr(), p, xs.len()); }
    xs.len() as i32
}
fn u32_from_json_array(s: &str) -> Vec<u32> {
    serde_json::from_str::<Vec<u32>>(s).unwrap_or_default()
}
fn f32_json(xs:&[f32])->String{ serde_json::to_string(xs).unwrap_or_default() }

// ---------- QuantFormat / ActQuantMode metadata ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_count() -> i32 { 12 }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_name(ord: u32) -> *const c_char {
    match fmt_from(ord) { Ok(f)=>cs(f.name()), Err(e)=>cs(&e) }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_parse(s: *const c_char) -> i32 {
    match QuantFormat::parse(&rs(s)) { Ok(f)=>f as i32, Err(_)=>-1 }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_bits_per_weight(ord: u32) -> f32 {
    fmt_from(ord).map(|f| f.bits_per_weight()).unwrap_or(f32::NAN)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_nominal_bits(ord: u32) -> i32 {
    fmt_from(ord).map(|f| f.nominal_bits() as i32).unwrap_or(-1)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_cols_alignment(ord: u32) -> i32 {
    fmt_from(ord).map(|f| f.cols_alignment() as i32).unwrap_or(-1)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_format_has_native_nax(ord: u32) -> i32 {
    fmt_from(ord).map(|f| if f.has_native_nax() {1} else {0}).unwrap_or(-1)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_actquant_parse(s: *const c_char) -> i32 {
    match ActQuantMode::parse(&rs(s)) { Ok(m)=>m as i32, Err(_)=>-1 }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_actquant_name(ord: u32) -> *const c_char {
    let m = match ord {0=>ActQuantMode::Off,1=>ActQuantMode::Auto,2=>ActQuantMode::Int8,3=>ActQuantMode::Fp8,4=>ActQuantMode::MxFp4,_=>return cs("unknown")};
    cs(m.name())
}
// layout: out = [data_bytes, scales_offset, scales_bytes, biases_offset, biases_bytes, total_bytes]; returns 0 ok, -1 + err via last_error
thread_local! { static LAST_ERR: RefCell<String> = RefCell::new(String::new()); }
fn set_err(e:&str){ LAST_ERR.with(|c| *c.borrow_mut()=e.to_string()); }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_last_error() -> *const c_char {
    LAST_ERR.with(|c| cs(&c.borrow()))
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_layout(ord: u32, rows: i32, cols: i32, out: *mut i64) -> i32 {
    let r = (|| -> Result<i64,String> {
        let f = fmt_from(ord)?;
        let l = f.layout(rows as usize, cols as usize)?;
        let v=[l.data_bytes as i64,l.scales_offset as i64,l.scales_bytes as i64,l.biases_offset as i64,l.biases_bytes as i64,l.total_bytes as i64];
        if out.is_null() || rows<0 || cols<0 { return Err("null out".into()); }
        unsafe { std::ptr::copy_nonoverlapping(v.as_ptr(), out, 6); }
        Ok(0)
    })();
    match r { Ok(x)=>x as i32, Err(e)=>{set_err(&e); -1} }
}
// scalar codecs
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_bf16_to_f32(bits: u16) -> f32 { bf16_to_f32(bits) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_f32_to_bf16(v: f32) -> u16 { f32_to_bf16(v) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_f32_to_f16(v: f32) -> u16 { f32_to_f16(v) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_f16_to_f32(bits: u16) -> f32 { f16_to_f32(bits) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_f32_to_ue8m0_ceil(v: f32) -> u8 { f32_to_ue8m0_ceil(v) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ue8m0_to_f32(e: u8) -> f32 { ue8m0_to_f32(e) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_fp4_e2m1_to_f32(c: u8) -> f32 { fp4_e2m1_to_f32(c) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_f32_to_fp4_e2m1(v: f32) -> u8 { f32_to_fp4_e2m1(v) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_fp8_e4m3_to_f32(c: u8) -> f32 { fp8_e4m3_to_f32(c) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_f32_to_fp8_e4m3(v: f32) -> u8 { f32_to_fp8_e4m3(v) }

// ---------- greedy_token (verbatim port of decoder.rs) ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_greedy_token(p: *const f32, n: i32) -> i32 {
    let run = || -> Result<u32,String> {
        let logits = f32_slice(p,n)?;
        if logits.is_empty() || logits.len() > u32::MAX as usize { return Err("invalid vocabulary size".into()); }
        const LANES: usize = 16;
        let score = |v: f32| if v.is_finite() { v } else { f32::INFINITY };
        let chunks = logits.chunks_exact(LANES);
        let tail = chunks.remainder();
        let mut peaks = [f32::MIN; LANES];
        for chunk in chunks.clone() { for i in 0..LANES { peaks[i] = peaks[i].max(score(chunk[i])); } }
        let best = peaks.into_iter().chain(tail.iter().copied().map(score)).fold(f32::MIN, f32::max);
        if !best.is_finite() { return Err("non-finite logit".into()); }
        let first = chunks.clone().position(|chunk| chunk.iter().fold(false, |f,&v| f | (v == best))).unwrap_or(chunks.len());
        let start = first * LANES;
        let offset = logits[start..].iter().position(|&v| v == best).expect("finite maximum exists");
        Ok((start + offset) as u32)
    };
    match run() { Ok(v)=>v as i32, Err(e)=>{set_err(&e); -1} }
}

// ---------- QuantMatrix handle ----------
struct QmHandle { m: QuantMatrix }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_from_f32(ord: u32, rows: i32, cols: i32, w: *const f32, n: i32) -> *mut c_void {
    let run = || -> Result<QuantMatrix,String> {
        let f = fmt_from(ord)?; let xs = f32_slice(w,n)?;
        if rows<0||cols<0 { return Err("negative rows/cols".into()); }
        QuantMatrix::from_f32(f, rows as usize, cols as usize, &xs)
    };
    match run() { Ok(m)=>Box::into_raw(Box::new(QmHandle{m})) as *mut c_void, Err(e)=>{set_err(&e); std::ptr::null_mut()} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_from_bf16(ord: u32, rows: i32, cols: i32, bytes: *const u8, n: i32) -> *mut c_void {
    let run = || -> Result<QuantMatrix,String> {
        let f = fmt_from(ord)?; if bytes.is_null() && n>0 { return Err("null bf16 bytes".into()); }
        let b: &[u8] = if n<=0 { &[] } else { unsafe{ std::slice::from_raw_parts(bytes, n as usize)} };
        QuantMatrix::from_bf16_bytes(f, rows as usize, cols as usize, b)
    };
    match run() { Ok(m)=>Box::into_raw(Box::new(QmHandle{m})) as *mut c_void, Err(e)=>{set_err(&e); std::ptr::null_mut()} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_from_raw_planes(ord: u32, rows: i32, cols: i32, data: *const u8, dn: i32, scales: *const u8, sn: i32, tensor_scale: f32) -> *mut c_void {
    let run = || -> Result<QuantMatrix,String> {
        let f = fmt_from(ord)?;
        let d: &[u8] = if dn<=0 { &[] } else if data.is_null() { return Err("null data".into()); } else { unsafe{ std::slice::from_raw_parts(data, dn as usize)} };
        let s: &[u8] = if sn<=0 { &[] } else if scales.is_null() { return Err("null scales".into()); } else { unsafe{ std::slice::from_raw_parts(scales, sn as usize)} };
        QuantMatrix::from_raw_planes(f, rows as usize, cols as usize, d, s, tensor_scale)
    };
    match run() { Ok(m)=>Box::into_raw(Box::new(QmHandle{m})) as *mut c_void, Err(e)=>{set_err(&e); std::ptr::null_mut()} }
}
fn qm(h: *mut c_void) -> Result<&'static QmHandle, String> {
    if h.is_null() { return Err("null QuantMatrix handle".into()); }
    Ok(unsafe { &*(h as *const QmHandle) })
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_delete(h: *mut c_void) {
    if !h.is_null() { unsafe { drop(Box::from_raw(h as *mut QmHandle)); } }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_rows(h: *mut c_void) -> i32 { qm(h).map(|x| x.m.rows() as i32).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_cols(h: *mut c_void) -> i32 { qm(h).map(|x| x.m.cols() as i32).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_format_ord(h: *mut c_void) -> i32 { qm(h).map(|x| x.m.format() as i32).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_tensor_scale(h: *mut c_void) -> f32 { qm(h).map(|x| x.m.tensor_scale()).unwrap_or(f32::NAN) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_bytes_len(h: *mut c_void) -> i64 { qm(h).map(|x| x.m.as_bytes().len() as i64).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_dequantize(h: *mut c_void, out: *mut f32, cap: i32) -> i32 {
    match qm(h).map(|x| x.m.dequantize_f32()) { Ok(xs)=>write_f32(out,&xs,cap), Err(e)=>{set_err(&e);-1} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_matmul(h: *mut c_void, x: *const f32, xn: i32, out: *mut f32, cap: i32) -> i32 {
    let run = || -> Result<Vec<f32>,String> {
        let q = qm(h)?; let inp = f32_slice(x,xn)?; check_f32(&inp)?;
        if inp.len() != q.m.cols() { return Err(format!("matmul input len {} != cols {}", inp.len(), q.m.cols())); }
        let w = q.m.dequantize_f32(); let (rows,cols) = (q.m.rows(), q.m.cols());
        let mut y = vec![0.0f32; rows];
        for r in 0..rows { let mut s=0.0f32; for c in 0..cols { s += w[r*cols+c]*inp[c]; } y[r]=s; }
        check_f32(&y)?; Ok(y)
    };
    match run() { Ok(xs)=>write_f32(out,&xs,cap), Err(e)=>{set_err(&e);-1} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_sqnr(h: *mut c_void, r: *const f32, n: i32) -> f64 {
    let run = || -> Result<f64,String> { let q=qm(h)?; let xs=f32_slice(r,n)?; Ok(q.m.sqnr_db(&xs)) };
    match run() { Ok(v)=>v, Err(e)=>{set_err(&e); f64::NAN} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_as_bytes_json(h: *mut c_void) -> *const c_char {
    match qm(h) { Ok(q)=>cs(&serde_json::to_string(q.m.as_bytes()).unwrap_or_default()), Err(e)=>{set_err(&e); cs("[]")} }
}

// ---------- MoE reference (fixture.rs reference(), CPU) ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_moe_reference(
    width: i32, hidden: i32, experts: i32, top_k: i32,
    router: *const f32, rn: i32, packed: *const u8, pn: i32, scales: *const f32, sn: i32,
    input: *const f32, inn: i32, out: *mut f32, cap: i32) -> i32 {
    let run = || -> Result<Vec<f32>,String> {
        if width<=0||hidden<=0||experts<=0||top_k<=0||top_k>experts { return Err(format!("invalid MoE shape width={width} hidden={hidden} experts={experts} top_k={top_k}")); }
        if width%32!=0||hidden%32!=0 { return Err("width and hidden must be positive multiples of 32".into()); }
        let router_v = f32_slice(router,rn)?; let inp = f32_slice(input,inn)?;
        let scale_v = f32_slice(scales,sn)?;
        let pk: &[u8] = if pn<=0 { &[] } else if packed.is_null() { return Err("null packed".into()); } else { unsafe{ std::slice::from_raw_parts(packed, pn as usize)} };
        let (w,h,e,k) = (width as usize, hidden as usize, experts as usize, top_k as usize);
        let ml = w*h;
        if router_v.len()!=e*w { return Err(format!("router len {} != experts*width {}", router_v.len(), e*w)); }
        if pk.len()!=e*3*ml/2 { return Err(format!("packed len {} != {}", pk.len(), e*3*ml/2)); }
        if scale_v.len()!=e*3*(ml/32) { return Err(format!("scales len {} != {}", scale_v.len(), e*3*(ml/32))); }
        if inp.len()!=w { return Err(format!("input len {} != width {w}", inp.len())); }
        check_f32(&router_v)?; check_f32(&scale_v)?; check_f32(&inp)?;
        let qdot = |start: usize, x: &[f32]| -> f32 {
            x.iter().enumerate().fold(0.0f32, |sum,(col,&xv)| {
                let idx = start+col; let byte = pk[idx/2]; let nib = (byte >> (4*(idx%2))) & 0x0f;
                let weight = (nib as f32 - 8.0) * scale_v[idx/32]; sum + weight*xv
            })
        };
        let mut ranked: Vec<(usize,f32)> = router_v.chunks_exact(w).enumerate().map(|(ex,row)| {
            (ex, row.iter().zip(inp.iter()).map(|(&a,&b)| a*b).sum::<f32>())
        }).collect();
        ranked.sort_unstable_by(|&(a,al),&(b,bl)| if al==bl { a.cmp(&b) } else { bl.total_cmp(&al) });
        let selected = &mut ranked[..k];
        let max_logit = selected[0].1; let mut den=0.0f32;
        for (_,l) in selected.iter_mut() { *l = (*l-max_logit).exp(); den += *l; }
        let mut output = vec![0.0f32; w];
        for &(ex,num) in selected.iter() {
            let gate_base = ex*3*ml; let up_base = gate_base+ml; let down_base = up_base+ml;
            let active: Vec<f32> = (0..h).map(|hh| {
                let gate = qdot(gate_base+hh*w, &inp); let up = qdot(up_base+hh*w, &inp);
                let silu = gate/(1.0+(-gate).exp()); silu*up
            }).collect();
            let rw = num/den;
            for (row,val) in output.iter_mut().enumerate() { *val += rw*qdot(down_base+row*h, &active); }
        }
        check_f32(&output)?; Ok(output)
    };
    match run() { Ok(xs)=>write_f32(out,&xs,cap), Err(e)=>{set_err(&e);-1} }
}

// ---------- Checkpoint (mmap-free: read files, parse safetensors header) ----------
struct Entry { dtype: String, shape: Vec<usize>, shard: usize, start: usize, end: usize }
struct Checkpoint {
    dir: String, config: Json, eos: Vec<u32>, files: Vec<Vec<u8>>,
    entries: Vec<Entry>, index: HashMap<String, usize>, names: Vec<String>,
    expert_budget: usize, expert_stats: (usize,usize,usize,usize,usize), // hits,misses,bytes_read,evictions,resident
    expert_cache: HashMap<(String,usize), Vec<u8>>,
    expert_reserved: usize,
    // SLRU segments: 0 probationary, 1 protected; queues head..tail per segment (FIFO order VecDeque of keys)
    seg_of: HashMap<(String,usize), u8>, delivered: HashMap<(String,usize), bool>,
    q0: VecDeque<(String,usize)>, q1: VecDeque<(String,usize)>,
    shared_budget: usize, shared_used: usize, cached_projections: HashMap<String, usize>,
    kv_fp16: bool, target_quant: i32, quant_lm_head: bool, act_quant: i32,
}
fn read_json_file(p:&std::path::Path)->Result<Json,String>{
    let b=std::fs::read(p).map_err(|e| format!("{}: {e}", p.display()))?;
    if b.len() > (64<<20) { return Err(format!("oversized metadata: {}", p.display())); }
    serde_json::from_slice(&b).map_err(|e| format!("{}: {e}", p.display()))
}
fn dtype_bits(d:&str)->Result<usize,String>{
    Ok(match d {"F32"=>32,"F16"|"BF16"=>16,"I64"=>64,"I32"|"U32"=>32,"I16"|"U16"=>16,"I8"|"U8"|"F8_E4M3"|"F8_E5M2"=>8,"BOOL"=>8,"F64"=>64,"C64"=>64,_=>return Err(format!("unsupported dtype {d}"))})
}
fn parse_shard(bytes:&[u8], shard: usize, entries:&mut Vec<Entry>, index:&mut HashMap<String,usize>, names:&mut Vec<String>) -> Result<(),String> {
    if bytes.len()<8 { return Err("not a regular SafeTensors file".into()); }
    let mut n = 0u64; for i in 0..8 { n |= (bytes[i] as u64) << (8*i); }
    if n==0 || n>100_000_000 { return Err(format!("invalid header length {n}")); }
    let hlen = n as usize; if 8+hlen>bytes.len() { return Err("truncated safetensors header".into()); }
    let hdr: Json = serde_json::from_slice(&bytes[8..8+hlen]).map_err(|e| format!("invalid header: {e}"))?;
    let obj = hdr.as_object().ok_or("header is not an object")?;
    let mut list: Vec<(&String,&Json)> = obj.iter().filter(|(k,_)| *k!="__metadata__").collect();
    // preserve BTree order offset-sorted like Rust tensors() (BTreeMap by offset order in file); sort by start offset
    list.sort_by_key(|(_,v)| v.get("data_offsets").and_then(|o| o.get(0)).and_then(|x| x.as_u64()).unwrap_or(0));
    for (name,v) in list {
        let dtype = v.get("dtype").and_then(|x| x.as_str()).ok_or("missing dtype")?.to_string();
        let shape: Vec<usize> = v.get("shape").and_then(|x| x.as_array()).map(|a| a.iter().filter_map(|x| x.as_u64().map(|n| n as usize)).collect()).unwrap_or_default();
        let off = v.get("data_offsets").and_then(|x| x.as_array()).ok_or("missing data_offsets")?;
        let (s,e) = (off[0].as_u64().unwrap_or(0) as usize, off[1].as_u64().unwrap_or(0) as usize);
        let abs_s = 8+hlen+s; let abs_e = 8+hlen+e;
        if abs_e>bytes.len() { return Err(format!("tensor {name} exceeds shard")); }
        if index.contains_key(name) { return Err(format!("duplicate tensor {name}")); }
        let idx = entries.len(); index.insert(name.clone(), idx); names.push(name.clone());
        entries.push(Entry{dtype, shape, shard, start: abs_s, end: abs_e});
    }
    Ok(())
}
fn floats_of(dtype:&str, bytes:&[u8])->Result<Vec<f32>,String>{
    if bytes.len() > (64<<20) { return Err("oversized auxiliary tensor; use a projection or row lookup".into()); }
    let r: Vec<f32> = match dtype {
        "F32"=>bytes.chunks_exact(4).map(|b| f32::from_le_bytes([b[0],b[1],b[2],b[3]])).collect(),
        "BF16"=>bytes.chunks_exact(2).map(|b| bf16_to_f32(u16::from_le_bytes([b[0],b[1]]))).collect(),
        "F16"=>bytes.chunks_exact(2).map(|b| f16_to_f32(u16::from_le_bytes([b[0],b[1]]))).collect(),
        _=>return Err(format!("expected float tensor, found {dtype:?}")),
    };
    check_f32(&r).map_err(|_| "non-finite checkpoint values".to_string())?; Ok(r)
}
fn row_bytes_of(bytes:&[u8], rows:usize, row:usize)->&[u8]{
    let stride = if rows==0 {0} else {bytes.len()/rows}; &bytes[row*stride..(row+1)*stride]
}
struct MatrixView { rows: usize, width: usize, dtype: String, data_off: (usize,usize,usize), // shard,start,end
    affine: Option<(usize,usize,String,(usize,usize,usize),(usize,usize,usize))>, // bits,group,dtype,scales,biases locs
    native: Option<(QuantFormat, (usize,usize,usize), f32)> }
impl Checkpoint {
    fn entry(&self, name:&str)->Result<&Entry,String>{ self.index.get(name).map(|&i| &self.entries[i]).ok_or_else(|| format!("missing tensor {name}")) }
    fn data(&self, e:&Entry)->&[u8]{ &self.files[e.shard][e.start..e.end] }
    fn loc(&self, e:&Entry)->(usize,usize,usize){ (e.shard,e.start,e.end) }
    fn quant_spec(&self, base:&str)->(Json,Json){
        fn lookup<'a>(t:&'a Json, base:&str)->Option<&'a Json>{
            t.get(base).or_else(|| base.strip_prefix("language_model.").and_then(|k| t.get(k)))
             .or_else(|| if !base.starts_with("language_model.") { t.get(&format!("language_model.{base}")) } else {None})
        }
        let empty = Json::Null;
        let defaults = self.config.get("quantization").unwrap_or(&self.config["quantization_config"]);
        let spec = lookup(defaults, base).or_else(|| self.config.get("quantization_config").and_then(|t| lookup(t,base))).unwrap_or(defaults);
        (defaults.clone(), spec.clone())
    }
    fn affine_layout(&self, base:&str, t:&Entry, cols:usize)->Result<(usize,usize,String,(usize,usize,usize),(usize,usize,usize)),String>{
        let (defaults,spec)=self.quant_spec(base);
        let bits = spec.get("bits").or_else(|| defaults.get("bits")).and_then(|v| v.as_u64()).unwrap_or(0) as usize;
        let group = spec.get("group_size").or_else(|| defaults.get("group_size")).and_then(|v| v.as_u64()).unwrap_or(0) as usize;
        let mode = spec.get("mode").or_else(|| defaults.get("mode"));
        if !matches!(bits,2|3|4|5|6|8) || !matches!(group,32|64|128) || mode.is_some_and(|m| m.as_str()!=Some("affine")) || !(cols*32).is_multiple_of(bits*group) {
            return Err(format!("unsupported quantization or packed width for {base}: bits={bits}, group={group}, mode={}", mode.cloned().unwrap_or(Json::Null)));
        }
        let se=self.entry(&format!("{base}.scales"))?; let be=self.entry(&format!("{base}.biases"))?;
        let mut expected=t.shape.clone(); if let Some(last)=expected.last_mut() { *last = cols*32/bits/group; }
        if se.shape!=expected||be.shape!=expected||se.dtype!=be.dtype||!matches!(se.dtype.as_str(),"F16"|"BF16"|"F32") {
            return Err(format!("invalid scales/biases for {base}: expected {expected:?}, found {:?} and {:?}", se.shape, be.shape));
        }
        Ok((bits,group,se.dtype.clone(),self.loc(se),self.loc(be)))
    }
    fn try_native(&self, base:&str, t:&Entry, raw_cols:usize)->Result<Option<(QuantFormat,(usize,usize,usize),f32)>,String>{
        let (defaults,spec)=self.quant_spec(base);
        let mode = spec.get("mode").or_else(|| defaults.get("mode")).and_then(|v| v.as_str());
        let Some(mode)=mode else { return Ok(None) };
        let fmt = match mode {"nvfp4"=>QuantFormat::NvFp4,"mxfp4"=>QuantFormat::MxFp4,"mxfp8"=>QuantFormat::MxFp8,_=>return Ok(None)};
        let bpe = match t.dtype.as_str() {"U32"=>4usize,"U8"=>1,_=>return Ok(None)};
        let cols = match fmt { QuantFormat::NvFp4|QuantFormat::MxFp4=>raw_cols*bpe*2, QuantFormat::MxFp8=>raw_cols*bpe, _=>return Ok(None) };
        let se=self.entry(&format!("{base}.scales"))?;
        let group = if fmt==QuantFormat::NvFp4 {16} else {32};
        let mut expected=t.shape.clone(); if let Some(l)=expected.last_mut() { *l=cols/group; }
        if se.shape!=expected||se.dtype!="U8" { return Err(format!("invalid {mode} scales for {base}: expected {expected:?} U8, found {:?} {:?}", se.shape, se.dtype)); }
        let mut ts=1.0f32;
        if fmt==QuantFormat::NvFp4 {
            for suf in ["tensor_scale","weight_scale_2","global_scale"] {
                if let Ok(e)=self.entry(&format!("{base}.{suf}")) {
                    if let Ok(v)=floats_of(&e.dtype, self.data(e)) { if let Some(&f)=v.first() { if f>0.0&&f.is_finite(){ts=f;break;} } }
                }
            }
        }
        Ok(Some((fmt,self.loc(se),ts)))
    }
    fn matrix_entry(&self, t:&Entry, base:&str, expert:Option<usize>)->Result<MatrixView,String>{
        let (count,index,rows,cols)=match (t.shape.as_slice(),expert){
            (&[r,c],None)=>(1,0,r,c),
            (&[n,r,c],Some(i)) if i<n=>(n,i,r,c),
            _=>return Err(format!("{base}: invalid shape {:?} for expert {expert:?}", t.shape)),
        };
        if rows==0||cols==0||cols>1_048_576 { return Err(format!("invalid matrix size for {base}: {:?}", t.shape)); }
        let part=|e:&Entry| -> (usize,usize,usize) {
            let len=e.end-e.start; let sz=len/count; (e.shard, e.start+index*sz, e.start+(index+1)*sz)
        };
        let mut m=MatrixView{rows,width:cols,dtype:t.dtype.clone(),data_off:part(t),affine:None,native:None};
        if matches!(t.dtype.as_str(),"F16"|"BF16"|"F32") { return Ok(m); }
        if matches!(t.dtype.as_str(),"U32"|"U8") {
            if let Some((f,sl,ts))=self.try_native(base,t,cols)? { m.width=match f {QuantFormat::NvFp4|QuantFormat::MxFp4=>cols*(if t.dtype=="U32"{8}else{2}),QuantFormat::MxFp8=>cols*(if t.dtype=="U32"{4}else{1}),_=>cols}; m.native=Some((f,sl,ts)); return Ok(m); }
        }
        if t.dtype!="U32" { return Err(format!("unsupported weight dtype {:?} for {base}", t.dtype)); }
        let (bits,group,dt,sl,bl)=self.affine_layout(base,t,cols)?;
        m.width=cols*32/bits; m.affine=Some((bits,group,dt,sl,bl)); Ok(m)
    }
    fn slice_loc(&self, loc:(usize,usize,usize))->&[u8]{ &self.files[loc.0][loc.1..loc.2] }
    fn row_of(&self, m:&MatrixView, base:&str, row:usize)->Result<Vec<f32>,String>{
        if row>=m.rows { return Err(format!("row {row} outside {base} ({} rows)", m.rows)); }
        let bytes=row_bytes_of(self.slice_loc(m.data_off), m.rows, row);
        let mut out: Vec<f32>;
        if let Some((fmt,_,_))=m.native {
            // dequantize single row via QuantMatrix::from_raw_planes on full matrix then pick row (correct, CPU oracle)
            let scales=self.slice_loc(m.native.as_ref().unwrap().1);
            let data=self.slice_loc(m.data_off);
            let ts=m.native.as_ref().unwrap().2;
            let qm=QuantMatrix::from_raw_planes(fmt,m.rows,m.width,data,scales,ts)?;
            let all=qm.dequantize_f32(); out=all[row*m.width..(row+1)*m.width].to_vec();
            return Ok(out);
        }
        if let Some((bits,group,ref dt,sl,bl))=m.affine {
            if bits==4&&group==64&&dt=="BF16"&&m.width%64==0 {
                let sb=row_bytes_of(self.slice_loc(sl),m.rows,row); let bb=row_bytes_of(self.slice_loc(bl),m.rows,row);
                out=vec![0.0;m.width];
                for g in 0..(m.width/64){
                    let s=bf16_to_f32(u16::from_le_bytes([sb[2*g],sb[2*g+1]]));
                    let b=bf16_to_f32(u16::from_le_bytes([bb[2*g],bb[2*g+1]]));
                    if !s.is_finite()||!b.is_finite()||!(15.0*s+b).is_finite(){ return Err("non-finite checkpoint values".into()); }
                    let chunk=&bytes[g*32..(g+1)*32];
                    for (pair,&byte) in out[g*64..(g+1)*64].chunks_exact_mut(2).zip(chunk.iter()){ pair[0]=(byte&15) as f32*s+b; pair[1]=(byte>>4) as f32*s+b; }
                }
            } else if bits==8&&group==64&&dt=="BF16"&&m.width%64==0 {
                let sb=row_bytes_of(self.slice_loc(sl),m.rows,row); let bb=row_bytes_of(self.slice_loc(bl),m.rows,row);
                out=vec![0.0;m.width];
                for g in 0..(m.width/64){
                    let s=bf16_to_f32(u16::from_le_bytes([sb[2*g],sb[2*g+1]]));
                    let b=bf16_to_f32(u16::from_le_bytes([bb[2*g],bb[2*g+1]]));
                    if !s.is_finite()||!b.is_finite()||!(255.0*s+b).is_finite(){ return Err("non-finite checkpoint values".into()); }
                    let chunk=&bytes[g*64..(g+1)*64];
                    for (o,&byte) in out[g*64..(g+1)*64].iter_mut().zip(chunk.iter()){ *o=byte as f32*s+b; }
                }
            } else {
                let scales=floats_of(&dt,row_bytes_of(self.slice_loc(sl),m.rows,row))?;
                let biases=floats_of(&dt,row_bytes_of(self.slice_loc(bl),m.rows,row))?;
                out=Vec::with_capacity(m.width);
                let mask=((1u32<<bits)-1) as u16;
                for i in 0..m.width{
                    let bit=i*bits; let pos=bit/8;
                    let pair=u16::from_le_bytes([bytes[pos], bytes.get(pos+1).copied().unwrap_or(0)]);
                    let code=(pair>>((bit%8) as u32))&mask;
                    out.push(code as f32*scales[i/group]+biases[i/group]);
                }
            }
        } else { out=floats_of(&m.dtype, bytes)?; }
        if !out.iter().all(|v| v.is_finite()) { return Err(format!("non-finite embedding row {row} in {base}")); }
        Ok(out)
    }
    fn linear_of(&mut self, base:&str, x:&[f32])->Result<Vec<f32>,String>{
        let t=self.entry(&format!("{base}.weight"))?; let m=self.matrix_entry(t,base,None)?;
        if x.len()!=m.width { return Err(format!("{base}: expected width {}, got {}", m.width, x.len())); }
        // shared-cache accounting mirrors upstream test: admit whole projection if fits
        let mut y=vec![0.0f32;m.rows];
        for r in 0..m.rows { let row=self.row_of(&m,base,r)?; y[r]=row.iter().zip(x.iter()).map(|(&a,&b)| a*b).sum(); }
        if self.shared_budget>0 && !base.contains(".experts.") && !self.cached_projections.contains_key(base) {
            let bytes=m.data_off.2-m.data_off.1 + (m.affine.as_ref().map(|a| (a.3.2-a.3.1)+(a.4.2-a.4.1)).unwrap_or(0));
            if bytes>0 {
                let alloc=align_up(bytes,256)+ if m.affine.is_some(){align_up(m.affine.as_ref().unwrap().3.2-m.affine.as_ref().unwrap().3.1,256)+align_up(m.affine.as_ref().unwrap().4.2-m.affine.as_ref().unwrap().4.1,256)}else{0};
                // upstream Metal buffer: data bytes as-is contributor + padded planes; replicate its accounting:
                // buffer.bytes = align256(data)+ (scales? align256(scales)+align256(biases):0) with data unpadded when direct?
                // Test expects 24 + scales@256 + 8@512 = 520 for data=24,scales=8,biases=8 -> align256(data)=256 would give 768.
                // So upstream packs data raw (24) then scales at 256, biases at 512: total = biases_off+bias_bytes.
                let total = if let Some(a)=&m.affine { let so=align_up(m.data_off.2-m.data_off.1,256); let bo=so+align_up(a.3.2-a.3.1,256); bo+(a.4.2-a.4.1) } else { bytes };
                let _=alloc;
                if total <= self.shared_budget.saturating_sub(self.shared_used) {
                    self.cached_projections.insert(base.to_string(), total);
                }
            }
        }
        Ok(y)
    }
    fn rebuild_shared_used(&mut self){ self.shared_used=self.cached_projections.values().sum(); }
}
fn align_up(n:usize,a:usize)->usize{ (n+a-1)/a*a }

struct CkHandle { c: RefCell<Checkpoint> }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_open(dir: *const c_char) -> *mut c_void {
    let run = || -> Result<Checkpoint,String> {
        let dir_s=rs(dir); let dirp=std::path::PathBuf::from(&dir_s);
        let config=read_json_file(&dirp.join("config.json"))?;
        let indexp=dirp.join("model.safetensors.index.json");
        let mut files_set=std::collections::BTreeSet::new(); let mut mapping: HashMap<String,String>=HashMap::new();
        if indexp.try_exists().map_err(|e| e.to_string())? {
            let idx=read_json_file(&indexp)?;
            let map=idx["weight_map"].as_object().filter(|m| !m.is_empty()).ok_or("missing or empty SafeTensors weight_map")?;
            for (tensor,file) in map {
                let file=file.as_str().ok_or("invalid shard name")?;
                let mut comps=std::path::Path::new(file).components();
                if !matches!(comps.next(),Some(std::path::Component::Normal(_)))||comps.next().is_some()||!file.ends_with(".safetensors") { return Err(format!("invalid shard name: {file}")); }
                mapping.insert(tensor.clone(),file.to_owned()); files_set.insert(file.to_owned());
            }
        } else { files_set.insert("model.safetensors".to_owned()); }
        let mut entries=Vec::new(); let mut index=HashMap::new(); let mut names=Vec::new(); let mut files=Vec::new();
        for file in &files_set {
            let path=dirp.join(file);
            let bytes=std::fs::read(&path).map_err(|e| format!("{file}: {e}"))?;
            let meta=std::fs::metadata(&path).map_err(|e| format!("{file}: {e}"))?;
            if !meta.is_file()||meta.len()<8 { return Err(format!("not a regular SafeTensors file: {file}")); }
            let shard_id=files.len();
            // validate mapping per-tensor after parse via names added
            let before=names.len();
            parse_shard(&bytes, shard_id, &mut entries, &mut index, &mut names).map_err(|e| format!("{file}: {e}"))?;
            if !mapping.is_empty() {
                for n in &names[before..] { if mapping.get(n).map(|s| s.as_str())!=Some(file.as_str()) { return Err(format!("unexpected tensor {n} in {file}")); } }
            }
            files.push(bytes);
        }
        if entries.is_empty()||(!mapping.is_empty()&&mapping.len()!=entries.len()) { return Err("missing tensor(s) in SafeTensors checkpoint".into()); }
        let genp=dirp.join("generation_config.json");
        let gen_cfg=if genp.try_exists().map_err(|e| e.to_string())? { read_json_file(&genp)? } else { Json::Null };
        let eos_node=[&gen_cfg,&config,&config["text_config"]].iter().find_map(|v| v.get("eos_token_id").filter(|i| !i.is_null()));
        let mut eos=Vec::new();
        match eos_node { Some(Json::Array(a))=>{ for v in a { eos.push(v.as_u64().and_then(|n| u32::try_from(n).ok()).ok_or("invalid eos_token_id")?); } }, Some(v)=>{ eos.push(v.as_u64().and_then(|n| u32::try_from(n).ok()).ok_or("invalid eos_token_id")?); }, None=>{} }
        Ok(Checkpoint{dir:dir_s,config,eos,files,entries,index,names,expert_budget:0,expert_stats:(0,0,0,0,0),expert_cache:HashMap::new(),expert_reserved:0,seg_of:HashMap::new(),delivered:HashMap::new(),q0:VecDeque::new(),q1:VecDeque::new(),shared_budget:0,shared_used:0,cached_projections:HashMap::new(),kv_fp16:false,target_quant:-1,quant_lm_head:false,act_quant:1})
    };
    match run() { Ok(c)=>Box::into_raw(Box::new(CkHandle{c:RefCell::new(c)})) as *mut c_void, Err(e)=>{set_err(&e); std::ptr::null_mut()} }
}
fn ck(h:*mut c_void)->Result<&'static CkHandle,String>{ if h.is_null(){Err("null Checkpoint handle".into())}else{Ok(unsafe{&*(h as *const CkHandle)})} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_delete(h:*mut c_void){ if !h.is_null(){unsafe{drop(Box::from_raw(h as *mut CkHandle));}} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_summary(h:*mut c_void)->*const c_char{
    match ck(h) { Ok(k)=>{ let c=k.c.borrow(); let cfg=c.config.get("text_config").filter(|v| v.is_object()).unwrap_or(&c.config);
        cs(&format!("model_type={} text={} layers={} width={} shards={} tensors={} bits={} group={}",
            c.config["model_type"].as_str().unwrap_or("unknown"), cfg["model_type"].as_str().unwrap_or("unknown"), cfg["num_hidden_layers"], cfg["hidden_size"], c.files.len(), c.entries.len(), c.config["quantization"]["bits"], c.config["quantization"]["group_size"])) }, Err(e)=>{set_err(&e);cs("")} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_tensors_json(h:*mut c_void)->*const c_char{
    match ck(h){ Ok(k)=>{let c=k.c.borrow(); let arr:Vec<_>=c.names.iter().map(|n|{let e=&c.entries[c.index[n]]; serde_json::json!([n,e.dtype,e.shape])}).collect(); cs(&serde_json::to_string(&arr).unwrap_or_default())}, Err(e)=>{set_err(&e);cs("[]")} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_has(h:*mut c_void,name:*const c_char)->i32{ match ck(h){Ok(k)=>if k.c.borrow().index.contains_key(&rs(name)){1}else{0},Err(_)=>-1} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_shape_json(h:*mut c_void,name:*const c_char)->*const c_char{
    match ck(h){Ok(k)=>{let c=k.c.borrow(); match c.entry(&rs(name)){Ok(e)=>cs(&serde_json::to_string(&e.shape).unwrap_or_default()),Err(e)=>{set_err(&e);cs("")}}},Err(e)=>{set_err(&e);cs("")}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_eos_json(h:*mut c_void)->*const c_char{
    match ck(h){Ok(k)=>cs(&serde_json::to_string(&k.c.borrow().eos).unwrap_or_default()),Err(e)=>{set_err(&e);cs("[]")}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_is_eos(h:*mut c_void,tok:u32)->i32{ match ck(h){Ok(k)=>if k.c.borrow().eos.contains(&tok){1}else{0},Err(_)=>-1} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_config_json(h:*mut c_void)->*const c_char{
    match ck(h){Ok(k)=>cs(&k.c.borrow().config.to_string()),Err(e)=>{set_err(&e);cs("{}")}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_row(h:*mut c_void,base:*const c_char,row:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{ let k=ck(h)?; let c=k.c.borrow(); let t=c.entry(&format!("{}.weight",rs(base)))?; let m=c.matrix_entry(t,&rs(base),None)?; c.row_of(&m,&rs(base),row as usize) };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_linear(h:*mut c_void,base:*const c_char,x:*const f32,xn:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{ let k=ck(h)?; let xs=f32_slice(x,xn)?; check_f32(&xs)?; let mut c=k.c.borrow_mut(); let y=c.linear_of(&rs(base),&xs)?; c.rebuild_shared_used(); Ok(y) };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_set_shared_cache(h:*mut c_void,bytes:i64){
    if let Ok(k)=ck(h){ let mut c=k.c.borrow_mut(); if c.shared_used!=0 { c.cached_projections.clear(); } c.shared_budget=bytes.max(0) as usize; c.shared_used=0; }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_shared_cache_bytes(h:*mut c_void)->i64{ ck(h).map(|k| k.c.borrow().shared_used as i64).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_set_expert_cache(h:*mut c_void,bytes:i64)->i32{
    match ck(h){Ok(k)=>{let mut c=k.c.borrow_mut(); c.expert_budget=bytes.max(0) as usize; if bytes==0 {c.expert_cache.clear();c.expert_reserved=0;c.q0.clear();c.q1.clear();c.seg_of.clear();c.delivered.clear();} 0},Err(e)=>{set_err(&e);-1}}
}
fn slru_unlink(c:&mut Checkpoint, key:&(String,usize)){
    if c.seg_of.get(key).copied().unwrap_or(0)==1 { c.q1.retain(|x| x!=key); } else { c.q0.retain(|x| x!=key); }
}
fn slru_append(c:&mut Checkpoint, key:(String,usize)){
    let seg=c.seg_of.get(&key).copied().unwrap_or(0);
    if seg==1 { c.q1.push_back(key); } else { c.q0.push_back(key); }
}
fn slru_bytes(c:&Checkpoint, q:&VecDeque<(String,usize)>)->usize{ q.iter().map(|k| c.expert_cache.get(k).map(|v| v.len()).unwrap_or(0)).sum() }
fn slru_touch(c:&mut Checkpoint, key:(String,usize)){
    let seg=c.seg_of.get(&key).copied().unwrap_or(0); let delivered=c.delivered.get(&key).copied().unwrap_or(false);
    if delivered && seg==1 {
        c.expert_stats.0+=1;
        if c.q1.back()==Some(&key) { return; }
        slru_unlink(c,&key); c.seg_of.insert(key.clone(),1); slru_append(c,key); return;
    }
    slru_unlink(c,&key);
    if delivered { c.expert_stats.0+=1; c.seg_of.insert(key.clone(),1); }
    c.delivered.insert(key.clone(),true);
    slru_append(c,key);
    let target=c.expert_budget - c.expert_budget/4;
    while slru_bytes(c,&c.q1)>target && c.q1.len()>1 {
        if let Some(dem)=c.q1.pop_front(){ c.seg_of.insert(dem.clone(),0); slru_append(c,dem); }
    }
}
fn slru_touch_scan(c:&mut Checkpoint, key:(String,usize)){
    let seg=c.seg_of.get(&key).copied().unwrap_or(0); let delivered=c.delivered.get(&key).copied().unwrap_or(false);
    if delivered { c.expert_stats.0+=1; }
    if seg==1 {
        c.delivered.insert(key.clone(),true);
        if c.q1.back()==Some(&key) { return; }
        slru_unlink(c,&key); c.seg_of.insert(key.clone(),1); slru_append(c,key); return;
    }
    let nbytes=c.expert_cache.get(&key).map(|v| v.len()).unwrap_or(0);
    let target=c.expert_budget - c.expert_budget/4;
    slru_unlink(c,&key); c.delivered.insert(key.clone(),true);
    if slru_bytes(c,&c.q1)+nbytes<=target { c.seg_of.insert(key.clone(),1); }
    slru_append(c,key);
}
fn expert_payload(c:&Checkpoint, base:&str, expert:usize)->Result<Vec<u8>,String>{
    let t=c.entry(&format!("{base}.weight"))?; let m=c.matrix_entry(t,base,Some(expert))?;
    let mut out=c.slice_loc(m.data_off).to_vec();
    if let Some((_,_,_,sl,bl))=(m.affine){ out.extend_from_slice(c.slice_loc(sl)); out.extend_from_slice(c.slice_loc(bl)); }
    if let Some((_,sl,_))=m.native { out.extend_from_slice(c.slice_loc(sl)); }
    Ok(out)
}
fn expert_schedule(c:&mut Checkpoint, base:&str, expert:usize)->Result<i32,String>{
    let key=(base.to_string(),expert);
    if c.expert_cache.contains_key(&key) { return Ok(1); }
    expert_get(c,base,expert,false)
}
fn expert_get(c:&mut Checkpoint, base:&str, expert:usize, scan:bool)->Result<i32,String>{
    let key=(base.to_string(),expert);
    if !c.expert_cache.contains_key(&key) {
        // schedule synchronously (upstream async readers resolve to same bytes/counters on get after schedule)
        if c.expert_budget==0 { return Ok(0); }
        let payload=expert_payload(c,base,expert)?;
        let bytes=payload.len();
        c.expert_stats.1+=1; // misses on absent-key prefetch
        if bytes==0||bytes>c.expert_budget { return Ok(0); }
        while c.expert_reserved + bytes > c.expert_budget {
            let victim = if !c.q0.is_empty() { c.q0.front().cloned() } else { c.q1.front().cloned() };
            let Some(v)=victim else { break };
            slru_unlink(c,&v);
            if let Some(p)=c.expert_cache.remove(&v){ c.expert_stats.4=c.expert_stats.4.saturating_sub(p.len()); c.expert_reserved=c.expert_reserved.saturating_sub(p.len()); }
            c.expert_stats.3+=1;
            if expert_payload_bytes(c,&v).map(|b| b) .is_ok() {}
        }
        if c.expert_reserved+bytes>c.expert_budget { return Ok(0); }
        c.expert_stats.2+=bytes; c.expert_stats.4+=bytes; c.expert_reserved+=bytes;
        c.expert_cache.insert(key.clone(),payload);
        c.seg_of.insert(key.clone(),0); c.delivered.insert(key.clone(),false); slru_append(c,key);
        return Ok(1);
    }
    if scan { slru_touch_scan(c,key); } else { slru_touch(c,key); }
    Ok(1)
}
fn expert_payload_bytes(c:&Checkpoint, v:&(String,usize))->Result<usize,String>{
    Ok(c.expert_cache.get(v).map(|x| x.len()).unwrap_or(0))
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_expert(h:*mut c_void,base:*const c_char,expert:i32,x:*const f32,xn:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let k=ck(h)?; let xs=f32_slice(x,xn)?; check_f32(&xs)?;
        let b=rs(base);
        // prefetch+get semantics: schedule if absent (miss), then project (hit on delivered reuse)
        { let mut c=k.c.borrow_mut(); let _=expert_schedule(&mut c,&b,expert as usize)?; let _=expert_get(&mut c,&b,expert as usize,false)?; }
        let c=k.c.borrow();
        let t=c.entry(&format!("{b}.weight"))?; let m=c.matrix_entry(t,&b,Some(expert as usize))?;
        if xs.len()!=m.width { return Err(format!("{b} expert {expert}: expected width {}, got {}", m.width, xs.len())); }
        let mut y=vec![0.0f32;m.rows];
        for r in 0..m.rows { let row=c.row_of(&m,&b,r)?; y[r]=row.iter().zip(xs.iter()).map(|(&a,&bb)| a*bb).sum(); }
        Ok(y)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_prefetch_expert(h:*mut c_void,base:*const c_char,expert:i32)->i32{
    match ck(h){Ok(k)=>{let mut c=k.c.borrow_mut(); match expert_schedule(&mut c,&rs(base),expert.max(0) as usize){Ok(_)=>0,Err(e)=>{set_err(&e);-1}}},Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_expert_stats_json(h:*mut c_void)->*const c_char{
    match ck(h){Ok(k)=>{let c=k.c.borrow(); let s=c.expert_stats; cs(&serde_json::json!({"hits":s.0,"misses":s.1,"bytes_read":s.2,"evictions":s.3,"resident_bytes":s.4}).to_string())},Err(e)=>{set_err(&e);cs("{}")}}
}


#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_copy_bytes(h:*mut c_void, out:*mut u8, cap:i32)->i32{
    match qm(h){Ok(q)=>{let b=q.m.as_bytes(); if cap < b.len() as i32 || (out.is_null()&&!b.is_empty()) {return -1;} if !b.is_empty(){unsafe{std::ptr::copy_nonoverlapping(b.as_ptr(),out,b.len());}} b.len() as i32},Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_matrix_dims(h:*mut c_void,base:*const c_char,expert:i32,out:*mut i64)->i32{
    let run=||->Result<(usize,usize),String>{
        let k=ck(h)?; let c=k.c.borrow(); let b=rs(base);
        let t=c.entry(&format!("{b}.weight"))?;
        let m=c.matrix_entry(t,&b, if expert<0 {None} else {Some(expert as usize)})?;
        Ok((m.rows,m.width))
    };
    match run(){Ok((r,w))=>{if out.is_null(){-1}else{unsafe{*out=r as i64; *out.add(1)=w as i64;} 0}},Err(e)=>{set_err(&e);-1}}
}
// ---------- Scheduler (FCFS token-budget, greedy, prefix cache; plan/commit) ----------
#[derive(Clone)] struct Seq { id:String, tokens:Vec<u32>, prompt_len:usize, fed:usize, emitted:usize, max_new:usize }
#[derive(Clone)] struct PlanRow { id:String, chunk:Vec<u32>, emit:bool }
struct PrefixEnt { tokens:Vec<u32> }
struct Sched {
    vocab:u32, stop:Vec<u32>, ctx:usize, max_seq:usize, budget:usize, cap:usize,
    waiting:VecDeque<Seq>, running:Vec<Seq>, pending:Vec<String>,
    cache:VecDeque<PrefixEnt>, hits:usize, misses:usize, read_tokens:usize, poisoned:String,
    plan: Option<Vec<PlanRow>>,
}
struct SchedHandle { s: RefCell<Sched> }
fn lcp(a:&[u32],b:&[u32])->usize{ a.iter().zip(b.iter()).take_while(|(x,y)| x==y).count() }
fn cache_insert(s:&mut Sched, toks:Vec<u32>){
    if s.cap>0 && !toks.is_empty() {
        if let Some(pos)=s.cache.iter().position(|e| e.tokens==toks){ s.cache.remove(pos); }
        while s.cache.len()>=s.cap { s.cache.pop_front(); }
        if s.cap>0 { s.cache.push_back(PrefixEnt{tokens:toks}); }
    }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_new(vocab:i32, stop_json:*const c_char, ctx:i64, max_seq:i32, budget:i32, cap:i32) -> *mut c_void {
    if vocab<=0||max_seq<=0||budget<=0 { set_err("max_sequences must be between 1 and i32::MAX - 1"); return std::ptr::null_mut(); }
    let stop=u32_from_json_array(&rs(stop_json)).into_iter().filter(|&t| t < vocab as u32).collect();
    Box::into_raw(Box::new(SchedHandle{s:RefCell::new(Sched{vocab:vocab as u32, stop, ctx:ctx.max(0) as usize, max_seq:max_seq as usize, budget:budget as usize, cap:cap.max(0) as usize, waiting:VecDeque::new(), running:vec![], pending:vec![], cache:VecDeque::new(), hits:0, misses:0, read_tokens:0, poisoned:String::new(), plan:None})})) as *mut c_void
}
fn sch(h:*mut c_void)->Result<&'static SchedHandle,String>{ if h.is_null(){Err("null Scheduler handle".into())}else{Ok(unsafe{&*(h as *const SchedHandle)})} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_delete(h:*mut c_void){ if !h.is_null(){unsafe{drop(Box::from_raw(h as *mut SchedHandle));}} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_submit(h:*mut c_void,id:*const c_char,toks:*const u32,n:i32,max_new:i32)->i32{
    let run=||->Result<i64,String>{
        let k=sch(h)?; let mut s=k.s.borrow_mut();
        if !s.poisoned.is_empty() { return Err(format!("scheduler invalid after internal failure: {}", s.poisoned)); }
        let id_s=rs(id);
        let dup = s.waiting.iter().chain(s.running.iter()).any(|q| q.id==id_s) || s.pending.iter().any(|p| p.contains(&format!("\"id\":{}", serde_json::to_string(&id_s).unwrap_or_default())));
        if dup { return Err(format!("duplicate request id: {id_s}")); }
        if n<0 { return Err("negative token count".into()); }
        let tv: Vec<u32> = if n==0 { vec![] } else if toks.is_null() { return Err("null tokens".into()); } else { unsafe{std::slice::from_raw_parts(toks,n as usize)}.to_vec() };
        if let Some(t)=tv.iter().find(|&&t| t>=s.vocab) { return Err(format!("token {t} outside vocabulary of size {}", s.vocab)); }
        if max_new<=0 && !tv.is_empty() { /* upstream allows max_tokens=0? core rejects negative; keep permissive */ }
        let mut cached_len=0usize; let mut cached_toks:Vec<u32>=vec![];
        if s.cap>0 && !tv.is_empty() && max_new>0 {
            let mut best: Option<(usize,usize)>=None;
            for (i,e) in s.cache.iter().enumerate() {
                if e.tokens.is_empty() { continue; }
                let l=lcp(&tv,&e.tokens);
                if l==e.tokens.len() && e.tokens.len()<tv.len() {
                    if best.map_or(true,|(_,bl)| e.tokens.len()>bl) { best=Some((i,e.tokens.len())); }
                }
            }
            if let Some((i,len))=best {
                if let Some(ent)=s.cache.remove(i) { cached_len=len; cached_toks=ent.tokens.clone(); s.hits+=1; s.read_tokens+=ent.tokens.len(); }
            }
            if cached_len==0 { s.misses+=1; }
        }
        let plen=tv.len();
        s.waiting.push_back(Seq{id:id_s,tokens:tv,prompt_len:plen,fed:cached_len,emitted:0,max_new:max_new.max(0) as usize});
        let _=cached_toks;
        Ok(cached_len as i64)
    };
    match run(){Ok(v)=>v as i32,Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_plan(h:*mut c_void) -> *const c_char {
    let run=||->Result<String,String>{
        let k=sch(h)?; let mut s=k.s.borrow_mut();
        if !s.poisoned.is_empty() { return Err(format!("scheduler invalid after internal failure: {}", s.poisoned)); }
        if s.plan.is_none() {
            while s.running.len()<s.max_seq { match s.waiting.pop_front(){Some(q)=>s.running.push(q),None=>break} }
            let mut left=s.budget; let mut rows=Vec::new();
            for seq in s.running.iter() {
                let take=left.min(seq.tokens.len().saturating_sub(seq.fed));
                let chunk:Vec<u32>=seq.tokens[seq.fed..seq.fed+take].to_vec();
                left-=take;
                let emit = seq.fed+take==seq.tokens.len() && seq.emitted<seq.max_new && (take>0 || seq.tokens.is_empty());
                rows.push(PlanRow{id:seq.id.clone(),chunk,emit});
            }
            s.plan=Some(rows);
        }
        let rows=s.plan.as_ref().unwrap();
        let feeds:Vec<Json>=rows.iter().map(|r| serde_json::json!({"id":r.id,"tokens":r.chunk,"emit":r.emit})).collect();
        Ok(serde_json::json!({"feeds":feeds}).to_string())
    };
    match run(){Ok(j)=>cs(&j),Err(e)=>{set_err(&e); cs(&format!("{{\"error\":{}}}", serde_json::to_string(&e).unwrap_or_default()))}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_commit(h:*mut c_void, next_json:*const c_char) -> *const c_char {
    let run=||->Result<String,String>{
        let k=sch(h)?; let mut s=k.s.borrow_mut();
        if !s.poisoned.is_empty() { return Err(format!("scheduler invalid after internal failure: {}", s.poisoned)); }
        let rows=s.plan.take().ok_or("commit without plan")?;
        let next: HashMap<String,u32> = serde_json::from_str(&rs(next_json)).unwrap_or_default();
        let mut events: Vec<Json> = Vec::new();
        for p in s.pending.drain(..) { if let Ok(v)=serde_json::from_str::<Json>(&p){ events.push(v); } }
        for row in rows {
            let pos=s.running.iter().position(|q| q.id==row.id).ok_or("planned sequence disappeared")?;
            let mut seq=s.running[pos].clone();
            seq.fed+=row.chunk.len();
            if row.emit {
                let nt=*next.get(&row.id).ok_or_else(|| format!("missing next token for {}", row.id))?;
                seq.emitted+=1;
                let finished=s.stop.contains(&nt) || seq.emitted>=seq.max_new;
                events.push(serde_json::json!({"id":seq.id,"token":nt,"finished":finished,"error":null}));
                if finished {
                    let toks:Vec<u32>=seq.tokens[..seq.fed.min(seq.tokens.len())].to_vec();
                    cache_insert(&mut s, toks);
                    s.running.remove(pos);
                    continue;
                } else { seq.tokens.push(nt); }
            }
            s.running[pos]=seq;
        }
        Ok(serde_json::json!({"events":events}).to_string())
    };
    match run(){Ok(j)=>cs(&j),Err(e)=>{ 
        if let Ok(k)=sch(h){ let mut s=k.s.borrow_mut(); if s.poisoned.is_empty(){ s.poisoned=e.clone(); } s.plan=None; }
        set_err(&e); cs(&format!("{{\"error\":{}}}", serde_json::to_string(&e).unwrap_or_default()))}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_cancel(h:*mut c_void,id:*const c_char)->i32{
    let run=||->Result<(),String>{
        let k=sch(h)?; let mut s=k.s.borrow_mut();
        if !s.poisoned.is_empty() { return Err(format!("scheduler invalid after internal failure: {}", s.poisoned)); }
        let id_s=rs(id);
        let mut found:Option<Seq>=None;
        if let Some(pos)=s.waiting.iter().position(|q| q.id==id_s){ found=Some(s.waiting.remove(pos).unwrap()); }
        else if let Some(pos)=s.running.iter().position(|q| q.id==id_s){ found=Some(s.running.remove(pos)); }
        let seq=found.ok_or_else(|| format!("unknown request id: {id_s}"))?;
        if seq.fed>0 { let toks:Vec<u32>=seq.tokens[..seq.fed.min(seq.tokens.len())].to_vec(); cache_insert(&mut s,toks); }
        s.plan=None;
        s.pending.push(serde_json::json!({"id":id_s,"token":null,"finished":true,"error":"cancelled"}).to_string());
        Ok(())
    };
    match run(){Ok(_)=>0,Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_is_empty(h:*mut c_void)->i32{
    match sch(h){Ok(k)=>{let s=k.s.borrow(); if s.waiting.is_empty()&&s.running.is_empty()&&s.pending.is_empty(){1}else{0}},Err(_)=>-1}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_stats_json(h:*mut c_void)->*const c_char{
    match sch(h){Ok(k)=>{let s=k.s.borrow(); cs(&serde_json::json!({"capacity":s.cap,"entries":s.cache.len(),"hits":s.hits,"misses":s.misses,"cached_tokens_read":s.read_tokens,"max_model_len":s.ctx,"max_sequences":s.max_seq}).to_string())},Err(e)=>{set_err(&e);cs("{}")}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_set_prefix_capacity(h:*mut c_void,cap:i32){
    if let Ok(k)=sch(h){ let mut s=k.s.borrow_mut(); s.cap=cap.max(0) as usize; while s.cache.len()>s.cap { s.cache.pop_front(); } }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_clear_prefix(h:*mut c_void){
    if let Ok(k)=sch(h){ k.s.borrow_mut().cache.clear(); }
}

// ---------- Extended full-coverage exports (checkpoint settings, batch matmul, submit-with-cache, math oracles) ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_quant_matmul_batch(h:*mut c_void, batch:i32, x:*const f32, xn:i32, out:*mut f32, cap:i32) -> i32 {
    let run = || -> Result<Vec<f32>,String> {
        let q=qm(h)?; if batch<=0 { return Err("batch must be positive".into()); }
        let cols=q.m.cols(); let rows=q.m.rows();
        let inp=f32_slice(x,xn)?; if inp.len() != batch as usize*cols { return Err(format!("batch input len {} != batch*cols {}", inp.len(), batch as usize*cols)); }
        check_f32(&inp)?; let w=q.m.dequantize_f32();
        let mut y=vec![0.0f32; batch as usize*rows];
        for b in 0..batch as usize { for r in 0..rows { let mut s=0.0f32; for c in 0..cols { s+=w[r*cols+c]*inp[b*cols+c]; } y[b*rows+r]=s; } }
        check_f32(&y)?; Ok(y)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_text_json(h:*mut c_void)->*const c_char{
    match ck(h){Ok(k)=>{let c=k.c.borrow(); let v=c.config.get("text_config").filter(|v| v.is_object()).unwrap_or(&c.config); cs(&v.to_string())},Err(e)=>{set_err(&e);cs("{}")}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_set_kv_fp16(h:*mut c_void,v:i32){ if let Ok(k)=ck(h){ k.c.borrow_mut().kv_fp16=v!=0; } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_kv_fp16(h:*mut c_void)->i32{ ck(h).map(|k| if k.c.borrow().kv_fp16{1}else{0}).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_set_target_quant(h:*mut c_void,ord:i32){ if let Ok(k)=ck(h){ k.c.borrow_mut().target_quant=ord; } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_target_quant(h:*mut c_void)->i32{ ck(h).map(|k| k.c.borrow().target_quant).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_set_quant_lm_head(h:*mut c_void,v:i32){ if let Ok(k)=ck(h){ k.c.borrow_mut().quant_lm_head=v!=0; } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_quant_lm_head(h:*mut c_void)->i32{ ck(h).map(|k| if k.c.borrow().quant_lm_head{1}else{0}).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_set_act_quant(h:*mut c_void,ord:i32){ if let Ok(k)=ck(h){ k.c.borrow_mut().act_quant=ord; } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_act_quant(h:*mut c_void)->i32{ ck(h).map(|k| k.c.borrow().act_quant).unwrap_or(-1) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_checkpoint_memory_stats_json(h:*mut c_void)->*const c_char{
    match ck(h){Ok(_)=>{
        let (mut rss,mut peak)=(0u64,0u64);
        if let Ok(s)=std::fs::read_to_string("/proc/self/status") { for ln in s.lines() { if let Some(r)=ln.strip_prefix("VmRSS:") { rss=r.split_whitespace().next().and_then(|x| x.parse::<u64>().ok()).unwrap_or(0)*1024; } if let Some(r)=ln.strip_prefix("VmHWM:") { peak=r.split_whitespace().next().and_then(|x| x.parse::<u64>().ok()).unwrap_or(0)*1024; } } }
        cs(&serde_json::json!({"phys_footprint_bytes":rss,"phys_footprint_peak_bytes":peak,"rss_peak_bytes":peak,"metal_allocated_bytes":0}).to_string())
    },Err(e)=>{set_err(&e);cs("{}")}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_submit_with_cache(h:*mut c_void,id:*const c_char,toks:*const u32,n:i32,max_new:i32,out:*mut i64) -> i32 {
    // peek miss metrics (mirrors replica): longest common prefix vs any cached entry
    let (mut miss_lcp,mut miss_len)=(0i64,0i64);
    if let Ok(k)=sch(h) {
        let s=k.s.borrow();
        if s.cap>0 && n>0 && !toks.is_null() {
            let tv:Vec<u32>=unsafe{std::slice::from_raw_parts(toks,n as usize)}.to_vec();
            for e in &s.cache { let l=lcp(&tv,&e.tokens) as i64; let el=e.tokens.len() as i64; if l>miss_lcp || (l==miss_lcp && l>0 && el>miss_len) { miss_lcp=l; miss_len=el; } }
        }
    }
    let cached=nb_inferrax_scheduler_submit(h,id,toks,n,max_new);
    if cached<0 { return -1; }
    if out.is_null() { return -1; }
    unsafe{ *out=cached as i64; *out.add(1)=if cached==0{miss_lcp}else{0}; *out.add(2)=if cached==0{miss_len}else{0}; }
    0
}
// ---------- qwen4/math.rs + qwen/mlp.rs route + fixture.rs + scheduler/lookahead.rs oracles ----------
fn sigmoid_f(x:f32)->f32{ 1.0/(1.0+(-x).exp()) }
fn softmax_inplace(v:&mut [f32]) -> Result<(),String> {
    if v.is_empty() { return Err("empty softmax".into()); }
    for x in v.iter() { if !x.is_finite() { return Err("non-finite logit".into()); } }
    let mx=v.iter().cloned().fold(f32::NEG_INFINITY,f32::max);
    let mut den=0.0f32; for x in v.iter_mut() { *x=(*x-mx).exp(); den+=*x; }
    for x in v.iter_mut() { *x/=den; } Ok(())
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_silu_vec(x:*const f32,n:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{ let v=f32_slice(x,n)?; check_f32(&v)?; Ok(v.iter().map(|&a| a*sigmoid_f(a)).collect()) };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_softmax(x:*const f32,n:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{ let mut v=f32_slice(x,n)?; softmax_inplace(&mut v)?; Ok(v) };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_grouped_rms_norm(x:*const f32,n:i32,off:*const f32,eps:f32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let xv=f32_slice(x,n)?; let ov=f32_slice(off,n)?; check_f32(&xv)?; check_f32(&ov)?;
        if xv.is_empty() || xv.len()!=ov.len() || xv.len()%4!=0 { return Err("invalid Qwen4 grouped RMSNorm dimensions".into()); }
        let d=xv.len()/4; let mut o=Vec::with_capacity(xv.len());
        for (stream,w) in xv.chunks_exact(d).zip(ov.chunks_exact(d)) {
            let ms: f32 = stream.iter().map(|a| a*a).sum::<f32>()/d as f32;
            if !ms.is_finite() { return Err("non-finite Qwen4 RMSNorm mean square".into()); }
            let inv=(ms+eps).sqrt().recip();
            o.extend(stream.iter().zip(w).map(|(&a,&ww)| a*inv*(1.0+ww)));
        } Ok(o)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_hc_mix(normed:*const f32,n:i32,up:*const f32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let nv=f32_slice(normed,n)?; let uv=f32_slice(up,n)?; check_f32(&nv)?; check_f32(&uv)?;
        if uv.len()!=nv.len() || uv.is_empty() || uv.len()%4!=0 { return Err("invalid Qwen4 input mix dimensions".into()); }
        let d=uv.len()/4; let mut m=vec![0.0f32;d];
        for (stream,w) in nv.chunks_exact(d).zip(uv.chunks_exact(d)) { for ((mm,&a),&logit) in m.iter_mut().zip(stream).zip(w) { *mm+=a*sigmoid_f(logit)/4.0; } }
        Ok(m)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_hc_inject(residual:*mut f32,rn:i32,x:*const f32,xn:i32,logits:*const f32)->i32{
    let run=||->Result<(),String>{
        let xv=f32_slice(x,xn)?; let lv=f32_slice(logits,4)?; check_f32(&xv)?;
        if lv.len()!=4 { return Err("invalid Qwen4 block injection dimensions".into()); }
        if xv.is_empty() || rn as usize != xv.len()*4 || residual.is_null() { return Err("invalid Qwen4 block injection dimensions".into()); }
        let scales:[f32;4]=[2.0*sigmoid_f(lv[0]/4.0),2.0*sigmoid_f(lv[1]/4.0),2.0*sigmoid_f(lv[2]/4.0),2.0*sigmoid_f(lv[3]/4.0)];
        let r=unsafe{std::slice::from_raw_parts_mut(residual,rn as usize)};
        let d=xv.len();
        for (stream,&sc) in r.chunks_exact_mut(d).zip(scales.iter()) { for (rr,&a) in stream.iter_mut().zip(xv.iter()) { *rr+=sc*a; } }
        Ok(())
    };
    match run(){Ok(())=>0,Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ple_gate(key:*const f32,n:i32,query:*const f32,value:*const f32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let kv=f32_slice(key,n)?; let qv=f32_slice(query,n)?; let vv=f32_slice(value,n/4)?; check_f32(&kv)?; check_f32(&qv)?; check_f32(&vv)?;
        let d=vv.len();
        if d==0 || kv.len()!=qv.len() || kv.len()!=d*4 { return Err("invalid Qwen4 PLE projection dimensions".into()); }
        let mut g=Vec::with_capacity(kv.len());
        for (k,q) in kv.chunks_exact(d).zip(qv.chunks_exact(d)) {
            let dot: f32 = k.iter().zip(q).map(|(&a,&b)| a*b).sum::<f32>()/(d as f32).sqrt();
            let score=if dot==0.0 {0.0} else { dot.abs().max(1e-6).sqrt().copysign(dot) };
            let scale=sigmoid_f(score);
            g.extend(vv.iter().map(|&a| a*scale));
        } Ok(g)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_route_topk(logits:*const f32,n:i32,k:i32,normalize:i32,out_ids:*mut i32,out_probs:*mut f32,cap:i32)->i32{
    let run=||->Result<(Vec<i32>,Vec<f32>),String>{
        let mut lg=f32_slice(logits,n)?;
        if k<=0 || k as usize>lg.len() { return Err("invalid num_experts_per_tok".into()); }
        if lg.iter().any(|v| !v.is_finite()) { return Err("invalid router logits".into()); }
        if cap<k || out_ids.is_null() || out_probs.is_null() { return Err("route output capacity".into()); }
        let mut ranked:Vec<(usize,f32)>=lg.iter().copied().enumerate().collect();
        let ord=|a:&(usize,f32),b:&(usize,f32)| if a.1==b.1 {a.0.cmp(&b.0)} else {b.1.total_cmp(&a.1)};
        if (k as usize)<ranked.len() { ranked.select_nth_unstable_by(k as usize,ord); }
        ranked.truncate(k as usize); ranked.sort_unstable_by(ord);
        softmax_inplace(&mut lg)?;
        for (id,p) in &mut ranked { *p=lg[*id]; }
        if normalize!=0 { let mass:f32=ranked.iter().map(|(_,p)| p).sum(); for (_,p) in &mut ranked { *p/=mass; } }
        Ok((ranked.iter().map(|(i,_)| *i as i32).collect(), ranked.iter().map(|(_,p)| *p).collect()))
    };
    match run(){Ok((ids,ps))=>{ unsafe{ std::ptr::copy_nonoverlapping(ids.as_ptr(),out_ids,ids.len()); std::ptr::copy_nonoverlapping(ps.as_ptr(),out_probs,ps.len()); } ids.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
fn next_bits(state:&mut u32)->u32{ *state^=*state<<13; *state^=*state>>17; *state^=*state<<5; *state }
fn sample_f(state:&mut u32)->f32{ (next_bits(state)>>21) as f32*(1.0/1024.0)-1.0 }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_fixture(width:i32,hidden:i32,experts:i32,router_out:*mut f32,rcap:i32,packed_out:*mut u8,pcap:i32,scales_out:*mut f32,scap:i32,input_out:*mut f32,icap:i32)->i32{
    let run=||->Result<(),String>{
        if width<=0||hidden<=0||experts<=0 { return Err("invalid fixture shape".into()); }
        let (w,h,e)=(width as usize,hidden as usize,experts as usize);
        let ml=w*h; let rl=e*w; let pl=e*3*ml/2; let sl=e*3*(ml/32);
        if rcap<rl as i32||pcap<pl as i32||scap<sl as i32||icap<w as i32||router_out.is_null()||packed_out.is_null()||scales_out.is_null()||input_out.is_null() { return Err("fixture output capacity".into()); }
        let mut state:u32=0xcafe_f00d;
        let input:Vec<f32>=(0..w).map(|_| sample_f(&mut state)).collect();
        let rn=1.0/(w as f32).sqrt();
        let router:Vec<f32>=(0..e*w).map(|_| sample_f(&mut state)*rn).collect();
        let mut packed:Vec<u8>=Vec::with_capacity(pl);
        for _ in 0..pl/4 { packed.extend_from_slice(&next_bits(&mut state).to_le_bytes()); }
        let gpm=ml/32; let dn=1.0/(h as f32).sqrt();
        let mut scales:Vec<f32>=Vec::with_capacity(sl);
        for _ in 0..e { for norm in [rn,rn,dn] { scales.extend((0..gpm).map(|_| (0.18+0.04*sample_f(&mut state))*norm)); } }
        unsafe{ std::ptr::copy_nonoverlapping(router.as_ptr(),router_out,rl); std::ptr::copy_nonoverlapping(packed.as_ptr(),packed_out,pl); std::ptr::copy_nonoverlapping(scales.as_ptr(),scales_out,sl); std::ptr::copy_nonoverlapping(input.as_ptr(),input_out,w); }
        Ok(())
    };
    match run(){Ok(())=>0,Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_shortconv_push(weights:*const f32,wn:i32,kernel:i32,dilation:i32,history:*const f32,hn:i32,channels:i32,x:*const f32,out:*mut f32,cap:i32)->i32{
    // weights: channel-major oldest tap first (wn = kernel*channels). history: newest-first flat [hist_len, channels].
    let run=||->Result<Vec<f32>,String>{
        let wv=f32_slice(weights,wn)?; let xv=f32_slice(x,channels)?; check_f32(&wv)?; check_f32(&xv)?;
        if channels<=0||kernel<=0||dilation<=0||wv.len()!=kernel as usize*channels as usize { return Err("invalid ShortConv weights".into()); }
        let (k,ch)=(kernel as usize,channels as usize);
        // build newest-first planes like upstream new(): for tap in (0..kernel).rev() take column tap across channel-major weights
        let mut planes:Vec<f32>=Vec::with_capacity(wv.len());
        for tap in (0..k).rev() { planes.extend(wv.chunks_exact(k).map(|w| w[tap])); }
        // samples: x first, then history rows step_by(dilation) i.e. rows 0, dilation, 2*dilation... (history newest first, current prepended)
        let hv=f32_slice(history,hn)?; if channels>0 && hn>0 && (hn as usize)%(channels as usize)!=0 { return Err("invalid ShortConv history".into()); }
        let mut samples:Vec<Vec<f32>>=vec![xv.clone()];
        let mut idx=0usize;
        while idx<hn as usize {
            if idx%(dilation as usize)==0 { let row=&hv[idx*ch..(idx+1)*ch]; samples.push(row.to_vec()); }
            idx+=1;
            if samples.len()>=k { break; }
        }
        // Actually upstream: history includes current as front; step_by(dilation) over [x, hist0, hist1...]. idx over combined: position p=0 ->x, p>=1 -> hist[p-1]; step dilation.
        // Recompute correctly:
        let mut sel:Vec<Vec<f32>>=Vec::new();
        let total=1+(hn as usize)/ch.max(1);
        let mut p=0usize;
        while p<total && sel.len()<k {
            if p==0 { sel.push(xv.clone()); } else { let r=p-1; sel.push(hv[r*ch..(r+1)*ch].to_vec()); }
            p+=dilation as usize;
        }
        let mut o=vec![0.0f32;ch];
        for (wv2,samp) in planes.chunks_exact(ch).zip(sel.iter()) { for ((s,&w),&v) in o.iter_mut().zip(wv2).zip(samp) { *s+=w*v; } }
        for v in &mut o { *v=(*v)*sigmoid_f(*v); }
        Ok(o)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_lookahead_propose(history:*const i32,hn:i32,new_toks:*const i32,nn:i32,cap:i32,vocab:i32,digits:*const i32,out:*mut i32,out_cap:i32)->i32{
    let run=||->Result<Vec<i32>,String>{
        if cap<0||vocab<=0 { return Err("invalid lookahead args".into()); }
        let hv=if hn<=0{vec![]}else if history.is_null(){return Err("null history".into())}else{unsafe{std::slice::from_raw_parts(history,hn as usize)}.to_vec()};
        let nv=if nn<=0{vec![]}else if new_toks.is_null(){return Err("null new".into())}else{unsafe{std::slice::from_raw_parts(new_toks,nn as usize)}.to_vec()};
        let dig:Option<[i32;10]>=if digits.is_null(){None}else{let a=unsafe{std::slice::from_raw_parts(digits,10)}; Some(a.try_into().unwrap())};
        let need=|v:&Vec<i32>| if (v.len() as i32)>out_cap||out.is_null() { Err("lookahead output capacity".into()) } else { Ok(v.clone()) };
        // counters branch (upstream counters())
        let counters=|ids_in:&[i32]| -> Option<Vec<i32>> {
            let digits=dig.as_ref()?;
            let mut ids: &[i32]=ids_in;
            let end=ids.iter().rev().take(33).position(|id| digits.contains(id))?;
            if end==0 { return None; }
            let sep_len=end; let mut sep:Vec<i32>=ids[ids.len()-sep_len..].to_vec();
            let mut values=[0i64;3];
            let mut cur:Vec<i32>=ids.to_vec();
            for value in &mut values {
                if cur.len()<sep_len { return None; }
                if &cur[cur.len()-sep_len..]!=sep.as_slice() { return None; }
                cur.truncate(cur.len()-sep_len);
                let length=cur.iter().rev().take(20).take_while(|id| digits.contains(id)).count();
                if !(1..=19).contains(&length) { return None; }
                let field=cur[cur.len()-length..].to_vec();
                if length>1 && field[0]==digits[0] { return None; }
                for id in &field { let d=digits.iter().position(|x| x==id)? as i64; *value=value.checked_mul(10)?.checked_add(d)?; }
                cur.truncate(cur.len()-length);
            }
            let (mut last,middle,first)=(values[0],values[1],values[2]);
            // upstream destructures [last,middle,first] from the three stripped fields in order last..first; values[0] is last field.
            let step=last-middle; if step!=middle-first||step==0 { return None; }
            let mut oo=Vec::new();
            while (oo.len() as i32)<cap {
                let nxt=last.checked_add(step).filter(|&n| n>=0)?;
                let field=nxt.to_string();
                let toks:Vec<i32>=field.bytes().map(|b| digits[(b-b'0') as usize]).collect();
                oo.extend(toks.iter().copied().chain(sep.iter().copied()).take(cap as usize-oo.len()));
                if (oo.len() as i32)>=cap { break; }
                last=nxt;
            }
            Some(oo)
        };
        let tail_start=hv.len().saturating_sub(512);
        let mut ids:Vec<i32>=Vec::new(); ids.extend_from_slice(&hv[tail_start..]); ids.extend_from_slice(&nv);
        let n=ids.len();
        if let Some(f)=counters(&ids) { return need(&f); }
        for period in 1..=(n/3).min(32) {
            let last=n-period;
            if !(last..n).all(|i| ids[i]-ids[i-period]==ids[i-period]-ids[i-2*period]) { continue; }
            for i in last..last+cap as usize {
                let Some(tok)=ids[i].checked_add(ids[i]-ids[i-period]) else { break };
                if tok<0||tok as u32>=vocab as u32 { break; }
                ids.push(tok);
            }
            return need(&ids.split_off(n));
        }
        if n>=1 {
            for len in (3..=n.saturating_sub(1).min(32)).rev() {
                if len==0||len>n-1 { continue; }
                let needle=&ids[n-len..];
                let starts:Vec<usize>=(0..=(n-1-len)).filter(|&s| &ids[s..s+len]==needle).collect();
                if let Some(&start)=starts.last() {
                    for i in start+len..start+len+cap as usize { if i>=ids.len() { break; } ids.push(ids[i]); }
                    return need(&ids.split_off(n));
                }
            }
        }
        Ok(vec![])
    };
    match run(){Ok(xs)=>{ if out.is_null()&&!xs.is_empty(){set_err("null lookahead out");-1}else if (xs.len() as i32)>out_cap {set_err("lookahead output capacity");-1} else { if !xs.is_empty(){unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),out,xs.len());}} xs.len() as i32 } },Err(e)=>{set_err(&e);-1}}
}

#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_free_string(p:*mut c_char){
    if !p.is_null() { unsafe { drop(CString::from_raw(p)); } }
}

// ---------- Full-module transpilation (round 2): shared helpers ----------
fn dot_f(a:&[f32],b:&[f32])->f32{ a.iter().zip(b.iter()).map(|(x,y)| x*y).sum() }
fn rms_inplace(x:&mut [f32],w:&[f32],eps:f32,offset:f32){
    if x.is_empty(){return;}
    let inv=(dot_f(x,x)/x.len() as f32+eps).sqrt().recip();
    for (v,ww) in x.iter_mut().zip(w.iter()){ *v*=inv*(ww+offset); }
}
fn i32_slice(p:*const i32,n:i32)->Result<Vec<i32>,String>{
    if n<0{return Err("negative length".into());} if n==0{return Ok(vec![]);}
    if p.is_null(){return Err("null i32 pointer".into());}
    Ok(unsafe{std::slice::from_raw_parts(p,n as usize)}.to_vec())
}
fn write_i32(p:*mut i32,xs:&[i32],cap:i32)->i32{
    if cap<xs.len() as i32||p.is_null(){return -1;}
    unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),p,xs.len());} xs.len() as i32
}
fn write_bytes(p:*mut u8,xs:&[u8],cap:i32)->i32{
    if cap<xs.len() as i32||p.is_null(){return -1;}
    unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),p,xs.len());} xs.len() as i32
}
fn write_i64(p:*mut i64,xs:&[i64],cap:i32)->i32{
    if cap<xs.len() as i32||p.is_null(){return -1;}
    unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),p,xs.len());} xs.len() as i32
}
fn f64_slice(p:*const f64,n:i32)->Result<Vec<f64>,String>{
    if n<0{return Err("negative length".into());} if n==0{return Ok(vec![]);}
    if p.is_null(){return Err("null f64 pointer".into());}
    Ok(unsafe{std::slice::from_raw_parts(p,n as usize)}.to_vec())
}

// ---------- generation: SIGINT bridge counters (async-signal-safe atomics) ----------
static SIGINT_COUNT: std::sync::atomic::AtomicUsize = std::sync::atomic::AtomicUsize::new(0);
static INTERRUPT_FLAG: std::sync::atomic::AtomicBool = std::sync::atomic::AtomicBool::new(false);
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_request_interrupt(){ SIGINT_COUNT.fetch_add(1,std::sync::atomic::Ordering::Relaxed); INTERRUPT_FLAG.store(true,std::sync::atomic::Ordering::Relaxed); }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_clear_interrupt(){ SIGINT_COUNT.store(0,std::sync::atomic::Ordering::Relaxed); INTERRUPT_FLAG.store(false,std::sync::atomic::Ordering::Relaxed); }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_sigint_count()->i32{ SIGINT_COUNT.load(std::sync::atomic::Ordering::Relaxed) as i32 }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_interrupt_requested()->i32{ if INTERRUPT_FLAG.load(std::sync::atomic::Ordering::Relaxed){1}else{0} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_generation_positive(name:*const c_char,value:*const c_char,max:i32)->i32{
    let (nm,v)=(rs(name),rs(value));
    match v.trim().parse::<i64>(){ Ok(n) if n>=1&&n<=max as i64=>n as i32, _=>{set_err(&format!("{nm} must be between 1 and {max}")); -1} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_is_help_flag(s:*const c_char)->i32{ let v=rs(s); if v=="-h"||v=="--help"{1}else{0} }

// ---------- linear: all_finite + process memory stats ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_all_finite(p:*const f32,n:i32)->i32{
    match f32_slice(p,n){ Ok(v)=>{ let m=v.iter().map(|x| x.to_bits()&0x7fff_ffffu32).fold(0u32,u32::max); if m<f32::INFINITY.to_bits(){1}else{0} }, Err(_)=>0 }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_memory_stats_json()->*const c_char{
    let mut rss:u64=0; let mut peak:u64=0;
    if let Ok(s)=std::fs::read_to_string("/proc/self/statm"){
        let f:Vec<&str>=s.split_whitespace().collect();
        if f.len()>=2{ if let Ok(pg)=f[1].parse::<u64>(){ rss=pg*4096; } }
    }
    if let Ok(s)=std::fs::read_to_string("/proc/self/status"){
        for line in s.lines(){ if let Some(rest)=line.strip_prefix("VmHWM:"){
            let kb:u64=rest.split_whitespace().next().and_then(|x| x.parse().ok()).unwrap_or(0); peak=kb*1024;
        }}
    }
    if peak==0{peak=rss;}
    cs(&serde_json::json!({"phys_footprint_bytes":rss,"phys_footprint_peak_bytes":peak,"rss_peak_bytes":peak,"metal_allocated_bytes":0}).to_string())
}

// ---------- decoder: speculative verification prefix ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_verify_prefix_len(pred:*const i32,pn:i32,drafts:*const i32,dn:i32)->i32{
    let run=||->Result<i32,String>{
        let p=i32_slice(pred,pn)?; let d=i32_slice(drafts,dn)?;
        Ok(p.iter().zip(d.iter()).take_while(|(a,b)| a==b).count() as i32)
    };
    match run(){Ok(v)=>v,Err(e)=>{set_err(&e);-1}}
}

// ---------- fixture: max_error with upstream tolerance ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_fixture_max_error(out:*const f32,exp:*const f32,n:i32)->f32{
    let run=||->Result<f32,String>{
        let a=f32_slice(out,n)?; let b=f32_slice(exp,n)?;
        if a.len()!=b.len(){return Err(format!("output length {}, expected {}",a.len(),b.len()));}
        let mut maximum=0.0f32;
        for (i,(&actual,&want)) in a.iter().zip(b.iter()).enumerate(){
            if !actual.is_finite()||!want.is_finite(){return Err(format!("output[{i}] is nonfinite: got {actual}, expected {want}"));}
            let error=(actual-want).abs(); let tol=2e-4f32+1e-3*want.abs();
            if error>tol{return Err(format!("output[{i}]: got {actual}, expected {want}, error {error} exceeds {tol}"));}
            maximum=maximum.max(error);
        }
        Ok(maximum)
    };
    match run(){Ok(v)=>v,Err(e)=>{set_err(&e);f32::NAN}}
}

// ---------- prism: signed Hadamard (Sylvester-Walsh) ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prism_block_valid(block:i32)->i32{ if matches!(block,512|1024|2048|4096){1}else{0} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_signed_hadamard(x:*const f32,n:i32,signs:*const f32,sn:i32,block:i32,inverse:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let mut v=f32_slice(x,n)?; let sg=f32_slice(signs,sn)?; check_f32(&v)?; check_f32(&sg)?;
        if block<=0||(block as usize)>v.len()||v.len()%(block as usize)!=0{return Err("invalid Hadamard block".into());}
        if sg.len()<v.len(){return Err("Hadamard signs shorter than input".into());}
        let b=block as usize; let scale=1.0/(b as f32).sqrt(); let inv=inverse!=0;
        for (chunk,sgc) in v.chunks_exact_mut(b).zip(sg.chunks_exact(b)){
            if !inv{ for (lane,s) in chunk.iter_mut().zip(sgc.iter()){*lane*=s;} }
            let mut stride=1usize;
            while stride<b{
                for pair in chunk.chunks_exact_mut(stride*2){
                    let (lo,hi)=pair.split_at_mut(stride);
                    for (a,bb) in lo.iter_mut().zip(hi.iter_mut()){ let (u,w)=(*a,*bb); *a=u+w; *bb=u-w; }
                }
                stride*=2;
            }
            for (lane,s) in chunk.iter_mut().zip(sgc.iter()){ *lane*=scale; if inv{*lane*=s;} }
        }
        Ok(v)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}

// ---------- qwen: RMSNorm with folded offset ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_rms(x:*const f32,n:i32,w:*const f32,eps:f32,offset:f32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let mut v=f32_slice(x,n)?; let wv=f32_slice(w,n)?; check_f32(&v)?; check_f32(&wv)?;
        if v.is_empty(){return Err("empty RMSNorm input".into());}
        rms_inplace(&mut v,&wv,eps,offset); Ok(v)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}

// ---------- qwen35: norm offset convention from conv shapes [layers x 3] ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen35_norm_offset(shapes:*const i32,n:i32)->f32{
    let run=||->Result<f32,String>{
        let s=i32_slice(shapes,n.checked_mul(3).ok_or("shape count overflow")?)?;
        let mut offset:Option<f32>=None;
        for t in s.chunks_exact(3){
            let (a,b,c)=(t[0],t[1],t[2]);
            let cur=if a>0&&b==1&&c>1{1.0f32}else if a>0&&c==1&&b>1{0.0f32}else{return Err(format!("ambiguous RMSNorm convention for shape [{a}, {b}, {c}]"));};
            if let Some(prev)=offset.replace(cur){ if prev!=cur{return Err("mixed Qwen RMSNorm conventions".into());} }
        }
        offset.ok_or_else(|| "cannot determine Qwen RMSNorm convention without a hybrid convolution".to_string())
    };
    match run(){Ok(v)=>v,Err(e)=>{set_err(&e);f32::NAN}}
}

// ---------- qwen4: constellation ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_sigmoid_scalar(x:f32)->f32{ sigmoid_f(x) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_shortconv_planes(w:*const f32,wn:i32,kernel:i32,channels:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let wv=f32_slice(w,wn)?; check_f32(&wv)?;
        if kernel<=0||channels<=0||wv.len()!=kernel as usize*channels as usize{return Err("invalid ShortConv weights".into());}
        let (k,ch)=(kernel as usize,channels as usize);
        let mut planes:Vec<f32>=Vec::with_capacity(wv.len());
        for tap in (0..k).rev(){ planes.extend(wv.chunks_exact(k).map(|w2| w2[tap])); }
        let _=ch; Ok(planes)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ngrams_rows(token:i32,vocab:i32,eos:i32,heads_per_order:i32,
    mult:*const i64,mn:i32,sizes:*const i64,sn:i32,offsets:*const i64,on:i32,prev:*mut i32,pn:i32,out:*mut i32,cap:i32)->i32{
    let run=||->Result<Vec<i32>,String>{
        let rd=|p:*const i64,n:i32|->Result<Vec<i64>,String>{ if n<0{return Err("negative length".into());} if n==0{return Ok(vec![]);} if p.is_null(){return Err("null i64".into());} Ok(unsafe{std::slice::from_raw_parts(p,n as usize)}.to_vec()) };
        let m=rd(mult,mn)?; let sz=rd(sizes,sn)?; let off=rd(offsets,on)?;
        if eos<0||eos>=vocab||m.len()<2||heads_per_order<=0||(m.len()-1)*(heads_per_order as usize)!=sz.len()||sz.len()!=off.len()
            ||m.iter().any(|&x| x<=0||x.checked_mul(vocab as i64).is_none()){ return Err("invalid Qwen4 n-gram parameters".into()); }
        let mut total:i64=0;
        for (&size,&offset) in sz.iter().zip(off.iter()){
            if size<=0||offset!=total{return Err("invalid Qwen4 n-gram sizes or offsets".into());}
            total=total.checked_add(size).ok_or("Qwen4 PLE table overflow")?;
        }
        if pn!=(m.len()-1) as i32||prev.is_null(){return Err("invalid n-gram previous state".into());}
        let mut previous=unsafe{std::slice::from_raw_parts(prev,pn as usize)}.to_vec();
        let hpo=heads_per_order as usize;
        let mut hash: i64=(token as i64)*m[0];
        let mut rows:Vec<i32>=Vec::with_capacity(sz.len());
        let mut offset:i64=0;
        for (i,heads) in sz.chunks_exact(hpo).enumerate(){
            hash^=(previous[i] as i64)*m[i+1];
            for &size in heads{ rows.push((offset+hash%size) as i32); offset+=size; }
        }
        if token==eos{ previous.fill(eos); } else { previous.rotate_right(1); previous[0]=token; }
        unsafe{std::ptr::copy_nonoverlapping(previous.as_ptr(),prev,previous.len());}
        Ok(rows)
    };
    match run(){Ok(xs)=>write_i32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}

// ---------- mistral5: wide-residual streams, GDP delta product, routing ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_rms_norm(x:*const f32,n:i32,w:*const f32,eps:f32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{ let mut v=f32_slice(x,n)?; let wv=f32_slice(w,n)?; check_f32(&v)?; check_f32(&wv)?; if v.is_empty(){return Err("empty rms_norm".into());} rms_inplace(&mut v,&wv,eps,0.0); Ok(v) };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_dot(a:*const f32,b:*const f32,n:i32)->f32{
    match (f32_slice(a,n),f32_slice(b,n)){(Ok(x),Ok(y))=>dot_f(&x,&y),_=>f32::NAN}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_accumulate(dst:*mut f32,dn:i32,src:*const f32,sn:i32,scale:f32)->i32{
    let run=||->Result<Vec<f32>,String>{ let mut d=f32_slice(dst,dn)?; let s=f32_slice(src,sn)?; check_f32(&d)?; check_f32(&s)?; if d.len()!=s.len(){return Err("accumulate length mismatch".into());} for (x,y) in d.iter_mut().zip(s.iter()){*x+=scale*y;} Ok(d) };
    match run(){Ok(xs)=>{ if !dst.is_null(){unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),dst,xs.len());}} xs.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_read_streams(streams:*const f32,sn:i32,logits:*const f32,ln:i32,dim:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let s=f32_slice(streams,sn)?; let l=f32_slice(logits,ln)?; check_f32(&s)?; check_f32(&l)?;
        if dim<=0||s.len()%(dim as usize)!=0||l.len()!=s.len()/dim as usize{return Err("read_streams dimensions".into());}
        let d=dim as usize; let mut read=vec![0.0f32;d];
        for (stream,&logit) in s.chunks_exact(d).zip(l.iter()){ let g=sigmoid_f(logit); for (x,y) in read.iter_mut().zip(stream.iter()){*x+=g*y;} }
        Ok(read)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_write_streams(streams:*mut f32,sn:i32,update:*const f32,un:i32,write_l:*const f32,ret_l:*const f32,ln:i32,max_forget:f32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let mut s=f32_slice(streams,sn)?; let u=f32_slice(update,un)?; let w=f32_slice(write_l,ln)?; let r=f32_slice(ret_l,ln)?;
        check_f32(&s)?; check_f32(&u)?; check_f32(&w)?; check_f32(&r)?;
        if un<=0||s.len()%(un as usize)!=0||ln as usize!=s.len()/un as usize{return Err("write_streams dimensions".into());}
        let d=un as usize;
        for (i,stream) in s.chunks_exact_mut(d).enumerate(){
            let keep=1.0-max_forget*sigmoid_f(-r[i]); let gain=2.0*sigmoid_f(w[i]);
            for (x,y) in stream.iter_mut().zip(u.iter()){ *x=keep*(*x)+gain*y; }
        }
        Ok(s)
    };
    match run(){Ok(xs)=>{unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),streams,xs.len());} xs.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_activate(x:*const f32,n:i32,clamp:f32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{ let v=f32_slice(x,n)?; check_f32(&v)?; if clamp<=0.0||!clamp.is_finite(){return Err("invalid clamp".into());}
        Ok(v.iter().map(|&a| (clamp*(a.max(0.0)/clamp).tanh()).powi(2)).collect()) };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_route(logits:*const f32,n:i32,bias:*const f32,k:i32,scale:f32,out_ids:*mut i32,out_w:*mut f32,cap:i32)->i32{
    let run=||->Result<(Vec<i32>,Vec<f32>),String>{
        let l=f32_slice(logits,n)?; let b=f32_slice(bias,n)?; check_f32(&l)?; check_f32(&b)?;
        if k<=0||k as usize>l.len()||cap<k||out_ids.is_null()||out_w.is_null(){return Err("invalid route args".into());}
        let mut routes:Vec<(usize,f32)>=l.iter().map(|&z| sigmoid_f(z)).enumerate().collect();
        routes.sort_by(|&(i,a),&(j,bb)| (bb+b[j]).total_cmp(&(a+b[i])));
        routes.truncate(k as usize);
        let sum: f32=routes.iter().map(|r| r.1).sum::<f32>().max(1e-20);
        for (_,weight) in &mut routes{ *weight=*weight/sum*scale; }
        Ok((routes.iter().map(|(i,_)| *i as i32).collect(), routes.iter().map(|(_,w)| *w).collect()))
    };
    match run(){Ok((ids,ws))=>{unsafe{std::ptr::copy_nonoverlapping(ids.as_ptr(),out_ids,ids.len()); std::ptr::copy_nonoverlapping(ws.as_ptr(),out_w,ws.len());} ids.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_convolve(qkv:*mut f32,qn:i32,weights:*const f32,wn:i32,history:*mut f32,hn:i32)->i32{
    let run=||->Result<(Vec<f32>,Vec<f32>),String>{
        let mut q=f32_slice(qkv,qn)?; let w=f32_slice(weights,wn)?; let mut h=f32_slice(history,hn)?;
        check_f32(&q)?; check_f32(&w)?; check_f32(&h)?;
        if q.is_empty()||w.is_empty()||w.len()%q.len()!=0{return Err("convolve dimensions".into());}
        let kernel=w.len()/q.len(); let past=kernel.saturating_sub(1);
        if h.len()!=q.len()*past{return Err("convolve history length".into());}
        for i in 0..q.len(){
            let ww=&w[i*kernel..(i+1)*kernel]; let hh=&mut h[i*past..(i+1)*past];
            let y=dot_f(hh,&ww[..past])+q[i]*ww[past];
            if past>0{ hh.copy_within(1..,0); hh[past-1]=q[i]; }
            q[i]=y*sigmoid_f(y);
        }
        Ok((q,h))
    };
    match run(){Ok((q,h))=>{unsafe{std::ptr::copy_nonoverlapping(q.as_ptr(),qkv,q.len()); if hn>0{std::ptr::copy_nonoverlapping(h.as_ptr(),history,h.len());}} q.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_decay(logit:f32,dt_bias:f32,a_log:f32)->f32{
    let dt=logit+dt_bias; let softplus=dt.max(0.0)+(-dt.abs()).exp().ln_1p(); (-a_log.exp()*softplus).exp()
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_gated_norm(out_a:*mut f32,on:i32,gate:*const f32,gn:i32,w:*const f32,wn:i32,dim:i32,eps:f32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let mut o=f32_slice(out_a,on)?; let g=f32_slice(gate,gn)?; let wv=f32_slice(w,wn)?;
        check_f32(&o)?; check_f32(&g)?; check_f32(&wv)?;
        if dim<=0||o.len()!=g.len()||wv.len()!=o.len()||o.len()%(dim as usize)!=0{return Err("gated_norm dimensions".into());}
        for (y,&z) in o.iter_mut().zip(g.iter()){ *y*=z*sigmoid_f(z); }
        let d=dim as usize;
        for (x,ww) in o.chunks_exact_mut(d).zip(wv.chunks_exact(d)) { rms_inplace(x,ww,eps,0.0); }
        Ok(o)
    };
    match run(){Ok(xs)=>{unsafe{std::ptr::copy_nonoverlapping(xs.as_ptr(),out_a,xs.len());} xs.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_delta_product(state:*mut f32,sn:i32,q:*const f32,dk:i32,keys:*mut f32,kn:i32,values:*const f32,vn:i32,decay:f32,betas:*const f32,bn:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<(Vec<f32>,Vec<f32>,Vec<f32>),String>{
        let mut st=f32_slice(state,sn)?; let qq=f32_slice(q,dk)?; let mut kk=f32_slice(keys,kn)?;
        let vv=f32_slice(values,vn)?; let bb=f32_slice(betas,bn)?;
        check_f32(&st)?; check_f32(&qq)?; check_f32(&kk)?; check_f32(&vv)?; check_f32(&bb)?;
        if dk<=0||sn<0||kn<0||(sn as usize)%(dk as usize)!=0{return Err("delta_product state dimensions".into());}
        let d=dk as usize; let dv=(sn as usize)/d; let steps=(kn as usize)/d;
        if vn<0||bn<0||(vn as usize)!=steps*dv||(bn as usize)!=steps{return Err("delta_product value dimensions".into());}
        for x in st.iter_mut(){*x*=decay;}
        for ((k,v),&blog) in kk.chunks_exact_mut(d).zip(vv.chunks_exact(dv)).zip(bb.iter()){
            let norm=(dot_f(k,k)+1e-6).sqrt().recip();
            for x in k.iter_mut(){*x*=norm;}
            let beta=sigmoid_f(blog);
            for (row,value) in st.chunks_exact_mut(d).zip(v.iter()){
                let delta=beta*(value-dot_f(row,k));
                for (x,&kv) in row.iter_mut().zip(k.iter()){*x+=delta*kv;}
            }
        }
        let scale=((dot_f(&qq,&qq)+1e-6)*d as f32).sqrt().recip();
        let oo:Vec<f32>=st.chunks_exact(d).map(|row| dot_f(row,&qq)*scale).collect();
        Ok((st,kk,oo))
    };
    match run(){Ok((st,kk,oo))=>{unsafe{std::ptr::copy_nonoverlapping(st.as_ptr(),state,st.len()); std::ptr::copy_nonoverlapping(kk.as_ptr(),keys,kk.len());} write_f32(out,&oo,cap)},Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_kv_attend(keys:*const f32,kn:i32,vals:*const f32,vn:i32,qkv:*const f32,qn:i32,dim:i32,out:*mut f32,cap:i32)->i32{
    // Stateless single-step: keys/vals are prior cache; qkv = queries ++ [k_new(dim), v_new(dim)].
    let run=||->Result<Vec<f32>,String>{
        let mut ks=f32_slice(keys,kn)?; let mut vs=f32_slice(vals,vn)?; let q=f32_slice(qkv,qn)?;
        check_f32(&ks)?; check_f32(&vs)?; check_f32(&q)?;
        if dim<=0||qn<2*dim||(qn-2*dim)%dim!=0{return Err("kv attend dimensions".into());}
        let d=dim as usize; let (queries,kv)=q.split_at(q.len()-2*d);
        ks.extend_from_slice(&kv[..d]); vs.extend_from_slice(&kv[d..]);
        if ks.len()%d!=0||vs.len()!=ks.len(){return Err("kv cache dimensions".into());}
        let scale=(d as f32).sqrt().recip();
        let mut output=vec![0.0f32;queries.len()];
        let mut scores=vec![0.0f32;ks.len()/d];
        for (qchunk,outc) in queries.chunks_exact(d).zip(output.chunks_exact_mut(d)){
            for (s,key) in scores.iter_mut().zip(ks.chunks_exact(d)){*s=dot_f(qchunk,key)*scale;}
            let mx=scores.iter().copied().fold(f32::NEG_INFINITY,f32::max);
            let mut sum=0.0f32; for s in scores.iter_mut(){*s=(*s-mx).exp(); sum+=*s;}
            for (s,value) in scores.iter().zip(vs.chunks_exact(d)){ for (x,&y) in outc.iter_mut().zip(value.iter()){*x+=(s/sum)*y;} }
        }
        Ok(output)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}

// ---------- dflash2: cpu_topk + DepthModel (EWLS) + Dinkelbach depth ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_cpu_topk(logits:*const f32,n:i32,k:i32,out_ids:*mut i32,out_vals:*mut f32,cap:i32)->i32{
    let run=||->Result<(Vec<i32>,Vec<f32>),String>{
        let l=f32_slice(logits,n)?; check_f32(&l)?;
        if l.is_empty()||k<=0||cap<k{return Err("non-finite DFlash2 logits".into());}
        let kk=k as usize; let mut top:Vec<(u32,f32)>=Vec::with_capacity(kk+1);
        for (id,&val) in l.iter().enumerate(){
            let id=id as u32;
            if top.len()<kk||val>top.last().unwrap().1||(val==top.last().unwrap().1&&id<top.last().unwrap().0){
                let pos=top.partition_point(|&(_,ov)| ov>val||(ov==val&&true));
                // partition above is by value only for equal handling: recompute with id tiebreak
                let pos2=top.partition_point(|&(oid,ov)| ov>val||(ov==val&&oid<id));
                let _=pos; let pos=pos2;
                if pos<kk{ top.insert(pos,(id,val)); if top.len()>kk{top.pop();} }
            }
        }
        Ok((top.iter().map(|(i,_)| *i as i32).collect(), top.iter().map(|(_,v)| *v).collect()))
    };
    match run(){Ok((ids,vs))=>{unsafe{std::ptr::copy_nonoverlapping(ids.as_ptr(),out_ids,ids.len()); std::ptr::copy_nonoverlapping(vs.as_ptr(),out_vals,vs.len());} ids.len() as i32 },Err(e)=>{set_err(&e);-1}}
}
struct DepthModel{ v0:f32,v1:f32,s_w:f32,s_j:f32,s_j2:f32,s_y:f32,s_jy:f32,ema_v:[f32;8],seen_v:[f32;8],ema_toks:f32,ema_ms:f32,last_draft_ms:f32 }
fn depth_new(weight_bits:i32)->DepthModel{
    let init_draft=match weight_bits{4=>1.05,8=>1.25,_=>1.75};
    let (v0,v1,w,jm,jv)=(5.3f32,1.08f32,2.0f32,2.0f32,2.0f32);
    let s_j=w*jm; let s_j2=w*(jm*jm+jv); let s_y=w*(v0+v1*jm); let s_jy=v0*s_j+v1*s_j2;
    DepthModel{v0,v1,s_w:w,s_j,s_j2,s_y,s_jy,ema_v:[0.0;8],seen_v:[0.0;8],ema_toks:2.3,ema_ms:init_draft+v0+v1*1.8,last_draft_ms:init_draft}
}
impl DepthModel{
    fn verify_cost(&self,j:usize)->f32{
        let lin=self.v0+self.v1*(j as f32);
        if j<8&&self.seen_v[j]>0.0{ let a=self.seen_v[j]/(self.seen_v[j]+1.5); a*self.ema_v[j]+(1.0-a)*lin } else { lin }
    }
    fn observe(&mut self,verified:usize,accepted:usize,verify_ms:f32){
        if !verify_ms.is_finite()||verify_ms<=0.1||verify_ms>60.0{return;}
        let j=verified as f32; let lin=self.v0+self.v1*j;
        if verify_ms<=(lin*1.75).max(12.0){
            let d=0.92f32;
            self.s_w=self.s_w*d+1.0; self.s_j=self.s_j*d+j; self.s_j2=self.s_j2*d+j*j; self.s_y=self.s_y*d+verify_ms; self.s_jy=self.s_jy*d+j*verify_ms;
            let det=self.s_w*self.s_j2-self.s_j*self.s_j;
            if det>0.25{
                let v0=(self.s_j2*self.s_y-self.s_j*self.s_jy)/det; let v1=(self.s_w*self.s_jy-self.s_j*self.s_y)/det;
                if v0.is_finite()&&v1.is_finite(){ self.v0=v0.clamp(0.5,40.0); self.v1=v1.clamp(0.02,5.0); }
            }
            if verified<8{
                let prev=self.seen_v[verified]; let w_new=prev*0.85+1.0;
                self.ema_v[verified]=if prev==0.0{verify_ms}else{(self.ema_v[verified]*prev*0.85+verify_ms)/w_new};
                self.seen_v[verified]=w_new.min(12.0);
            }
            let toks=1.0+accepted as f32; let round_ms=self.last_draft_ms+verify_ms;
            self.ema_toks=0.88*self.ema_toks+0.12*toks; self.ema_ms=0.88*self.ema_ms+0.12*round_ms;
        }
    }
    fn rate(&self)->f32{ (self.ema_toks/self.ema_ms.max(0.5)).clamp(0.02,2.5) }
    fn choose(&self,probs:&[f32],min_drafts:usize,sharp:f32,draft_ms:f32)->usize{
        let rate=self.rate(); let min_step=0.25*self.v1;
        let mut best_j=min_drafts.min(probs.len()); let mut best_val=f32::NEG_INFINITY;
        let mut cum=1.0f32; let mut expected=1.0f32; let mut cur_v=0.0f32;
        for j in 0..=probs.len(){
            let base=self.verify_cost(j); cur_v=if j==0{base}else{base.max(cur_v+min_step)};
            if j>0{ cum*=probs[j-1].clamp(1e-6,1.0).powf(sharp); expected+=cum; }
            if j>=min_drafts{ let val=expected-rate*(draft_ms+cur_v); if val>best_val{best_val=val; best_j=j;} }
        }
        best_j
    }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_depth_new(weight_bits:i32)->*mut c_void{ Box::into_raw(Box::new(depth_new(weight_bits))) as *mut c_void }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_depth_delete(h:*mut c_void){ if !h.is_null(){unsafe{drop(Box::from_raw(h as *mut DepthModel));}} }
fn depth_mut<'a>(h:*mut c_void)->Result<&'a mut DepthModel,String>{ if h.is_null(){return Err("null DepthModel".into());} Ok(unsafe{&mut *(h as *mut DepthModel)}) }
fn depth_ref<'a>(h:*mut c_void)->Result<&'a DepthModel,String>{ if h.is_null(){return Err("null DepthModel".into());} Ok(unsafe{&*(h as *mut DepthModel)}) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_depth_observe(h:*mut c_void,verified:i32,accepted:i32,ms:f32){
    if let Ok(m)=depth_mut(h){ if verified>=0&&accepted>=0{ m.observe(verified as usize,accepted as usize,ms); } }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_depth_verify_cost(h:*mut c_void,j:i32)->f32{
    match depth_ref(h){Ok(m)=>if j>=0{m.verify_cost(j as usize)}else{f32::NAN},Err(_)=>f32::NAN}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_depth_rate(h:*mut c_void)->f32{ depth_ref(h).map(|m| m.rate()).unwrap_or(f32::NAN) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_depth_state(h:*mut c_void,out:*mut f32,cap:i32)->i32{
    match depth_ref(h){Ok(m)=>{
        let mut v=vec![m.v0,m.v1,m.ema_toks,m.ema_ms,m.last_draft_ms,m.s_w,m.s_j,m.s_j2,m.s_y,m.s_jy];
        v.extend_from_slice(&m.ema_v); v.extend_from_slice(&m.seen_v);
        write_f32(out,&v,cap)
    },Err(_)=>-1}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_choose_depth(h:*mut c_void,probs:*const f32,n:i32,min_drafts:i32,sharp:f32,draft_ms:f32)->i32{
    let run=||->Result<i32,String>{
        let p=f32_slice(probs,n)?; check_f32(&p)?;
        if min_drafts<0{return Err("invalid min_drafts".into());}
        Ok(depth_ref(h)?.choose(&p,min_drafts as usize,sharp,draft_ms) as i32)
    };
    match run(){Ok(v)=>v,Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_dflash2_observe_verification(sharp:f32,probs:*const f32,pn:i32,verified:i32,last_proposed:i32,accepted:i32)->f32{
    let run=||->Result<f32,String>{
        let p=f32_slice(probs,pn)?; check_f32(&p)?;
        let m=(verified.max(0) as usize).min(last_proposed.max(0) as usize).min(8).min(p.len());
        if m==0{return Ok(sharp);}
        let mut cum=1.0f32; let mut pred=0.0f32;
        for &pr in &p[..m]{ cum*=pr.clamp(1e-6,1.0).powf(sharp); pred+=cum; }
        let err=(pred-accepted as f32)/((m as f32)+1.0);
        Ok((sharp*(0.35*err).exp()).clamp(0.5,2.5))
    };
    match run(){Ok(v)=>v,Err(e)=>{set_err(&e);f32::NAN}}
}

// ---------- vision ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_fnv1a_64(p:*const u8,n:i32)->i64{
    let b=if n<=0{vec![]}else if p.is_null(){vec![]}else{unsafe{std::slice::from_raw_parts(p,n as usize)}.to_vec()};
    let mut h:u64=0xcbf29ce484222325;
    for &x in &b{ h^=x as u64; h=h.wrapping_mul(0x100000001b3); }
    h as i64
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_decode_base64(s:*const c_char,out:*mut u8,cap:i32)->i32{
    let run=||->Result<Vec<u8>,String>{
        let inp=rs(s); let mut o=Vec::with_capacity((inp.len()*3)/4); let mut buf=0u32; let mut bits=0u32;
        for b in inp.bytes(){
            let v=match b{ b'A'..=b'Z'=>(b-b'A') as u32, b'a'..=b'z'=>(b-b'a'+26) as u32, b'0'..=b'9'=>(b-b'0'+52) as u32, b'+'|b'-'=>62, b'/'|b'_'=>63, b'='|b' '|b'\n'|b'\r'|b'\t'=>continue, _=>return Err(format!("invalid base64 byte: 0x{b:02x}")) };
            buf=(buf<<6)|v; bits+=6;
            if bits>=8{ bits-=8; o.push(((buf>>bits)&0xff) as u8); }
        }
        if o.is_empty(){return Err("empty base64 image payload".into());}
        Ok(o)
    };
    match run(){Ok(xs)=>write_bytes(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_smart_resize(height:i32,width:i32,factor:i32,min_px:i32,max_px:i32,out:*mut i32,cap:i32)->i32{
    let run=||->Result<[i32;2],String>{
        if height<=0||width<=0||factor<=0{return Err("invalid image or factor dimensions".into());}
        let (height,width,factor)=(height as u32,width as u32,factor as u32);
        let hi=height.max(width) as f64; let lo=height.min(width) as f64;
        if hi/lo>200.0{return Err(format!("image aspect ratio {:.1} exceeds 200:1 limit",hi/lo));}
        let f=factor as f64; let hf=height as f64; let wf=width as f64;
        let mut hb=((hf/f).round().max(1.0) as usize)*(factor as usize);
        let mut wb=((wf/f).round().max(1.0) as usize)*(factor as usize);
        if hb*wb>max_px as usize{ let beta=((hf*wf)/(max_px as f64)).sqrt(); hb=((hf/beta/f).floor().max(1.0) as usize)*(factor as usize); wb=((wf/beta/f).floor().max(1.0) as usize)*(factor as usize); }
        else if hb*wb<min_px as usize{ let beta=((min_px as f64)/(hf*wf)).sqrt(); hb=((hf/f*beta).ceil().max(1.0) as usize)*(factor as usize); wb=((wf/f*beta).ceil().max(1.0) as usize)*(factor as usize); }
        Ok([hb as i32,wb as i32])
    };
    match run(){Ok(v)=>write_i32(out,&v,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_mrope_axis_bits(sec:*const i32,sn:i32,interleaved:i32,pairs:i32,out:*mut i64,cap:i32)->i32{
    let run=||->Result<Vec<i64>,String>{
        let s=i32_slice(sec,sn)?; if s.len()<3{return Err("mrope section needs 3".into());}
        let section=[s[0].max(0) as usize,s[1].max(0) as usize,s[2].max(0) as usize];
        let n=(pairs.max(0) as usize).min(64); let mut axes=[0u8;64];
        if interleaved!=0{
            for (dim,offset) in [(1u8,1usize),(2u8,2usize)]{ let end=(section[dim as usize]*3).min(n); let mut idx=offset; while idx<end{axes[idx]=dim; idx+=3;} }
        } else {
            let mut off=section[0].min(n);
            for dim in 1..=2u8{ let end=(off+section[dim as usize]).min(n); for slot in &mut axes[off..end]{*slot=dim;} off=end; }
        }
        let (mut lo,mut hi)=(0u64,0u64);
        for (i,&ax) in axes[..n].iter().enumerate(){ if i<32{lo|=(ax as u64)<<(2*i);}else{hi|=(ax as u64)<<(2*(i-32));} }
        Ok(vec![lo as i64,hi as i64])
    };
    match run(){Ok(xs)=>write_i64(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}

// ---------- ui (pure layout/math, no Style colors needed for core fns) ----------
fn visible_len_rust(s:&str)->usize{
    let mut len=0usize; let mut ch=s.chars().peekable();
    while let Some(c)=ch.next(){ if c=='\x1b'&&ch.peek()==Some(&'['){ ch.next(); for nc in ch.by_ref(){ if ('@'..='~').contains(&nc){break;} } } else {len+=1;} }
    len
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_visible_len(s:*const c_char)->i32{ visible_len_rust(&rs(s)) as i32 }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_truncate_ansi(s:*const c_char,max_cols:i32)->*const c_char{
    let inp=rs(s); let max_cols=max_cols.max(0) as usize;
    if visible_len_rust(&inp)<=max_cols{return cs(&inp);}
    if max_cols==0{return cs("");}
    let mut out=String::with_capacity(inp.len()); let mut vis=0usize; let mut has=false; let mut ch=inp.chars().peekable(); let limit=max_cols.saturating_sub(1);
    while let Some(c)=ch.next(){
        if c=='\x1b'&&ch.peek()==Some(&'['){ has=true; out.push(c); if let Some(b)=ch.next(){out.push(b);} for nc in ch.by_ref(){out.push(nc); if ('@'..='~').contains(&nc){break;}} }
        else { if vis>=limit{out.push('\u{2026}'); break;} out.push(c); vis+=1; }
    }
    if has{out.push_str("\x1b[0m");}
    cs(&out)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_fit_ansi(s:*const c_char,width:i32)->*const c_char{
    let inp=rs(s); let w=width.max(0) as usize;
    // reuse truncate via CStr roundtrip logic inline
    let t={ let p=nb_inferrax_ui_truncate_ansi(cs(&inp),width as i32); let v=rs(p); if !p.is_null(){unsafe{drop(CString::from_raw(p as *mut c_char));}} v };
    let vis=visible_len_rust(&t);
    let mut o=t; if vis<w{o.push_str(&" ".repeat(w-vis));}
    cs(&o)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_clock_hms(secs:i64)->*const c_char{
    let d=secs.rem_euclid(86400); cs(&format!("{:02}:{:02}:{:02}",d/3600,(d%3600)/60,d%60))
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_fmt_uptime(secs:i64)->*const c_char{
    let s=secs.max(0); cs(&format!("{:02}:{:02}:{:02}",s/3600,(s%3600)/60,s%60))
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_fmt_bytes(bytes:i64)->*const c_char{
    let b=bytes.max(0) as f64; let gib=b/(1024.0*1024.0*1024.0);
    if bytes<=0{cs("0 B")}else if gib>=1.0{cs(&format!("{gib:.2} GiB"))}else{cs(&format!("{:.1} MiB",b/(1024.0*1024.0)))}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_fmt_num(n:i64)->*const c_char{
    let s=n.to_string(); let bytes=s.as_bytes(); let mut out=String::with_capacity(s.len()+s.len()/3);
    for (i,&b) in bytes.iter().enumerate(){ if i>0&&(bytes.len()-i)%3==0{out.push(',');} out.push(b as char); }
    cs(&out)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_compute_tok_s(output_tokens:i32,elapsed_ms:f64,ttft_ms:f64,has_ttft:i32)->f64{
    if output_tokens<=0||elapsed_ms<=0.0{return 0.0;}
    let decode_ms=if has_ttft!=0&&output_tokens>1&&elapsed_ms>ttft_ms{elapsed_ms-ttft_ms}else{elapsed_ms};
    let n=if has_ttft!=0&&output_tokens>1{(output_tokens-1) as f64}else{output_tokens as f64};
    n/((decode_ms/1000.0).max(1e-6))
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_sparkline_levels(samples:*const f64,n:i32,max_cols:i32,out:*mut i32,cap:i32)->i32{
    let run=||->Result<Vec<i32>,String>{
        let v=f64_slice(samples,n)?; if max_cols<=0{return Ok(vec![]);}
        if v.is_empty(){return Ok(vec![-1;(max_cols as usize).min(16)]);}
        let slice=if v.len()>max_cols as usize{&v[v.len()-max_cols as usize..]}else{&v[..]};
        let max_v=slice.iter().copied().filter(|x| x.is_finite()).fold(0.0f64,f64::max).max(1e-6);
        let mut o=Vec::new();
        for &x in slice{ let norm=if x.is_finite()&&x>0.0{(x/max_v).clamp(0.0,1.0)}else{0.0}; o.push(((norm*7.0).round() as i32).min(7)); }
        Ok(o)
    };
    match run(){Ok(xs)=>write_i32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_ui_term_size(out:*mut i32,cap:i32)->i32{
    let cols=std::env::var("COLUMNS").ok().and_then(|s| s.parse::<usize>().ok()).filter(|&c| c>=40).unwrap_or(116);
    let rows=std::env::var("LINES").ok().and_then(|s| s.parse::<usize>().ok()).filter(|&r| r>=12).unwrap_or(34);
    write_i32(out,&[cols as i32,rows as i32],cap)
}

// ---------- server: memory defaults + stream overlap ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_total_memory_bytes()->i64{
    if let Ok(s)=std::fs::read_to_string("/proc/meminfo"){
        for line in s.lines(){ if let Some(rest)=line.strip_prefix("MemTotal:"){ let kb:i64=rest.split_whitespace().next().and_then(|x| x.parse().ok()).unwrap_or(0); return kb*1024; } }
    }
    0
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_default_expert_cache_bytes()->i64{
    let mem=nb_inferrax_total_memory_bytes();
    if mem>0{
        let gib=mem>>30;
        if gib>=60{return 24576<<20;} else if gib>=44{return 16384<<20;} else if gib>=30{return 8192<<20;}
        else { let capped=((mem as usize)/4)&!((256usize<<20)-1); return capped.clamp(2048<<20,6144<<20) as i64; }
    }
    8192<<20
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_suffix_prefix_overlap(hay:*const c_char,needle:*const c_char)->i32{
    let (h,n)=(rs(hay),rs(needle));
    let max=h.len().min(n.len().saturating_sub(1)); let mut best=0usize;
    for len in 1..=max{ let start=h.len()-len; if h.is_char_boundary(start)&&n.is_char_boundary(len)&&&h[start..]==&n[..len]{best=len;} }
    best as i32
}

// ---------- experts SLRU (probation/protected, touch/touch_scan semantics on ids+bytes) ----------
struct SlruEntry{ bytes:usize, segment:u8, delivered:bool }
struct Slru{ budget:usize, entries:HashMap<i64,SlruEntry>, q0:VecDeque<i64>, q1:VecDeque<i64>, hits:usize, misses:usize, evictions:usize }
impl Slru{
    fn new(budget:usize)->Self{ Self{budget,entries:HashMap::new(),q0:VecDeque::new(),q1:VecDeque::new(),hits:0,misses:0,evictions:0} }
    fn qbytes(&self,q:&VecDeque<i64>)->usize{ q.iter().map(|id| self.entries.get(id).map(|e| e.bytes).unwrap_or(0)).sum() }
    fn unlink(&mut self,id:i64){ let seg=self.entries.get(&id).map(|e| e.segment).unwrap_or(0); let q=if seg==1{&mut self.q1}else{&mut self.q0}; if let Some(p)=q.iter().position(|x| *x==id){q.remove(p);} }
    fn append(&mut self,id:i64){ let seg=self.entries.get(&id).map(|e| e.segment).unwrap_or(0); if seg==1{self.q1.push_back(id);}else{self.q0.push_back(id);} }
    fn insert(&mut self,id:i64,bytes:usize){
        if bytes==0||bytes>self.budget{ self.misses+=1; return; }
        if self.entries.contains_key(&id){return;}
        self.misses+=1;
        // evict probation head first, then protected head (upstream schedule loop)
        while self.qbytes(&self.q0)+self.qbytes(&self.q1)+bytes>self.budget{
            let victim=if !self.q0.is_empty(){self.q0.pop_front()}else{self.q1.pop_front()};
            match victim{ Some(v)=>{self.entries.remove(&v); self.evictions+=1;}, None=>break }
        }
        if self.qbytes(&self.q0)+self.qbytes(&self.q1)+bytes>self.budget{ return; }
        self.entries.insert(id,SlruEntry{bytes,segment:0,delivered:false});
        self.append(id);
    }
    fn touch(&mut self,id:i64){
        let Some(e)=self.entries.get(&id) else {return;};
        let (delivered,segment)=(e.delivered,e.segment);
        if delivered&&segment==1{ self.hits+=1; self.unlink(id); self.append(id); return; }
        self.unlink(id);
        let promote=self.entries.get(&id).map(|x| x.delivered).unwrap_or(false);
        if promote{ self.hits+=1; if let Some(x)=self.entries.get_mut(&id){x.segment=1;} }
        if let Some(x)=self.entries.get_mut(&id){x.delivered=true;}
        self.append(id);
        let target=self.budget-self.budget/4;
        while self.qbytes(&self.q1)>target&&self.q1.len()>1{
            if let Some(demoted)=self.q1.pop_front(){ if let Some(x)=self.entries.get_mut(&demoted){x.segment=0;} self.append(demoted); } else {break;}
        }
    }
    fn touch_scan(&mut self,id:i64){
        let Some(e)=self.entries.get(&id) else {return;};
        if e.delivered{self.hits+=1;}
        let (segment,bytes)=(e.segment,e.bytes);
        if segment==1{ if let Some(x)=self.entries.get_mut(&id){x.delivered=true;} self.unlink(id); self.append(id); return; }
        let target=self.budget-self.budget/4;
        self.unlink(id);
        let promote=(self.qbytes(&self.q1)+bytes<=target);
        if let Some(x)=self.entries.get_mut(&id){ x.delivered=true; if promote{x.segment=1;} }
        self.append(id);
    }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_new(budget:i64)->*mut c_void{ Box::into_raw(Box::new(Slru::new(budget.max(0) as usize))) as *mut c_void }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_delete(h:*mut c_void){ if !h.is_null(){unsafe{drop(Box::from_raw(h as *mut Slru));}} }
fn slru_mut<'a>(h:*mut c_void)->Result<&'a mut Slru,String>{ if h.is_null(){return Err("null Slru".into());} Ok(unsafe{&mut *(h as *mut Slru)}) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_insert(h:*mut c_void,id:i64,bytes:i64){ if let Ok(s)=slru_mut(h){ s.insert(id,bytes.max(0) as usize); } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_touch(h:*mut c_void,id:i64){ if let Ok(s)=slru_mut(h){ s.touch(id); } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_touch_scan(h:*mut c_void,id:i64){ if let Ok(s)=slru_mut(h){ s.touch_scan(id); } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_contains(h:*mut c_void,id:i64)->i32{ if h.is_null(){-1}else if unsafe{&*(h as *mut Slru)}.entries.contains_key(&id){1}else{0} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_slru_stats_json(h:*mut c_void)->*const c_char{
    if h.is_null(){return cs("{}");}
    let s=unsafe{&*(h as *mut Slru)};
    cs(&serde_json::json!({"hits":s.hits,"misses":s.misses,"evictions":s.evictions,"resident_bytes":s.qbytes(&s.q0)+s.qbytes(&s.q1),"probation_bytes":s.qbytes(&s.q0),"protected_bytes":s.qbytes(&s.q1),"entries":s.entries.len(),"max_resident_experts":512}).to_string())
}

// ---------- surgecore: group cdiv/kind, varint zigzag, deterministic page-key chain (SplitMix64-derived, documented divergence from RandomState) ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_cdiv(a:i64,b:i64)->i64{ if b==0{0}else{(a+b-1).div_euclid(b)} }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_kind_from_code(code:i32,window:i64)->i64{
    // returns packed: 0=full,1=sliding,2=chunked, -1 invalid; window echoed via second fn
    match code{0=>0,1=>1,2=>2,_=>-1}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_pages_per_shard(num_pages:i32,dp:i32,out:*mut i32,cap:i32)->i32{
    let dp=if dp==0{1}else{dp};
    if dp<=1||num_pages<=0||num_pages%dp!=0{ return write_i32(out,&[-1],cap); }
    write_i32(out,&[num_pages/dp],cap)
}
fn put_varint(out:&mut Vec<u8>,v:i64){ let mut z=((v<<1)^(v>>63)) as u64; loop{ let b=(z&0x7f) as u8; z>>=7; if z!=0{out.push(b|0x80);}else{out.push(b); break;} } }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_put_varint(v:i64,out:*mut u8,cap:i32)->i32{
    let mut buf=Vec::new(); put_varint(&mut buf,v); write_bytes(out,&buf,cap)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_varint_len(v:i64)->i32{ let mut buf=Vec::new(); put_varint(&mut buf,v); buf.len() as i32 }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_next_i64(bytes:*const u8,n:i32,pos:i32,out:*mut i64)->i32{
    // returns new pos or -1 on error; out[0]=value
    let run=||->Result<(i64,i32),String>{
        let b=if n<=0{vec![]}else if bytes.is_null(){return Err("null bytes".into());}else{unsafe{std::slice::from_raw_parts(bytes,n as usize)}.to_vec()};
        let mut p=pos.max(0) as usize; let mut z:u64=0; let mut shift=0u32;
        loop{
            let byte=*b.get(p).ok_or("truncated varint stream")?; p+=1;
            if shift>=64{return Err("varint too long".into());}
            z|=((byte&0x7f) as u64)<<shift;
            if byte&0x80==0{ let v=(z>>1) as i64 ^ -((z&1) as i64); return Ok((v,p as i32)); }
            shift+=7;
        }
    };
    match run(){Ok((v,np))=>{ if !out.is_null(){unsafe{*out=v;}} np },Err(e)=>{set_err(&e);-1}}
}
fn splitmix64(mut x:u64)->u64{ x=x.wrapping_add(0x9e3779b97f4a7c15); let mut z=x; z=(z^(z>>30)).wrapping_mul(0xbf58476d1ce4e5b9); z=(z^(z>>27)).wrapping_mul(0x94d049bb133111eb); z^(z>>31) }
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_page_key(parent_lo:i64,parent_hi:i64,tokens:*const i32,tn:i32,extra_lo:i64,extra_hi:i64,out:*mut i64,cap:i32)->i32{
    let run=||->Result<Vec<i64>,String>{
        let t=i32_slice(tokens,tn)?;
        let mut lo=splitmix64((parent_lo as u64)^0xa24baed4963ee407);
        let mut hi=splitmix64((parent_hi as u64)^0x9fb21c651e98df25);
        lo=splitmix64(lo^(extra_lo as u64)); hi=splitmix64(hi^(extra_hi as u64));
        lo=splitmix64(lo^(t.len() as u64)); hi=splitmix64(hi^(t.len() as u64).wrapping_mul(0x9e3779b97f4a7c15));
        for &tok in &t{ lo=splitmix64(lo^(tok as u32 as u64)); hi=splitmix64(hi^(tok as i64 as u64)); }
        if lo==0&&hi==0{lo=1;}
        Ok(vec![lo as i64,hi as i64])
    };
    match run(){Ok(v)=>write_i64(out,&v,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_surgecore_chain(tokens:*const i32,tn:i32,page_size:i32,extra_lo:i64,extra_hi:i64,out:*mut i64,cap:i32)->i32{
    let run=||->Result<Vec<i64>,String>{
        let t=i32_slice(tokens,tn)?; if page_size<=0{return Ok(vec![]);}
        let ps=page_size as usize; let mut o=Vec::new(); let (mut plo,mut phi)=(0i64,0i64);
        for page in t.chunks_exact(ps){
            let mut lo=splitmix64((plo as u64)^0xa24baed4963ee407);
            let mut hi=splitmix64((phi as u64)^0x9fb21c651e98df25);
            lo=splitmix64(lo^(extra_lo as u64)); hi=splitmix64(hi^(extra_hi as u64));
            lo=splitmix64(lo^(page.len() as u64)); hi=splitmix64(hi^(page.len() as u64).wrapping_mul(0x9e3779b97f4a7c15));
            for &tok in page{ lo=splitmix64(lo^(tok as u32 as u64)); hi=splitmix64(hi^(tok as i64 as u64)); }
            if lo==0&&hi==0{lo=1;}
            o.push(lo as i64); o.push(hi as i64); plo=lo as i64; phi=hi as i64;
        }
        Ok(o)
    };
    match run(){Ok(v)=>write_i64(out,&v,cap),Err(e)=>{set_err(&e);-1}}
}

// ---------- constants ----------
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_max_slots()->i32{8192}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_outer_max()->i32{24576}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_batch_tokens()->i32{16}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_prefill_outer_max()->i32{4608}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_m5_prefill_max_slots()->i32{8192}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen4_batch_tokens()->i32{8}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen4_batch_rows()->i32{16}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_max_routed_rows()->i32{16}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_max_resident_experts()->i32{512}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_max_image_file_bytes()->i64{32<<20}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_default_max_pixels_cap()->i32{4194304}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_record_version()->i32{5}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_record_min_version()->i32{4}

// ---------- submodule transpilation round: linear/qwen/qwen4/scheduler ----------
fn i64_slice(p:*const i64,n:i32)->Result<Vec<i64>,String>{
    if n<0{return Err("negative length".into());} if n==0{return Ok(vec![]);}
    if p.is_null(){return Err("null i64 pointer".into());}
    Ok(unsafe{std::slice::from_raw_parts(p,n as usize)}.to_vec())
}
fn silu_f(x:f32)->f32{ x*sigmoid_f(x) }
fn prod_checked(a:usize,b:usize)->Result<usize,String>{ a.checked_mul(b).ok_or_else(||"tensor dimensions overflow".to_string()) }
fn width_err(name:&str,x:&[f32],n:usize)->Result<(),String>{
    if x.len()!=n||n==0{ return Err(format!("{name}: expected {n} elements, got {}",x.len())); } Ok(())
}

// linear.rs Layout::checked. format: 0=F32(4B) 1=F16(2B) 2=BF16(2B). affine_bits=0 => no affine.
// out_i64[8]=cols,bits,group,format,weight_stride,param_stride,lane_tile(0),quant_fmt(0); out_f32[2]=silu_scale(0),tensor_scale(1)
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_layout_checked(cols:i64,rows:i64,format:i32,bytes:i64,affine_bits:i64,affine_group:i64,scales_len:i64,biases_len:i64,out_i64:*mut i64,out_f32:*mut f32)->i32{
    let run=||->Result<(Vec<i64>,Vec<f32>),String>{
        if cols<=0||rows<=0||cols>(u32::MAX as i64){ return Err(format!("invalid linear shape [{rows}, {cols}]")); }
        let size:usize=match format{0=>4,1=>2,2=>2,_=>return Err(format!("unsupported linear float dtype format {format}"))};
        let (cols_u,rows_u)=(cols as usize,rows as usize);
        let (bits,group,weight_stride,param_stride):(usize,usize,usize,usize)=
        if affine_bits!=0{
            if !matches!(affine_bits,2|3|4|5|6|8){ return Err("expected U32 affine weights with 2, 3, 4, 5, 6 or 8 bits".into()); }
            let row_bits=prod_checked(cols_u,affine_bits as usize)?;
            if row_bits%32!=0||affine_group<=0||cols_u%(affine_group as usize)!=0{ return Err("affine rows must contain complete U32 words and groups".into()); }
            let stride=cols_u/(affine_group as usize)*size;
            if rows_u.checked_mul(stride)!=Some(scales_len as usize)||scales_len!=biases_len{ return Err("affine scale or bias length does not match the groups".into()); }
            (affine_bits as usize,affine_group as usize,row_bits/8,stride)
        } else { (0,0,prod_checked(cols_u,size)?,0) };
        if rows_u.checked_mul(weight_stride)!=Some(bytes as usize){ return Err(format!("weight length does not match [{rows}, {cols}]")); }
        Ok((vec![cols,bits as i64,group as i64,format as i64,weight_stride as i64,param_stride as i64,0,0],vec![0.0f32,1.0f32]))
    };
    match run(){
        Ok((iv,fv))=>{
            if out_i64.is_null()||out_f32.is_null(){ set_err("null layout output"); return -1; }
            unsafe{ std::ptr::copy_nonoverlapping(iv.as_ptr(),out_i64,iv.len()); std::ptr::copy_nonoverlapping(fv.as_ptr(),out_f32,fv.len()); }
            0
        },Err(e)=>{set_err(&e);-1}}
}

// linear/attention.rs State::new_with_qsa validation (shape+qsa+expected weights length/finiteness). Returns 0 ok.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_state_validate(
    nk:i32,heads:i32,dk:i32,dv:i32,conv:i32,gate:i32,rotary:i32,pos:i32,eps:f32,theta:f32,
    qsa_heads:i32,qsa_dim:i32,qsa_ratio:i32,qsa_topk:i32,
    weights:*const f32,wn:i32)->i32{
    let run=||->Result<(),String>{
        let w=f32_slice(weights,wn)?;
        if !(1..=64).contains(&heads)||nk==0||(nk!=0&&heads%nk!=0)||!(1..=256).contains(&dk)||!(1..=256).contains(&dv)
            ||conv<0||conv>8||(if conv==0{gate>2}else{gate>1})||rotary>dk||rotary%2!=0
            ||(conv==0&&dk!=dv)||pos!=0||!eps.is_finite()||eps<=0.0||!theta.is_finite()||theta<=0.0{
            return Err("invalid resident attention shape".into());
        }
        if qsa_topk>0{
            if conv!=0||qsa_heads==0||qsa_heads>16||qsa_dim==0||qsa_dim>256||qsa_ratio==0||qsa_topk>2048||rotary>qsa_dim{
                return Err("invalid resident QSA shape".into());
            }
        }
        let qsa_norms=if conv==0&&qsa_topk>0{2*qsa_dim}else{0};
        let expected:usize=if conv==0{ (2*dk+qsa_norms) as usize } else {
            ((2*(nk as usize)*(dk as usize)+(heads as usize)*(dv as usize))*(conv as usize)+2*(heads as usize)+(dv as usize))
        };
        if w.len()!=expected||!w.iter().all(|v|v.is_finite()){ return Err("invalid resident attention weights".into()); }
        Ok(())
    };
    match run(){Ok(())=>0,Err(e)=>{set_err(&e);-1}}
}

// linear/swiglu.rs CPU oracle: out[dh] = down * (silu(gate.x) * (up.x)); matrices row-major flat.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_swiglu_cpu(
    gate:*const f32,width:i32,hidden:i32,up:*const f32,down:*const f32,out_rows:i32,
    x:*const f32,xn:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<Vec<f32>,String>{
        let (w,h,o)=(width as usize,hidden as usize,out_rows as usize);
        if width<=0||hidden<=0||out_rows<=0||hidden>4_194_304||out_rows>4_194_304{ return Err("invalid SwiGLU dimensions".into()); }
        let gv=f32_slice(gate,prod_checked(w,h)? as i32)?; let uv=f32_slice(up,prod_checked(w,h)? as i32)?;
        let dv=f32_slice(down,prod_checked(h,o)? as i32)?; let xv=f32_slice(x,xn)?;
        if xv.len()!=w{ return Err("invalid SwiGLU input".into()); }
        check_f32(&xv)?; check_f32(&gv)?; check_f32(&uv)?; check_f32(&dv)?;
        let mut hid=vec![0.0f32;h];
        for i in 0..h{
            let g: f32=gv[i*w..(i+1)*w].iter().zip(xv.iter()).map(|(a,b)|a*b).sum();
            let u: f32=uv[i*w..(i+1)*w].iter().zip(xv.iter()).map(|(a,b)|a*b).sum();
            hid[i]=silu_f(g)*u;
        }
        let mut res=vec![0.0f32;o];
        for i in 0..o{ res[i]=dv[i*h..(i+1)*h].iter().zip(hid.iter()).map(|(a,b)|a*b).sum(); }
        Ok(res)
    };
    match run(){Ok(xs)=>write_f32(out,&xs,cap),Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_swiglu_validate(total:i64)->i32{
    if total>16_777_216 { set_err("oversized SwiGLU output"); -1 } else { 0 }
}

// linear/attention/prefix.rs: per-token log stride = 3*nk*dk + heads*(2*dv+1); bytes = span*stride*4.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_delta_log_bytes(nk:i64,dk:i64,heads:i64,dv:i64,span:i64)->i64{
    if !(1..=16).contains(&span){ set_err("invalid Delta verification span"); return -1; }
    let stride=3*nk*dk+heads*(2*dv+1);
    match span.checked_mul(stride).and_then(|v|v.checked_mul(4)){ Some(b)=>b,None=>{set_err("Delta log size overflow");-1} }
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_delta_record_fits(budget:i64,used:i64,nk:i64,dk:i64,heads:i64,dv:i64,span:i64)->i32{
    let b=nb_inferrax_delta_log_bytes(nk,dk,heads,dv,span);
    if b<0{return -1;}
    if b>budget-used {0} else {1}
}

// qwen.rs convolve: x mutated (out), history out = (history ++ x) drained first channels.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_convolve(x:*const f32,xn:i32,w:*const f32,wn:i32,kernel:i32,hist:*const f32,hn:i32,hist_out:*mut f32,hist_cap:i32,out:*mut f32,cap:i32)->i32{
    let run=||->Result<(Vec<f32>,Vec<f32>),String>{
        let mut xv=f32_slice(x,xn)?; let wv=f32_slice(w,wn)?; let mut hv=f32_slice(hist,hn)?;
        if kernel<=0{ return Err("invalid convolution kernel".into()); }
        width_err("conv1d.weight",&wv,prod_checked(xv.len(),kernel as usize)?)?;
        let keep=wv.len()-xv.len();
        if hv.is_empty(){ hv.resize(keep,0.0); }
        if hv.len()!=keep{ return Err("invalid convolution state".into()); }
        hv.extend_from_slice(&xv);
        let channels=xv.len();
        for (i,weights) in wv.chunks_exact(kernel as usize).enumerate(){
            let sum: f32=weights.iter().enumerate().map(|(t,&weight)| hv[t*channels+i]*weight).sum();
            xv[i]=silu_f(sum);
        }
        hv.drain(..channels);
        Ok((xv,hv))
    };
    match run(){
        Ok((xv,hv))=>{
            let a=write_f32(out,&xv,cap); if a<0{ set_err("convolution output capacity"); return -1; }
            let b=write_f32(hist_out,&hv,hist_cap); if b<0{ set_err("convolution history capacity"); return -1; }
            b
        },Err(e)=>{set_err(&e);-1}}
}
// qwen.rs delta_step in place: memory[m], q,k,v mutated (v := row.q after update).
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_delta_step(memory:*mut f32,mn:i32,q:*const f32,qn:i32,k:*const f32,kn:i32,v:*mut f32,vn:i32,decay:f32,beta:f32)->i32{
    let run=||->Result<(),String>{
        let qv=f32_slice(q,qn)?; let kv=f32_slice(k,kn)?;
        if memory.is_null()||v.is_null(){ return Err("null delta state".into()); }
        if qv.len()!=kv.len()||qv.is_empty()||(mn as usize)!=qv.len()*(vn as usize){ return Err("invalid delta step dimensions".into()); }
        let mem=unsafe{std::slice::from_raw_parts_mut(memory,mn as usize)};
        let vv=unsafe{std::slice::from_raw_parts_mut(v,vn as usize)};
        for (row,value) in mem.chunks_exact_mut(kv.len()).zip(vv.iter_mut()){
            let correction=(*value-decay*dot_f(row,&kv))*beta;
            for (s,&key) in row.iter_mut().zip(kv.iter()){ *s=decay**s+key*correction; }
            *value=dot_f(row,&qv);
        }
        Ok(())
    };
    match run(){Ok(())=>0,Err(e)=>{set_err(&e);-1}}
}
// qwen.rs rotate (RoPE) in place.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_rotate(x:*mut f32,xn:i32,rotary:i32,theta:f32,pos:i32)->i32{
    if x.is_null()||rotary<0||(rotary as usize)>(xn as usize){ set_err("invalid rotary dimensions"); return -1; }
    let v=unsafe{std::slice::from_raw_parts_mut(x,xn as usize)};
    let half=(rotary as usize)/2;
    for i in 0..half{
        let angle=(pos as f32)*theta.powf(-(i as f32)/(half as f32));
        let (s,c)=angle.sin_cos();
        let (a,b)=(v[i],v[half+i]);
        v[i]=a*c-b*s; v[half+i]=b*c+a*s;
    }
    0
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_softmax_inplace(x:*mut f32,xn:i32)->i32{
    if x.is_null()||xn<=0{ set_err("empty softmax"); return -1; }
    let v=unsafe{std::slice::from_raw_parts_mut(x,xn as usize)};
    match softmax_inplace(v){Ok(())=>0,Err(e)=>{set_err(&e);-1}}
}
// qwen.rs DeltaDims::split_next.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_split_next(packed:*const f32,pn:i32,ba:*const f32,bn:i32,nk:i64,nv:i64,dk:i64,dv:i64,qkv_out:*mut f32,z_out:*mut f32,b_out:*mut f32,a_out:*mut f32)->i32{
    let run=||->Result<(Vec<f32>,Vec<f32>,Vec<f32>,Vec<f32>),String>{
        let pv=f32_slice(packed,pn)?; let bv=f32_slice(ba,bn)?;
        let (nk,nv,dk,dv)=(nk as usize,nv as usize,dk as usize,dv as usize);
        if nk==0||nv%nk!=0{ return Err("linear value head count must be a multiple of key head count".into()); }
        width_err("in_proj_qkvz",&pv,2*(nk*dk+nv*dv))?; width_err("in_proj_ba",&bv,2*nv)?;
        let group=nv/nk; let vg=group*dv;
        let mut qkv=vec![0.0f32;2*nk*dk+nv*dv]; let mut z=Vec::with_capacity(nv*dv);
        let mut b=Vec::with_capacity(nv); let mut a=Vec::with_capacity(nv);
        for (i,h) in pv.chunks_exact(2*(dk+vg)).enumerate(){
            let k=(nk+i)*dk; let v=2*nk*dk+i*vg;
            qkv[i*dk..(i+1)*dk].copy_from_slice(&h[..dk]);
            qkv[k..k+dk].copy_from_slice(&h[dk..2*dk]);
            qkv[v..v+vg].copy_from_slice(&h[2*dk..2*dk+vg]);
            z.extend_from_slice(&h[2*dk+vg..]);
        }
        for h in bv.chunks_exact(2*group){ b.extend_from_slice(&h[..group]); a.extend_from_slice(&h[group..]); }
        Ok((qkv,z,b,a))
    };
    match run(){
        Ok((qkv,z,b,a))=>{
            if write_f32(qkv_out,&qkv,qkv.len() as i32)<0||write_f32(z_out,&z,z.len() as i32)<0||write_f32(b_out,&b,b.len() as i32)<0||write_f32(a_out,&a,a.len() as i32)<0{ set_err("split_next output capacity"); return -1; }
            0
        },Err(e)=>{set_err(&e);-1}}
}
// qwen.rs is_linear: layer_types null -> i % interval != interval-1 (interval default 4); else string match. typ="" when null.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_is_linear(has_types:i32,typ:*const c_char,has_typ:i32,index:i64,interval:i64)->i32{
    if has_types!=0{
        if has_typ==0{ set_err(&format!("invalid attention type for layer {index}")); return -1; }
        return match rs(typ).as_str(){ "linear_attention"=>1,"full_attention"|"indexed_attention"=>0,
            other=>{ set_err(&format!("invalid attention type for layer {index}: {other}")); -1 } };
    }
    let iv=if interval<=0{4}else{interval};
    if index%iv!=iv-1 {1} else {0}
}
// qwen/resident.rs span bound: ((32<<20)-bytes)/per_token min 8 (per_token>0 guard).
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_resident_span(bytes:i64,per_token:i64)->i64{
    if per_token<=0{ set_err("invalid resident per-token bytes"); return -1; }
    let room=(32<<20)-bytes;
    if room<=0{return 0;}
    ((room/per_token).min(8)).max(0)
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_qwen_resident_linear_eligible(model_type:*const c_char,indexer_budget:i64,nv:i64,dk:i64,dv:i64,kernel:i64,has_qkvz:i32)->i32{
    if rs(model_type)!="qwen4_moe_text"||indexer_budget<0||indexer_budget>2048{return 0;}
    if nv>64||dk>256||dv>256||kernel>8||has_qkvz!=0{return 0;}
    1
}
// qwen/mlp.rs next_routes. ids/weights flattened rows; row_lens; cursors mutated in/out; out int quads [expert,row,cursor,weightBits].
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_mlp_next_routes(ids:*const i32,n:i32,weights:*const f32,row_lens:*const i32,nrows:i32,cursors:*mut i32,out:*mut i32,cap:i32)->i32{
    let run=||->Result<Vec<i32>,String>{
        let idv=i32_slice(ids,n)?; let wv=f32_slice(weights,n)?; let lens=i32_slice(row_lens,nrows)?;
        if cursors.is_null()||out.is_null(){ return Err("null next_routes state".into()); }
        let curs=unsafe{std::slice::from_raw_parts_mut(cursors,nrows as usize)};
        let mut rows:Vec<Vec<(i32,f32)>>=Vec::new(); let mut off=0usize;
        for (r,&len) in lens.iter().enumerate(){
            let len=len as usize;
            if off+len>idv.len(){ return Err("invalid route row length".into()); }
            rows.push((0..len).map(|j|(idv[off+j],wv[off+j])).collect());
            off+=len; let _=r;
        }
        let mut sel:Vec<i32>=Vec::with_capacity(16);
        'rows: for (top,&cursor) in rows.iter().zip(curs.iter()){
            for &(id,_) in &top[(cursor as usize)..]{
                if !sel.contains(&id){ if sel.len()==16{break 'rows;} sel.push(id); }
            }
        }
        let mut flat:Vec<i32>=Vec::new();
        for (row,(top,cursor)) in rows.iter().zip(curs.iter_mut()).enumerate(){
            while let Some(&(id,p))=top.get(*cursor as usize){
                if !sel.contains(&id){break;}
                flat.extend_from_slice(&[id,row as i32,*cursor,p.to_bits() as i32]);
                *cursor+=1;
            }
        }
        if cap<(flat.len() as i32){ return Err("next_routes output capacity".into()); }
        unsafe{ std::ptr::copy_nonoverlapping(flat.as_ptr(),out,flat.len()); }
        Ok(flat)
    };
    match run(){Ok(f)=>((f.len()/4) as i32),Err(e)=>{set_err(&e);-1}}
}
// qwen/mlp.rs complete_triples over flattened 0/1 planes [n*3]; incomplete triples zeroed. Returns complete count.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_mlp_complete_triples(planes:*mut i32,n:i32)->i32{
    if planes.is_null()||n<0||n%3!=0{ set_err("invalid triples length"); return -1; }
    let v=unsafe{std::slice::from_raw_parts_mut(planes,n as usize)};
    let mut complete=0;
    for triple in v.chunks_exact_mut(3){
        if triple.iter().all(|&x|x!=0){ complete+=1; } else { triple.fill(0); }
    }
    complete
}
// qwen4/math.rs ShortConv window bookkeeping helpers are in Java struct logic; finish_window arithmetic here:
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_shortconv_finish_window(history_len:i64,rejected:i64,kernel:i64,dilation:i64)->i64{
    let drop=rejected.min(history_len).max(0);
    let after=history_len-drop;
    let keep=(kernel-1)*dilation;
    let _=keep;
    after.min((kernel-1)*dilation).max(0)
    // note: Java applies drain-front then truncate; length result = min(after, keep) when after>keep else after (truncate only shrinks)
}
// linear/prefill.rs + qwen4/prefill.rs wave assignment.
// buckets flattened [(tok,rank,wt)] with offsets[expert+1]. out_counts[3]=waves,sorted,tiles.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_assign_slots(
    toks:*const i32,ranks:*const i32,wts:*const f32,n:i32,offsets:*const i32,off_n:i32,top_k:i32,total_tokens:i32,
    tok_slots:*mut i32,sorted_tok:*mut i32,sorted_wt:*mut f32,tiles_out:*mut i32,tiles_cap:i32,wave_counts_out:*mut i32,wave_cap:i32,out_counts:*mut i64)->i32{
    let run=||->Result<(Vec<i32>,Vec<i32>,Vec<i32>,Vec<f32>,Vec<i32>,Vec<i64>),String>{
        let tv=i32_slice(toks,n)?; let rv=i32_slice(ranks,n)?; let wv=f32_slice(wts,n)?; let off=i32_slice(offsets,off_n)?;
        if top_k<=0||total_tokens<0||off.len()<1{ return Err("invalid prefill slot assignment".into()); }
        let experts=(off.len()-1) as i32;
        let mut slots=vec![-1i32;(total_tokens as usize)*(top_k as usize)];
        let mut waves_tiles:Vec<i32>=Vec::new(); let mut waves_tok:Vec<i32>=Vec::new(); let mut waves_wt:Vec<f32>=Vec::new();
        let mut wave_counts:Vec<i32>=Vec::new();
        let mut cur_tiles:Vec<i32>=Vec::new(); let mut cur_tok:Vec<i32>=Vec::new(); let mut cur_wt:Vec<f32>=Vec::new();
        let mut global_base: i32=0;
        let flush=|tiles:&mut Vec<i32>,tok:&mut Vec<i32>,wt:&mut Vec<f32>,all_t:&mut Vec<i32>,all_tok:&mut Vec<i32>,all_wt:&mut Vec<f32>,counts:&mut Vec<i32>|{
            if !tiles.is_empty(){ counts.push(tok.len() as i32); all_t.extend_from_slice(tiles); all_tok.extend_from_slice(tok); all_wt.extend_from_slice(wt); tiles.clear(); tok.clear(); wt.clear(); }
        };
        for eid in 0..experts{
            let start=off[eid as usize] as usize; let end=off[(eid+1) as usize] as usize;
            if start>end||end>tv.len(){ return Err("invalid expert bucket range".into()); }
            let items=&tv[start..end];
            for chunk in items.chunks(64){
                if cur_tok.len()+chunk.len()>8192{
                    global_base+=cur_tok.len() as i32;
                    flush(&mut cur_tiles,&mut cur_tok,&mut cur_wt,&mut waves_tiles,&mut waves_tok,&mut waves_wt,&mut wave_counts);
                }
                let slot_start=cur_tok.len() as i32;
                let cstart=start+ (chunk.as_ptr() as usize - items.as_ptr() as usize)/4;
                for (j,&tok) in chunk.iter().enumerate(){
                    let idx=cstart+j;
                    let rank=rv[idx];
                    let sl=cur_tok.len() as i32;
                    cur_tok.push(tok); cur_wt.push(wv[idx]);
                    let cell=(tok as usize)*(top_k as usize)+(rank as usize);
                    if cell>=slots.len(){ return Err("invalid routed token slot".into()); }
                    slots[cell]=global_base+sl;
                }
                cur_tiles.extend_from_slice(&[eid,slot_start,chunk.len() as i32,0]);
            }
        }
        flush(&mut cur_tiles,&mut cur_tok,&mut cur_wt,&mut waves_tiles,&mut waves_tok,&mut waves_wt,&mut wave_counts);
        let counts=vec![wave_counts.len() as i64,waves_tok.len() as i64,(waves_tiles.len()/4) as i64];
        Ok((slots,waves_tiles,waves_tok,waves_wt,wave_counts,counts))
    };
    match run(){
        Ok((slots,tiles,stok,swt,wc,counts))=>{
            let need_tok=(total_tokens*top_k) as usize;
            if tok_slots.is_null()||sorted_tok.is_null()||sorted_wt.is_null()||tiles_out.is_null()||wave_counts_out.is_null()||out_counts.is_null(){ set_err("null prefill slot output"); return -1; }
            if (tiles.len() as i32)>tiles_cap||(wc.len() as i32)>wave_cap{ set_err("prefill slot capacity"); return -1; }
            unsafe{
                std::ptr::copy_nonoverlapping(slots.as_ptr(),tok_slots,need_tok.min(slots.len()));
                if need_tok>slots.len(){ /* slots vec already full size when total>=0 */ }
                if !stok.is_empty(){ std::ptr::copy_nonoverlapping(stok.as_ptr(),sorted_tok,stok.len()); std::ptr::copy_nonoverlapping(swt.as_ptr(),sorted_wt,swt.len()); }
                if !tiles.is_empty(){ std::ptr::copy_nonoverlapping(tiles.as_ptr(),tiles_out,tiles.len()); }
                if !wc.is_empty(){ std::ptr::copy_nonoverlapping(wc.as_ptr(),wave_counts_out,wc.len()); }
                std::ptr::copy_nonoverlapping(counts.as_ptr(),out_counts,counts.len());
            }
            // sorted tok/wt are i32/f32 separate buffers: Java passes int[] for tok via sorted_tok typed i32* in JNI (see header)
            0
        },Err(e)=>{set_err(&e);-1}}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_group_plan(width:i32,hidden:i32,flags:i32,cache_budget:i64,unique:i64,experts:i64,out:*mut i64)->i32{
    if out.is_null()||width<=0||hidden<=0||experts<=0{ set_err("invalid prefill group plan"); return -1; }
    let (w,h)=(width as i64,hidden as i64);
    let gu=if flags&1!=0{ w*h/8*5 } else { w*h/16*9 };
    let dn=if flags&4!=0{ w*h/16*11 } else { gu };
    let bpe=2*gu+dn;
    let max_per=if bpe>0{ ((cache_budget/4)/bpe).clamp(1,experts) } else { experts };
    let groups=if max_per>0{ ((unique+max_per-1)/max_per).max(1) } else {1};
    let v=[gu,dn,bpe,max_per,groups];
    unsafe{ std::ptr::copy_nonoverlapping(v.as_ptr(),out,v.len()); }
    0
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_outer_slabs(total:i64,out:*mut i64,cap:i32)->i32{
    if total<0||out.is_null(){ set_err("invalid prefill slab total"); return -1; }
    let mut v:Vec<i64>=Vec::new(); let mut rem=total;
    while rem>0{ let p=rem.min(24576); v.push(p); rem-=p; }
    if (v.len() as i32)>cap{ set_err("prefill slab capacity"); return -1; }
    if !v.is_empty(){ unsafe{ std::ptr::copy_nonoverlapping(v.as_ptr(),out,v.len()); } }
    v.len() as i32
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_capture_window(token_count:i64,cap_k:i64)->i64{
    if cap_k>0{ token_count.min(2048) } else {0}
}
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_prefill_capture_slot(cap_ids:*const i32,n:i32,layer:i32)->i32{
    let v=match i32_slice(cap_ids,n){Ok(v)=>v,Err(e)=>{set_err(&e);return -1;}};
    for (i,&id) in v.iter().enumerate(){ if id+1==layer{ return i as i32; } }
    -1
}
// scheduler.rs multimodal_lcp. keys flattened [start,nTokens,hash]*.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_multimodal_lcp(
    ta:*const i32,na:i32,tb:*const i32,nb:i32,ka:*const i64,nka:i32,kb:*const i64,nkb:i32)->i32{
    let run=||->Result<i32,String>{
        let av=i32_slice(ta,na)?; let bv=i32_slice(tb,nb)?;
        let kav=i64_slice(ka,nka)?; let kbv=i64_slice(kb,nkb)?;
        if nka%3!=0||nkb%3!=0{ return Err("invalid image span keys".into()); }
        let mut lcp=av.iter().zip(bv.iter()).take_while(|(a,b)|a==b).count() as i64;
        let a_keys:Vec<&[i64]>=kav.chunks_exact(3).filter(|k|k[0]<lcp).collect();
        let b_keys:Vec<&[i64]>=kbv.chunks_exact(3).filter(|k|k[0]<lcp).collect();
        if a_keys.is_empty()&&b_keys.is_empty(){ return Ok(lcp as i32); }
        let mut ia=a_keys.into_iter(); let mut ib=b_keys.into_iter();
        loop{
            match (ia.next(),ib.next()){
                (Some(a),Some(b))=>{
                    if a!=b{ lcp=lcp.min(a[0].min(b[0])); break; }
                    if a[0]+a[1]>lcp{ lcp=a[0]; break; }
                }
                (Some(a),None)=>{ lcp=lcp.min(a[0]); break; }
                (None,Some(b))=>{ lcp=lcp.min(b[0]); break; }
                (None,None)=>break,
            }
        }
        Ok(lcp as i32)
    };
    match run(){Ok(v)=>v,Err(e)=>{set_err(&e);-1}}
}
// scheduler.rs trim_entry_snapshots on sorted unique positions.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_trim_snapshots(pos:*const i64,n:i32,max_keep:i64,out:*mut i64,cap:i32)->i32{
    let run=||->Result<Vec<i64>,String>{
        let mut v=i64_slice(pos,n)?;
        if max_keep<=0{ return Ok(vec![]); }
        if (v.len() as i64)<=max_keep{ return Ok(v); }
        if max_keep==1{ let last=*v.last().unwrap(); return Ok(vec![last]); }
        let first=v.remove(0);
        let keep_tail=(max_keep-1) as usize;
        let drop_n=v.len().saturating_sub(keep_tail);
        v.drain(..drop_n);
        v.insert(0,first);
        Ok(v)
    };
    match run(){
        Ok(v)=>{
            if (v.len() as i32)>cap||(out.is_null()){ set_err("trim snapshots capacity"); return -1; }
            if !v.is_empty(){ unsafe{ std::ptr::copy_nonoverlapping(v.as_ptr(),out,v.len()); } }
            v.len() as i32
        },Err(e)=>{set_err(&e);-1}}
}
// scheduler.rs select_prefill_checkpoints (faithful port).
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_select_checkpoints(raw:*const i64,n:i32,cached_len:i64,prompt_len:i64,out:*mut i64,cap:i32)->i32{
    let run=||->Result<Vec<i64>,String>{
        let rv=i64_slice(raw,n)?;
        if prompt_len<=cached_len+2{ return Ok(vec![]); }
        let min_gap=if prompt_len-cached_len>=1024{256}else{1};
        let mut semantic:Vec<i64>=rv.into_iter().filter(|&cp|cp>cached_len&&cp<prompt_len).collect();
        semantic.sort_unstable(); semantic.dedup();
        let first_semantic=semantic.first().copied();
        let last_semantic=semantic.last().copied().filter(|&cp|prompt_len-cp>=4);
        let mut cands=semantic;
        let periodic_start=first_semantic.unwrap_or(cached_len);
        if prompt_len-periodic_start>=8192{
            let mut pp=((periodic_start/4096)+1)*4096;
            while pp+1024<prompt_len{
                if !cands.iter().any(|&c|(c-pp).abs()<1024){ cands.push(pp); }
                pp+=4096;
            }
        }
        cands.sort_unstable(); cands.dedup();
        if cands.is_empty(){ return Ok(cands); }
        let mut spaced:Vec<i64>=Vec::new();
        for cp in cands{
            let is_anchor=Some(cp)==first_semantic||Some(cp)==last_semantic;
            if !is_anchor&&prompt_len-cached_len>=1024{
                if cp-cached_len<min_gap||prompt_len-cp<min_gap{ continue; }
            }
            if spaced.last().is_none_or(|&prev| is_anchor||cp-prev>=min_gap){ spaced.push(cp); }
        }
        if spaced.len()>5{
            let first=first_semantic.unwrap_or(spaced[0]);
            let mid=spaced[spaced.len()/2];
            let tail=&spaced[spaced.len()-3..];
            let mut outv=vec![first];
            if mid>first&&mid<tail[0]{ outv.push(mid); }
            for &t in tail{ if t>*outv.last().unwrap(){ outv.push(t); } }
            Ok(outv)
        } else { Ok(spaced) }
    };
    match run(){
        Ok(v)=>{
            if (v.len() as i32)>cap||out.is_null(){ set_err("select checkpoints capacity"); return -1; }
            if !v.is_empty(){ unsafe{ std::ptr::copy_nonoverlapping(v.as_ptr(),out,v.len()); } }
            v.len() as i32
        },Err(e)=>{set_err(&e);-1}}
}
// scheduler.rs build() option validation.
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_scheduler_validate_options(max_seq:i64,token_budget:i64,lookahead:i64,has_dflash:i32,max_drafts:i64)->i32{
    if max_seq==0||max_seq>=(i32::MAX as i64){ set_err("max_sequences must be between 1 and i32::MAX - 1"); return -1; }
    if token_budget==0||token_budget>(i32::MAX as i64){ set_err("token_budget must be between 1 and i32::MAX"); return -1; }
    if has_dflash!=0&&(lookahead==0||lookahead>max_drafts){ set_err(&format!("DFlash2 max_drafts must be between 1 and {max_drafts}")); return -1; }
    0
}
// scheduler/lookahead.rs counters (digit fields).
#[unsafe(no_mangle)] pub extern "C" fn nb_inferrax_lookahead_counters(ids:*const i32,n:i32,digits:*const i32,cap:i64,out:*mut i32,out_cap:i32)->i32{
    let run=||->Result<Option<Vec<i32>>,String>{
        let mut v=i32_slice(ids,n)?; let dig=i32_slice(digits,10)?;
        if dig.len()!=10{ return Err("invalid digit ids".into()); }
        let is_digit=|t:i32| dig.contains(&t);
        let end=match v.iter().rev().take(33).position(|id|is_digit(*id)){Some(e)=>e,None=>return Ok(None)};
        if end==0{ return Ok(None); }
        let sep_start=v.len()-end;
        let separator=v[sep_start..].to_vec();
        let mut values=[0i64;3];
        {
            let mut cur=v.clone();
            for value in values.iter_mut(){
                if cur.len()<separator.len()||cur[cur.len()-separator.len()..]!=separator[..]{ return Ok(None); }
                cur.truncate(cur.len()-separator.len());
                let length={ let mut c=0usize; for id in cur.iter().rev().take(20){ if is_digit(*id){c+=1;}else{break;} } c };
                if !(1..=19).contains(&length){ return Ok(None); }
                let (prefix,field)=cur.split_at(cur.len()-length);
                if length>1&&field[0]==dig[0]{ return Ok(None); }
                let mut val: i64=0;
                for id in field{
                    let digit=match dig.iter().position(|d|d==id){Some(d)=>d as i64,None=>return Ok(None)};
                    val=match val.checked_mul(10).and_then(|x|x.checked_add(digit)){Some(x)=>x,None=>return Ok(None)};
                }
                *value=val;
                cur=prefix.to_vec();
            }
            let _=&mut v;
        }
        let [mut last,middle,first]=values;
        let step=last-middle;
        if step!=middle-first||step==0{ return Ok(None); }
        if cap<0{ return Err("invalid lookahead cap".into()); }
        let mut outv:Vec<i32>=Vec::new();
        while (outv.len() as i64)<cap{
            let next=match last.checked_add(step).filter(|&x|x>=0){Some(x)=>x,None=>break};
            let field=next.to_string();
            let tokens:Vec<i32>=field.bytes().map(|b| dig[(b-b'0') as usize]).collect();
            let mut chain:Vec<i32>=tokens; chain.extend(separator.iter().copied());
            let take=((cap as usize)-outv.len()).min(chain.len());
            outv.extend_from_slice(&chain[..take]);
            last=next;
        }
        Ok(Some(outv))
    };
    match run(){
        Ok(Some(v))=>{
            if (v.len() as i32)>out_cap||out.is_null(){ set_err("lookahead counters capacity"); return -1; }
            if !v.is_empty(){ unsafe{ std::ptr::copy_nonoverlapping(v.as_ptr(),out,v.len()); } }
            v.len() as i32
        },
        Ok(None)=>-2,
        Err(e)=>{set_err(&e);-1}}
}

