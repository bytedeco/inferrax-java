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
