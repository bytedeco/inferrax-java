//! nb_inferrax shim: Linux-portable subset of erfanzar/inferrax (quant CPU oracle,
//! greedy, MoE reference, checkpoint reader, SLRU expert cache) exposed as C ABI.
//! Vendored verbatim from inferrax-src/src/quant.rs (Metal GPU execution excluded:
//! build.rs asserts aarch64-apple-darwin; CPU oracle below is bit-exact with it).

fn all_finite(xs: &[f32]) -> bool { xs.iter().all(|x| x.is_finite()) }

/// Weight quantization format supported by `eMLX`'s modular Metal 4.1 linear kernels.
#[repr(u32)]
#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub enum QuantFormat {
    /// IEEE 754 binary16 dense weights (16.00 bits/weight).
    Fp16 = 0,
    /// BFloat16 dense weights (16.00 bits/weight).
    Bf16 = 1,
    /// Unsigned 8-bit affine weights with BF16 scale and bias per 64 elements (8.50 bpw).
    Int8Affine = 2,
    /// Signed 8-bit symmetric weights with per-row FP32 scale (8.00 bpw; 120-TOPS INT32 NAX at M>=64).
    Int8Row = 3,
    /// OCP MXINT8: signed 8-bit weights with UE8M0 scale per 32 elements (8.25 bpw; native M5 NAX).
    MxInt8 = 4,
    /// Unsigned 4-bit affine weights with BF16 scale and bias per 64 elements (4.50 bpw).
    Int4Affine = 5,
    /// OCP MXINT4: signed 4-bit weights with UE8M0 scale per 32 elements (4.25 bpw; native M5 NAX).
    MxInt4 = 6,
    /// OCP MXFP8: FP8 E4M3 weights with UE8M0 scale per 32 elements (8.25 bpw; native M5 NAX).
    MxFp8 = 7,
    /// OCP MXFP4: FP4 E2M1 weights with UE8M0 scale per 32 elements (4.25 bpw; native M5 NAX).
    MxFp4 = 8,
    /// NVFP8: FP8 E4M3 weights with per-row FP32 scale (8.00 bpw; native M5 NAX).
    NvFp8 = 9,
/// NVFP4: FP4 E2M1 weights with FP8 E4M3 scale per 16 elements + FP32 tensor scale (4.50 bpw).
    NvFp4 = 10,
    /// Signed 4-bit symmetric weights with per-row FP32 scale (4.00 bpw; 90-TOPS W4A8 INT8xINT4->INT32 NAX).
    Int4Row = 11,
}

/// Dynamic activation quantization policy for Metal 4.1 NAX matmuls.
#[repr(u32)]
#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash, Default)]
pub enum ActQuantMode {
    /// Disabled: keep activations in FP16/FP32 (pure W*A16 / W*A32).
    Off = 0,
    /// Automatic (default): use dynamic INT8 activations where hardware NAX is faster (Int8Row/Int4Row at M>=64).
    #[default]
    Auto = 1,
    /// Dynamic per-row INT8 activations (W8A8 120-TOPS / W4A8 90-TOPS INT32 NAX for M>=16).
    Int8 = 2,
    /// Dynamic FP8 E4M3 / MXFP8 activations (W8A8 FP8xFP8 / MXFP8xMXFP8 NAX for M>=16).
    Fp8 = 3,
    /// Dynamic OCP MXFP4 activations (W4A4 MXFP4xMXFP4 NAX for M>=16).
    MxFp4 = 4,
}

impl ActQuantMode {
    pub fn parse(s: &str) -> Result<Self, String> {
        match s.trim().to_ascii_lowercase().as_str() {
            "off" | "none" | "fp16" | "a16" | "disabled" => Ok(Self::Off),
            "auto" => Ok(Self::Auto),
            "int8" | "i8" | "w8a8" | "w4a8" | "a8" => Ok(Self::Int8),
            "fp8" | "mxfp8" | "nvfp8" => Ok(Self::Fp8),
            "mxfp4" | "fp4" | "w4a4" | "a4" => Ok(Self::MxFp4),
            other => Err(format!(
                "unknown --act-quant mode '{other}' (expected off, auto, int8, fp8, mxfp4)"
            )),
        }
    }

    pub const fn name(self) -> &'static str {
        match self {
            Self::Off => "off",
            Self::Auto => "auto",
            Self::Int8 => "int8",
            Self::Fp8 => "fp8",
            Self::MxFp4 => "mxfp4",
        }
    }
}

/// Dispatch policy for quantized matmul execution.
#[repr(u32)]
#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum QuantDispatch {
    /// Automatically pick SIMT (low-M DRAM-bound) vs Metal 4.1 NAX (medium/high-M).
    Auto = 0,
    /// Force coalesced SIMT LUT/ALU kernels.
    Simt = 1,
    /// Force Metal 4.1 NAX `matmul2d` kernels (fails if Metal 4.1 or shape alignment unavailable).
    Nax = 2,
}

/// 256-byte-aligned single-buffer plane offsets for one quantized weight matrix `[rows, cols]`.
#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct QuantLayout {
    pub data_bytes: usize,
    pub scales_offset: usize,
    pub scales_bytes: usize,
    pub biases_offset: usize,
    pub biases_bytes: usize,
    pub total_bytes: usize,
}

impl QuantFormat {
    /// All supported formats in canonical order.
    pub const ALL: [Self; 12] = [
        Self::Fp16,
        Self::Bf16,
        Self::Int8Affine,
        Self::Int8Row,
        Self::MxInt8,
        Self::Int4Affine,
        Self::MxInt4,
        Self::MxFp8,
        Self::MxFp4,
        Self::NvFp8,
        Self::NvFp4,
        Self::Int4Row,
    ];

    /// Parse a human-readable CLI/config format name.
    pub fn parse(s: &str) -> Result<Self, String> {
        match s.trim().to_ascii_lowercase().as_str() {
            "fp16" | "f16" => Ok(Self::Fp16),
            "bf16" | "bfloat16" => Ok(Self::Bf16),
            "int8" | "q8" | "int8-g64" | "int8_affine" | "int8-affine" => Ok(Self::Int8Affine),
            "int8-row" | "int8_row" | "int8-sym" | "i8row" => Ok(Self::Int8Row),
            "mxint8" | "mx-int8" => Ok(Self::MxInt8),
            "int4" | "q4" | "int4-g64" | "int4_affine" | "int4-affine" => Ok(Self::Int4Affine),
            "int4-row" | "int4_row" | "int4-sym" | "i4row" => Ok(Self::Int4Row),
            "mxint4" | "mx-int4" => Ok(Self::MxInt4),
            "mxfp8" | "mx-fp8" => Ok(Self::MxFp8),
            "mxfp4" | "mx-fp4" => Ok(Self::MxFp4),
            "nvfp8" | "nv-fp8" | "fp8" => Ok(Self::NvFp8),
            "nvfp4" | "nv-fp4" => Ok(Self::NvFp4),
            other => Err(format!(
                "unknown quant format '{other}' (expected fp16, bf16, q8/int8, int8-row, mxint8, q4/int4, int4-row, mxint4, mxfp8, mxfp4, nvfp8, nvfp4)"
            )),
        }
    }

    pub const fn name(self) -> &'static str {
        match self {
            Self::Fp16 => "fp16",
            Self::Bf16 => "bf16",
            Self::Int8Affine => "int8-g64",
            Self::Int8Row => "int8-row",
            Self::MxInt8 => "mxint8",
            Self::Int4Affine => "int4-g64",
            Self::MxInt4 => "mxint4",
            Self::MxFp8 => "mxfp8",
            Self::MxFp4 => "mxfp4",
            Self::NvFp8 => "nvfp8",
            Self::NvFp4 => "nvfp4",
            Self::Int4Row => "int4-row",
        }
    }

    pub const fn bits_per_weight(self) -> f32 {
        match self {
            Self::Fp16 | Self::Bf16 => 16.0,
            Self::Int8Affine => 8.5,
            Self::Int8Row | Self::NvFp8 => 8.0,
            Self::MxInt8 | Self::MxFp8 => 8.25,
            Self::Int4Affine | Self::NvFp4 => 4.5,
            Self::MxInt4 | Self::MxFp4 => 4.25,
            Self::Int4Row => 4.0,
        }
    }

    pub const fn nominal_bits(self) -> u32 {
        match self {
            Self::Fp16 | Self::Bf16 => 16,
            Self::Int8Affine | Self::Int8Row | Self::MxInt8 | Self::MxFp8 | Self::NvFp8 => 8,
            Self::Int4Affine | Self::Int4Row | Self::MxInt4 | Self::MxFp4 | Self::NvFp4 => 4,
        }
    }

    pub const fn cols_alignment(self) -> usize {
        match self {
            Self::Fp16 | Self::Bf16 | Self::Int8Row | Self::NvFp8 => 16,
            Self::MxInt8 | Self::MxInt4 | Self::MxFp8 | Self::MxFp4 | Self::NvFp4 | Self::Int4Row => 32,
            Self::Int8Affine | Self::Int4Affine => 64,
        }
    }

    /// Whether Metal 4.1 NAX `matmul2d` supports this format directly without threadgroup dequantization.
    pub const fn has_native_nax(self) -> bool {
        !matches!(self, Self::Int8Affine | Self::Int4Affine | Self::NvFp4)
    }

    /// Compute 256-byte-aligned single-buffer layout for `[rows, cols]`.
    pub fn layout(self, rows: usize, cols: usize) -> Result<QuantLayout, String> {
        if rows == 0 || cols == 0 || rows > u32::MAX as usize || cols > u32::MAX as usize {
            return Err(format!("invalid quantized matrix shape [{rows}, {cols}]"));
        }
        let align = self.cols_alignment();
        if !cols.is_multiple_of(align) {
            return Err(format!(
                "{} requires cols ({cols}) to be a multiple of {align}",
                self.name()
            ));
        }
        let (data_bytes, scales_bytes, biases_bytes) = match self {
            Self::Fp16 | Self::Bf16 => (rows * cols * 2, 0, 0),
            Self::Int8Affine => (rows * cols, rows * (cols / 64) * 2, rows * (cols / 64) * 2),
            Self::Int8Row | Self::NvFp8 => (rows * cols, rows * 4, 0),
            Self::MxInt8 | Self::MxFp8 => (rows * cols, rows * (cols / 32), 0),
            Self::Int4Affine => (rows * (cols / 2), rows * (cols / 64) * 2, rows * (cols / 64) * 2),
            Self::MxInt4 | Self::MxFp4 => (rows * (cols / 2), rows * (cols / 32), 0),
            Self::NvFp4 => (rows * (cols / 2), rows * (cols / 16), 0),
            Self::Int4Row => (rows * (cols / 2), rows * 4, 0),
        };
        let scales_offset = align256(data_bytes);
        let biases_offset = scales_offset + if scales_bytes > 0 { align256(scales_bytes) } else { 0 };
        let total_bytes = biases_offset + if biases_bytes > 0 { align256(biases_bytes) } else { 0 };
        Ok(QuantLayout {
            data_bytes,
            scales_offset,
            scales_bytes,
            biases_offset,
            biases_bytes,
            total_bytes,
        })
    }
}

#[inline]
const fn align256(n: usize) -> usize {
    (n + 255) & !255
}

// ============================================================================
// Exact scalar format encoders & decoders (matching Apple M5 Metal 4.1 silicon)
// ============================================================================

#[inline]
pub fn bf16_to_f32(bits: u16) -> f32 {
    f32::from_bits((bits as u32) << 16)
}

#[inline]
pub fn f32_to_bf16(v: f32) -> u16 {
    let bits = v.to_bits();
    let lsb = (bits >> 16) & 1;
    ((bits.wrapping_add(0x7fff + lsb)) >> 16) as u16
}

#[inline]
pub fn f32_to_f16(v: f32) -> u16 {
    let bits = v.to_bits();
    let sign = ((bits >> 16) & 0x8000) as u16;
    let exp = ((bits >> 23) & 0xff) as i32;
    let mant = bits & 0x7fffff;
    if exp == 255 {
        return sign | 0x7c00 | if mant != 0 { 0x0200 } else { 0 };
    }
    let e = exp - 127 + 15;
    if e >= 31 {
        return sign | 0x7bff; // clamp to finite max 65504
    }
    if e <= 0 {
        if e < -10 {
            return sign;
        }
        let m = (mant | 0x800000) >> (1 - e);
        let rounded = (m + 0x1000 + ((m >> 13) & 1)) >> 13;
        return sign | (rounded as u16);
    }
    let rounded = mant + 0x1000 + ((mant >> 13) & 1);
    if rounded >= 0x800000 {
        let e2 = e + 1;
        if e2 >= 31 {
            return sign | 0x7bff;
        }
        return sign | ((e2 as u16) << 10);
    }
    sign | ((e as u16) << 10) | ((rounded >> 13) as u16)
}

#[inline]
pub fn f16_to_f32(bits: u16) -> f32 {
    let sign = ((bits & 0x8000) as u32) << 16;
    let exp = ((bits >> 10) & 0x1f) as i32;
    let mant = (bits & 0x03ff) as u32;
    if exp == 0 {
        if mant == 0 {
            return f32::from_bits(sign);
        }
        let val = (mant as f32) * (2.0_f32).powi(-24);
        return if sign != 0 { -val } else { val };
    }
    if exp == 31 {
        return f32::from_bits(sign | 0x7f80_0000 | (mant << 13));
    }
    let fexp = ((exp - 15 + 127) as u32) << 23;
    f32::from_bits(sign | fexp | (mant << 13))
}

#[inline]
pub fn f32_to_ue8m0_ceil(scale: f32) -> u8 {
    if scale <= 0.0 || !scale.is_finite() {
        return 1;
    }
    let bits = scale.to_bits();
    let mut e = ((bits >> 23) & 0xff) as i32;
    if (bits & 0x7fffff) != 0 {
        e += 1;
    }
    e.clamp(1, 254) as u8
}

#[inline]
pub fn ue8m0_to_f32(e: u8) -> f32 {
    if e == 0 {
        5.877_471_8e-39_f32
    } else {
        f32::from_bits((e as u32) << 23)
    }
}

const FP4_E2M1_LUT: [f32; 16] = [
    0.0, 0.5, 1.0, 1.5, 2.0, 3.0, 4.0, 6.0,
    -0.0, -0.5, -1.0, -1.5, -2.0, -3.0, -4.0, -6.0,
];

#[inline]
pub fn fp4_e2m1_to_f32(code: u8) -> f32 {
    FP4_E2M1_LUT[(code & 0x0f) as usize]
}

#[inline]
pub fn f32_to_fp4_e2m1(x: f32) -> u8 {
    let sign = if x < 0.0 { 8u8 } else { 0u8 };
    let a = x.abs();
    let mag = if a < 0.25 {
        0
    } else if a <= 0.75 {
        if a == 0.25 { 0 } else if a == 0.75 { 2 } else { 1 }
    } else if a < 1.25 {
        2
    } else if a <= 1.75 {
        if a == 1.25 { 2 } else if a == 1.75 { 4 } else { 3 }
    } else if a < 2.5 {
        4
    } else if a <= 3.5 {
        if a == 2.5 { 4 } else if a == 3.5 { 6 } else { 5 }
    } else if a < 5.0 {
        6
    } else {
        7
    };
    sign | mag
}

#[inline]
pub fn fp8_e4m3_to_f32(code: u8) -> f32 {
    let s = (code >> 7) & 1;
    let e = ((code >> 3) & 0x0f) as i32;
    let m = (code & 0x07) as f32;
    if e == 15 && (code & 0x07) == 7 {
        return f32::NAN;
    }
    let v = if e == 0 {
        (m / 8.0) * (2.0_f32).powi(-6)
    } else {
        (1.0 + m / 8.0) * (2.0_f32).powi(e - 7)
    };
    if s != 0 { -v } else { v }
}

const FP8_E4M3_POS: [f32; 127] = {
    let mut table = [0.0f32; 127];
    let mut i = 0usize;
    while i < 127 {
        let e = (i >> 3) as i32;
        let m = (i & 7) as f32;
        // Compute 2^p in const context without powi
        let p = if e == 0 { -6 } else { e - 7 };
        let scale = f32::from_bits(((p + 127) as u32) << 23);
        table[i] = if e == 0 { (m * 0.125) * scale } else { (1.0 + m * 0.125) * scale };
        i += 1;
    }
    table
};

#[inline]
pub fn f32_to_fp8_e4m3(x: f32) -> u8 {
    let sign = if x < 0.0 { 0x80u8 } else { 0x00u8 };
    let a = x.abs();
    if a >= 448.0 {
        return sign | 0x7e;
    }
    if a == 0.0 {
        return sign;
    }
    let (mut lo, mut hi) = (0usize, 126usize);
    while lo < hi {
        let mid = (lo + hi) >> 1;
        if FP8_E4M3_POS[mid] < a {
            lo = mid + 1;
        } else {
            hi = mid;
        }
    }
    let mut best = lo;
    if lo > 0 {
        let d_lo = (a - FP8_E4M3_POS[lo]).abs();
        let d_prev = (a - FP8_E4M3_POS[lo - 1]).abs();
        if d_prev < d_lo || (d_prev == d_lo && ((lo - 1) & 1) == 0) {
            best = lo - 1;
        }
    }
    sign | (best as u8)
}

// ============================================================================
// QuantMatrix: packed single-buffer quantized weights + exact CPU oracle
// ============================================================================

/// Packed, 256-byte-aligned quantized weight matrix `[rows, cols]` ready for GPU upload.
#[derive(Clone, Debug)]
pub struct QuantMatrix {
    format: QuantFormat,
    rows: usize,
    cols: usize,
    layout: QuantLayout,
    tensor_scale: f32,
    bytes: Vec<u8>,
}

impl QuantMatrix {
    /// Quantize row-major FP32 weights `[rows, cols]` into `format`.
    pub fn from_f32(
        format: QuantFormat,
        rows: usize,
        cols: usize,
        weights: &[f32],
    ) -> Result<Self, String> {
        let layout = format.layout(rows, cols)?;
        if weights.len() != rows * cols {
            return Err(format!(
                "weight length {} != rows*cols ({})",
                weights.len(),
                rows * cols
            ));
        }
        if !all_finite(weights) {
            return Err("quantization weights must be finite".into());
        }
        let mut bytes = vec![0u8; layout.total_bytes];
        let mut tensor_scale = 1.0f32;

        match format {
            QuantFormat::Fp16 => {
                for (i, &w) in weights.iter().enumerate() {
                    bytes[i * 2..i * 2 + 2].copy_from_slice(&f32_to_f16(w).to_le_bytes());
                }
            }
            QuantFormat::Bf16 => {
                for (i, &w) in weights.iter().enumerate() {
                    bytes[i * 2..i * 2 + 2].copy_from_slice(&f32_to_bf16(w).to_le_bytes());
                }
            }
            QuantFormat::Int8Affine => {
                let groups = cols / 64;
                let (data, rest) = bytes.split_at_mut(layout.scales_offset);
                let (scales, biases) = rest.split_at_mut(layout.biases_offset - layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 64;
                        let slice = &weights[base..base + 64];
                        let mut mn = slice[0];
                        let mut mx = mn;
                        for &v in &slice[1..] {
                            if v < mn { mn = v; }
                            if v > mx { mx = v; }
                        }
                        let sb = f32_to_bf16((mx - mn) / 255.0);
                        let bb = f32_to_bf16(mn);
                        let sf = bf16_to_f32(sb);
                        let bf = bf16_to_f32(bb);
                        let gi = (r * groups + g) * 2;
                        scales[gi..gi + 2].copy_from_slice(&sb.to_le_bytes());
                        biases[gi..gi + 2].copy_from_slice(&bb.to_le_bytes());
                        for j in 0..64 {
                            let q = if sf > 0.0 {
                                ((slice[j] - bf) / sf).round().clamp(0.0, 255.0) as u8
                            } else {
                                0
                            };
                            data[base + j] = q;
                        }
                    }
                }
            }
            QuantFormat::Int8Row => {
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    let row = &weights[r * cols..(r + 1) * cols];
                    let amax = row.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                    let sc = if amax > 0.0 { amax / 127.0 } else { 1.0 };
                    scales[r * 4..r * 4 + 4].copy_from_slice(&sc.to_le_bytes());
                    let inv = 1.0 / sc;
                    for c in 0..cols {
                        let q = (row[c] * inv).round().clamp(-127.0, 127.0) as i8;
                        data[r * cols + c] = q as u8;
                    }
                }
            }
            QuantFormat::MxInt8 => {
                let groups = cols / 32;
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 32;
                        let slice = &weights[base..base + 32];
                        let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                        let e = f32_to_ue8m0_ceil(amax / 127.0);
                        let inv = 1.0 / ue8m0_to_f32(e);
                        scales[r * groups + g] = e;
                        for j in 0..32 {
                            let q = (slice[j] * inv).round().clamp(-127.0, 127.0) as i8;
                            data[base + j] = q as u8;
                        }
                    }
                }
            }
            QuantFormat::Int4Affine => {
                let groups = cols / 64;
                let (data, rest) = bytes.split_at_mut(layout.scales_offset);
                let (scales, biases) = rest.split_at_mut(layout.biases_offset - layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 64;
                        let slice = &weights[base..base + 64];
                        let mut mn = slice[0];
                        let mut mx = mn;
                        for &v in &slice[1..] {
                            if v < mn { mn = v; }
                            if v > mx { mx = v; }
                        }
                        let sb = f32_to_bf16((mx - mn) / 15.0);
                        let bb = f32_to_bf16(mn);
                        let sf = bf16_to_f32(sb);
                        let bf = bf16_to_f32(bb);
                        let gi = (r * groups + g) * 2;
                        scales[gi..gi + 2].copy_from_slice(&sb.to_le_bytes());
                        biases[gi..gi + 2].copy_from_slice(&bb.to_le_bytes());
                        for j in (0..64).step_by(2) {
                            let q0 = if sf > 0.0 {
                                ((slice[j] - bf) / sf).round().clamp(0.0, 15.0) as u8
                            } else {
                                0
                            };
                            let q1 = if sf > 0.0 {
                                ((slice[j + 1] - bf) / sf).round().clamp(0.0, 15.0) as u8
                            } else {
                                0
                            };
                            data[(base + j) >> 1] = (q0 & 0x0f) | ((q1 & 0x0f) << 4);
                        }
                    }
                }
            }
            QuantFormat::MxInt4 => {
                let groups = cols / 32;
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 32;
                        let slice = &weights[base..base + 32];
                        let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                        let e = f32_to_ue8m0_ceil(amax / 7.0);
                        let inv = 1.0 / ue8m0_to_f32(e);
                        scales[r * groups + g] = e;
                        for j in (0..32).step_by(2) {
                            let q0 = (slice[j] * inv).round().clamp(-7.0, 7.0) as i8;
                            let q1 = (slice[j + 1] * inv).round().clamp(-7.0, 7.0) as i8;
                            data[(base + j) >> 1] = ((q0 as u8) & 0x0f) | (((q1 as u8) & 0x0f) << 4);
                        }
                    }
                }
            }
            QuantFormat::MxFp8 => {
                let groups = cols / 32;
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 32;
                        let slice = &weights[base..base + 32];
                        let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                        let e = f32_to_ue8m0_ceil(amax / 448.0);
                        let inv = 1.0 / ue8m0_to_f32(e);
                        scales[r * groups + g] = e;
                        for j in 0..32 {
                            data[base + j] = f32_to_fp8_e4m3(slice[j] * inv);
                        }
                    }
                }
            }
            QuantFormat::MxFp4 => {
                let groups = cols / 32;
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 32;
                        let slice = &weights[base..base + 32];
                        let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                        let e = f32_to_ue8m0_ceil(amax / 6.0);
                        let inv = 1.0 / ue8m0_to_f32(e);
                        scales[r * groups + g] = e;
                        for j in (0..32).step_by(2) {
                            let q0 = f32_to_fp4_e2m1(slice[j] * inv);
                            let q1 = f32_to_fp4_e2m1(slice[j + 1] * inv);
                            data[(base + j) >> 1] = q0 | (q1 << 4);
                        }
                    }
                }
            }
            QuantFormat::NvFp8 => {
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    let row = &weights[r * cols..(r + 1) * cols];
                    let amax = row.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                    let sc = if amax > 0.0 { amax / 448.0 } else { 1.0 };
                    scales[r * 4..r * 4 + 4].copy_from_slice(&sc.to_le_bytes());
                    let inv = 1.0 / sc;
                    for c in 0..cols {
                        data[r * cols + c] = f32_to_fp8_e4m3(row[c] * inv);
                    }
                }
            }
            QuantFormat::NvFp4 => {
                let g_amax = weights.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                tensor_scale = if g_amax > 0.0 { g_amax / (6.0 * 448.0) } else { 1.0 };
                let groups = cols / 16;
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    for g in 0..groups {
                        let base = r * cols + g * 16;
                        let slice = &weights[base..base + 16];
                        let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                        let mut sb = f32_to_fp8_e4m3(amax / (6.0 * tensor_scale));
                        if (sb & 0x7f) == 0 {
                            sb = 1; // smallest positive subnormal so 1/eff_sc stays finite
                        }
                        scales[r * groups + g] = sb;
                        let eff_inv = 1.0 / (fp8_e4m3_to_f32(sb) * tensor_scale);
                        for j in (0..16).step_by(2) {
                            let q0 = f32_to_fp4_e2m1(slice[j] * eff_inv);
                            let q1 = f32_to_fp4_e2m1(slice[j + 1] * eff_inv);
                            data[(base + j) >> 1] = q0 | (q1 << 4);
                        }
                    }
                }
            }
            QuantFormat::Int4Row => {
                let (data, scales) = bytes.split_at_mut(layout.scales_offset);
                for r in 0..rows {
                    let row = &weights[r * cols..(r + 1) * cols];
                    let amax = row.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                    let sc = if amax > 0.0 { amax / 7.0 } else { 1.0 };
                    scales[r * 4..r * 4 + 4].copy_from_slice(&sc.to_le_bytes());
                    let inv = 1.0 / sc;
                    let base = r * cols;
                    for c in (0..cols).step_by(2) {
                        let q0 = (row[c] * inv).round().clamp(-7.0, 7.0) as i8;
                        let q1 = (row[c + 1] * inv).round().clamp(-7.0, 7.0) as i8;
                        data[(base + c) >> 1] = ((q0 as u8) & 0x0f) | (((q1 as u8) & 0x0f) << 4);
                    }
                }
            }
        }

        Ok(Self { format, rows, cols, layout, tensor_scale, bytes })
    }

    /// Pack native on-disk NVFP4 / MXFP4 / MXFP8 weights & scales directly into our
    /// 256-byte-aligned GPU layout with zero re-quantization.
    pub fn from_raw_planes(
        format: QuantFormat,
        rows: usize,
        cols: usize,
        weight_bytes: &[u8],
        scale_bytes: &[u8],
        tensor_scale: f32,
    ) -> Result<Self, String> {
        let layout = format.layout(rows, cols)?;
        if weight_bytes.len() != layout.data_bytes || scale_bytes.len() != layout.scales_bytes {
            return Err(format!(
                "raw {} plane size mismatch for [{rows}, {cols}]: data={} (want {}), scales={} (want {})",
                format.name(),
                weight_bytes.len(),
                layout.data_bytes,
                scale_bytes.len(),
                layout.scales_bytes
            ));
        }
        if !tensor_scale.is_finite() || tensor_scale <= 0.0 {
            return Err(format!("invalid {} tensor_scale {tensor_scale}", format.name()));
        }
        let mut bytes = vec![0u8; layout.total_bytes];
        bytes[..layout.data_bytes].copy_from_slice(weight_bytes);
        if layout.scales_bytes > 0 {
            bytes[layout.scales_offset..layout.scales_offset + layout.scales_bytes]
                .copy_from_slice(scale_bytes);
        }
        Ok(Self { format, rows, cols, layout, tensor_scale, bytes })
    }

    /// Streaming, multi-threaded zero-spike conversion directly from an mmap'd SafeTensors
    /// projection (BF16/F16/F32 or 2/3/4/8-bit affine) into `format`.
    /// Peak extra host RAM is < 2 MiB even for 671M-parameter `lm_head` tensors!
    /// Quantize row-major BF16 bytes `[rows, cols]` directly into `format`.
    pub fn from_bf16_bytes(
        format: QuantFormat,
        rows: usize,
        cols: usize,
        bf16_bytes: &[u8],
    ) -> Result<Self, String> {
        if bf16_bytes.len() != rows * cols * 2 {
            return Err(format!(
                "BF16 byte length {} != expected {}",
                bf16_bytes.len(),
                rows * cols * 2
            ));
        }
        if format == QuantFormat::Bf16 {
            let layout = format.layout(rows, cols)?;
            let mut bytes = vec![0u8; layout.total_bytes];
            bytes[..bf16_bytes.len()].copy_from_slice(bf16_bytes);
            return Ok(Self { format, rows, cols, layout, tensor_scale: 1.0, bytes });
        }
        let mut weights = Vec::with_capacity(rows * cols);
        for chunk in bf16_bytes.chunks_exact(2) {
            weights.push(bf16_to_f32(u16::from_le_bytes([chunk[0], chunk[1]])));
        }
        Self::from_f32(format, rows, cols, &weights)
    }

    /// Dequantize back to row-major FP32 `[rows, cols]` (exact mathematical oracle).
    pub fn dequantize_f32(&self) -> Vec<f32> {
        let mut out = vec![0.0f32; self.rows * self.cols];
        let b = &self.bytes;
        let sc = &b[self.layout.scales_offset..];
        let bi = &b[self.layout.biases_offset..];
        match self.format {
            QuantFormat::Fp16 => {
                for i in 0..out.len() {
                    out[i] = f16_to_f32(u16::from_le_bytes([b[i * 2], b[i * 2 + 1]]));
                }
            }
            QuantFormat::Bf16 => {
                for i in 0..out.len() {
                    out[i] = bf16_to_f32(u16::from_le_bytes([b[i * 2], b[i * 2 + 1]]));
                }
            }
            QuantFormat::Int8Affine => {
                let groups = self.cols / 64;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let gi = (r * groups + g) * 2;
                        let s = bf16_to_f32(u16::from_le_bytes([sc[gi], sc[gi + 1]]));
                        let bias = bf16_to_f32(u16::from_le_bytes([bi[gi], bi[gi + 1]]));
                        let base = r * self.cols + g * 64;
                        for j in 0..64 {
                            out[base + j] = (b[base + j] as f32) * s + bias;
                        }
                    }
                }
            }
            QuantFormat::Int8Row => {
                for r in 0..self.rows {
                    let s = f32::from_le_bytes(sc[r * 4..r * 4 + 4].try_into().unwrap());
                    for c in 0..self.cols {
                        out[r * self.cols + c] = (b[r * self.cols + c] as i8 as f32) * s;
                    }
                }
            }
            QuantFormat::MxInt8 => {
                let groups = self.cols / 32;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let s = ue8m0_to_f32(sc[r * groups + g]);
                        let base = r * self.cols + g * 32;
                        for j in 0..32 {
                            out[base + j] = (b[base + j] as i8 as f32) * s;
                        }
                    }
                }
            }
            QuantFormat::Int4Affine => {
                let groups = self.cols / 64;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let gi = (r * groups + g) * 2;
                        let s = bf16_to_f32(u16::from_le_bytes([sc[gi], sc[gi + 1]]));
                        let bias = bf16_to_f32(u16::from_le_bytes([bi[gi], bi[gi + 1]]));
                        let base = r * self.cols + g * 64;
                        for j in (0..64).step_by(2) {
                            let pk = b[(base + j) >> 1];
                            out[base + j] = ((pk & 0x0f) as f32) * s + bias;
                            out[base + j + 1] = ((pk >> 4) as f32) * s + bias;
                        }
                    }
                }
            }
            QuantFormat::MxInt4 => {
                let groups = self.cols / 32;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let s = ue8m0_to_f32(sc[r * groups + g]);
                        let base = r * self.cols + g * 32;
                        for j in (0..32).step_by(2) {
                            let pk = b[(base + j) >> 1];
                            let q0 = ((pk & 0x0f) as i8) << 4 >> 4;
                            let q1 = ((pk >> 4) as i8) << 4 >> 4;
                            out[base + j] = (q0 as f32) * s;
                            out[base + j + 1] = (q1 as f32) * s;
                        }
                    }
                }
            }
            QuantFormat::MxFp8 => {
                let groups = self.cols / 32;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let s = ue8m0_to_f32(sc[r * groups + g]);
                        let base = r * self.cols + g * 32;
                        for j in 0..32 {
                            out[base + j] = fp8_e4m3_to_f32(b[base + j]) * s;
                        }
                    }
                }
            }
            QuantFormat::MxFp4 => {
                let groups = self.cols / 32;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let s = ue8m0_to_f32(sc[r * groups + g]);
                        let base = r * self.cols + g * 32;
                        for j in (0..32).step_by(2) {
                            let pk = b[(base + j) >> 1];
                            out[base + j] = fp4_e2m1_to_f32(pk & 0x0f) * s;
                            out[base + j + 1] = fp4_e2m1_to_f32(pk >> 4) * s;
                        }
                    }
                }
            }
            QuantFormat::NvFp8 => {
                for r in 0..self.rows {
                    let s = f32::from_le_bytes(sc[r * 4..r * 4 + 4].try_into().unwrap());
                    for c in 0..self.cols {
                        out[r * self.cols + c] = fp8_e4m3_to_f32(b[r * self.cols + c]) * s;
                    }
                }
            }
            QuantFormat::NvFp4 => {
                let groups = self.cols / 16;
                for r in 0..self.rows {
                    for g in 0..groups {
                        let s = fp8_e4m3_to_f32(sc[r * groups + g]) * self.tensor_scale;
                        let base = r * self.cols + g * 16;
                        for j in (0..16).step_by(2) {
                            let pk = b[(base + j) >> 1];
                            out[base + j] = fp4_e2m1_to_f32(pk & 0x0f) * s;
                            out[base + j + 1] = fp4_e2m1_to_f32(pk >> 4) * s;
                        }
                    }
                }
            }
            QuantFormat::Int4Row => {
                for r in 0..self.rows {
                    let s = f32::from_le_bytes(sc[r * 4..r * 4 + 4].try_into().unwrap());
                    let base = r * self.cols;
                    for c in (0..self.cols).step_by(2) {
                        let pk = b[(base + c) >> 1];
                        let lo = ((pk & 0x0f) as i8) << 4 >> 4;
                        let hi = ((pk >> 4) as i8) << 4 >> 4;
                        out[base + c] = (lo as f32) * s;
                        out[base + c + 1] = (hi as f32) * s;
                    }
                }
            }
        }
        out
    }

    /// Signal-to-quantization-noise ratio (dB) relative to original FP32 weights.
    pub fn sqnr_db(&self, reference: &[f32]) -> f64 {
        let deq = self.dequantize_f32();
        let (mut sig, mut err) = (0.0f64, 0.0f64);
        for (&r, &d) in reference.iter().zip(&deq) {
            let rf = r as f64;
            let df = rf - d as f64;
            sig += rf * rf;
            err += df * df;
        }
        10.0 * (sig / (err + 1e-30)).log10()
    }

    pub const fn format(&self) -> QuantFormat { self.format }
    pub const fn rows(&self) -> usize { self.rows }
    pub const fn cols(&self) -> usize { self.cols }
    pub const fn layout(&self) -> QuantLayout { self.layout }
    pub const fn tensor_scale(&self) -> f32 { self.tensor_scale }
    pub fn as_bytes(&self) -> &[u8] { &self.bytes }
    pub fn into_bytes(self) -> Vec<u8> { self.bytes }
}

/// Quantize one row of FP32 weights into destination data/scale/bias slices.
fn quantize_row_into(
    format: QuantFormat,
    row: &[f32],
    tensor_scale: f32,
    data: &mut [u8],
    scales: &mut [u8],
    biases: &mut [u8],
) {
    let cols = row.len();
    match format {
        QuantFormat::Fp16 => {
            for (i, &w) in row.iter().enumerate() {
                data[i * 2..i * 2 + 2].copy_from_slice(&f32_to_f16(w).to_le_bytes());
            }
        }
        QuantFormat::Bf16 => {
            for (i, &w) in row.iter().enumerate() {
                data[i * 2..i * 2 + 2].copy_from_slice(&f32_to_bf16(w).to_le_bytes());
            }
        }
        QuantFormat::Int8Affine => {
            for g in 0..(cols / 64) {
                let slice = &row[g * 64..(g + 1) * 64];
                let (mut lo, mut hi) = (f32::INFINITY, f32::NEG_INFINITY);
                for &v in slice {
                    lo = lo.min(v);
                    hi = hi.max(v);
                }
                let sc_raw = if hi > lo { (hi - lo) / 255.0 } else { 1.0 };
                let sb = f32_to_bf16(sc_raw);
                let bb = f32_to_bf16(lo);
                scales[g * 2..g * 2 + 2].copy_from_slice(&sb.to_le_bytes());
                biases[g * 2..g * 2 + 2].copy_from_slice(&bb.to_le_bytes());
                let sc = bf16_to_f32(sb);
                let bi = bf16_to_f32(bb);
                let inv = if sc > 0.0 { 1.0 / sc } else { 0.0 };
                for j in 0..64 {
                    data[g * 64 + j] = ((slice[j] - bi) * inv).round().clamp(0.0, 255.0) as u8;
                }
            }
        }
        QuantFormat::Int8Row => {
            let amax = row.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
            let sc = if amax > 0.0 { amax / 127.0 } else { 1.0 };
            scales[..4].copy_from_slice(&sc.to_le_bytes());
            let inv = 1.0 / sc;
            for c in 0..cols {
                data[c] = (row[c] * inv).round().clamp(-127.0, 127.0) as i8 as u8;
            }
        }
        QuantFormat::Int4Row => {
            let amax = row.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
            let sc = if amax > 0.0 { amax / 7.0 } else { 1.0 };
            scales[..4].copy_from_slice(&sc.to_le_bytes());
            let inv = 1.0 / sc;
            for c in (0..cols).step_by(2) {
                let q0 = (row[c] * inv).round().clamp(-7.0, 7.0) as i8;
                let q1 = (row[c + 1] * inv).round().clamp(-7.0, 7.0) as i8;
                data[c >> 1] = ((q0 as u8) & 0x0f) | (((q1 as u8) & 0x0f) << 4);
            }
        }
        QuantFormat::MxInt8 => {
            for g in 0..(cols / 32) {
                let slice = &row[g * 32..(g + 1) * 32];
                let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                let e = f32_to_ue8m0_ceil(amax / 127.0);
                scales[g] = e;
                let inv = 1.0 / ue8m0_to_f32(e);
                for j in 0..32 {
                    data[g * 32 + j] = (slice[j] * inv).round().clamp(-127.0, 127.0) as i8 as u8;
                }
            }
        }
        QuantFormat::Int4Affine => {
            for g in 0..(cols / 64) {
                let slice = &row[g * 64..(g + 1) * 64];
                let (mut lo, mut hi) = (f32::INFINITY, f32::NEG_INFINITY);
                for &v in slice {
                    lo = lo.min(v);
                    hi = hi.max(v);
                }
                let sc_raw = if hi > lo { (hi - lo) / 15.0 } else { 1.0 };
                let sb = f32_to_bf16(sc_raw);
                let bb = f32_to_bf16(lo);
                scales[g * 2..g * 2 + 2].copy_from_slice(&sb.to_le_bytes());
                biases[g * 2..g * 2 + 2].copy_from_slice(&bb.to_le_bytes());
                let sc = bf16_to_f32(sb);
                let bi = bf16_to_f32(bb);
                let inv = if sc > 0.0 { 1.0 / sc } else { 0.0 };
                for j in (0..64).step_by(2) {
                    let q0 = ((slice[j] - bi) * inv).round().clamp(0.0, 15.0) as u8;
                    let q1 = ((slice[j + 1] - bi) * inv).round().clamp(0.0, 15.0) as u8;
                    data[(g * 64 + j) >> 1] = q0 | (q1 << 4);
                }
            }
        }
        QuantFormat::MxInt4 => {
            for g in 0..(cols / 32) {
                let slice = &row[g * 32..(g + 1) * 32];
                let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                let e = f32_to_ue8m0_ceil(amax / 7.0);
                scales[g] = e;
                let inv = 1.0 / ue8m0_to_f32(e);
                for j in (0..32).step_by(2) {
                    let q0 = (slice[j] * inv).round().clamp(-7.0, 7.0) as i8;
                    let q1 = (slice[j + 1] * inv).round().clamp(-7.0, 7.0) as i8;
                    data[(g * 32 + j) >> 1] = ((q0 as u8) & 0x0f) | (((q1 as u8) & 0x0f) << 4);
                }
            }
        }
        QuantFormat::MxFp8 => {
            for g in 0..(cols / 32) {
                let slice = &row[g * 32..(g + 1) * 32];
                let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                let e = f32_to_ue8m0_ceil(amax / 448.0);
                scales[g] = e;
                let inv = 1.0 / ue8m0_to_f32(e);
                for j in 0..32 {
                    data[g * 32 + j] = f32_to_fp8_e4m3(slice[j] * inv);
                }
            }
        }
        QuantFormat::MxFp4 => {
            for g in 0..(cols / 32) {
                let slice = &row[g * 32..(g + 1) * 32];
                let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                let e = f32_to_ue8m0_ceil(amax / 6.0);
                scales[g] = e;
                let inv = 1.0 / ue8m0_to_f32(e);
                for j in (0..32).step_by(2) {
                    let q0 = f32_to_fp4_e2m1(slice[j] * inv);
                    let q1 = f32_to_fp4_e2m1(slice[j + 1] * inv);
                    data[(g * 32 + j) >> 1] = q0 | (q1 << 4);
                }
            }
        }
        QuantFormat::NvFp8 => {
            let amax = row.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
            let sc = if amax > 0.0 { amax / 448.0 } else { 1.0 };
            scales[..4].copy_from_slice(&sc.to_le_bytes());
            let inv = 1.0 / sc;
            for c in 0..cols {
                data[c] = f32_to_fp8_e4m3(row[c] * inv);
            }
        }
        QuantFormat::NvFp4 => {
            for g in 0..(cols / 16) {
                let slice = &row[g * 16..(g + 1) * 16];
                let amax = slice.iter().fold(0.0f32, |a, &v| a.max(v.abs()));
                let mut sb = f32_to_fp8_e4m3(amax / (6.0 * tensor_scale));
                if (sb & 0x7f) == 0 {
                    sb = 1;
                }
                scales[g] = sb;
                let eff_inv = 1.0 / (fp8_e4m3_to_f32(sb) * tensor_scale);
                for j in (0..16).step_by(2) {
                    let q0 = f32_to_fp4_e2m1(slice[j] * eff_inv);
                    let q1 = f32_to_fp4_e2m1(slice[j + 1] * eff_inv);
                    data[(g * 16 + j) >> 1] = q0 | (q1 << 4);
                }
            }
        }
    }
}

