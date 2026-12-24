package org.bytedeco.inferrax;
import java.io.File;
import java.nio.file.Path;

/** Generated JNI facade for nb_inferrax C ABI. Do not edit (regenerate from inferrax.h). */
public final class NativeInferraxJNI implements AutoCloseable {
    private static boolean loaded;
    public static synchronized void load() {
        if (!loaded) {
            String path = System.getProperty("nativebridge.library.path");
            if (path == null || path.isBlank()) path = System.getProperty("inferrax.library.path");
            if (path == null || path.isBlank()) {
                String lp = System.getProperty("java.library.path");
                if (lp != null && !lp.isBlank()) for (String d : lp.split(java.io.File.pathSeparator)) {
                    java.nio.file.Path c = java.nio.file.Paths.get(d, System.mapLibraryName("inferrax_jni")).toAbsolutePath();
                    if (java.nio.file.Files.exists(c)) { path = c.toString(); break; }
                }
            }
            if (path == null || path.isBlank()) path = extract();
            if (path == null || path.isBlank()) System.loadLibrary("inferrax_jni"); else System.load(path);
            loaded = true;
        }
    }
    private static String extract() {
        String suffix = System.getProperty("os.name","").toLowerCase(java.util.Locale.ROOT).contains("win") ? ".dll" : ".so";
        for (String cand : new String[]{"libinferrax_jni"+suffix, "inferrax_jni"+suffix}) {
            try (java.io.InputStream in = NativeInferraxJNI.class.getResourceAsStream("/"+cand)) {
                if (in == null) continue;
                java.nio.file.Path t = java.nio.file.Files.createTempFile("inferrax_jni", suffix);
                t.toFile().deleteOnExit();
                java.nio.file.Files.copy(in, t, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                return t.toString();
            } catch (java.io.IOException e) { throw new IllegalStateException("cannot extract "+cand, e); }
        }
        throw new IllegalStateException("native library not found: libinferrax_jni");
    }
    public NativeInferraxJNI() { load(); }
    static { load(); }
    @Override public void close() {}

    public static native int nbInferraxFormatCount();
    public static native String nbInferraxFormatName(int a0);
    public static native int nbInferraxFormatParse(String a0);
    public static native float nbInferraxFormatBitsPerWeight(int a0);
    public static native int nbInferraxFormatNominalBits(int a0);
    public static native int nbInferraxFormatColsAlignment(int a0);
    public static native int nbInferraxFormatHasNativeNax(int a0);
    public static native int nbInferraxActquantParse(String a0);
    public static native String nbInferraxActquantName(int a0);
    public static native String nbInferraxLastError();
    public static native int nbInferraxLayout(int a0, int a1, int a2, long[] a3);
    public static native float nbInferraxBf16ToF32(int a0);
    public static native int nbInferraxF32ToBf16(float a0);
    public static native int nbInferraxF32ToF16(float a0);
    public static native float nbInferraxF16ToF32(int a0);
    public static native int nbInferraxF32ToUe8m0Ceil(float a0);
    public static native float nbInferraxUe8m0ToF32(int a0);
    public static native float nbInferraxFp4E2m1ToF32(int a0);
    public static native int nbInferraxF32ToFp4E2m1(float a0);
    public static native float nbInferraxFp8E4m3ToF32(int a0);
    public static native int nbInferraxF32ToFp8E4m3(float a0);
    public static native int nbInferraxGreedyToken(float[] a0, int a1);
    public static native long nbInferraxQuantFromF32(int a0, int a1, int a2, float[] a3, int a4);
    public static native long nbInferraxQuantFromBf16(int a0, int a1, int a2, byte[] a3, int a4);
    public static native long nbInferraxQuantFromRawPlanes(int a0, int a1, int a2, byte[] a3, int a4, byte[] a5, int a6, float a7);
    public static native void nbInferraxQuantDelete(long a0);
    public static native int nbInferraxQuantRows(long a0);
    public static native int nbInferraxQuantCols(long a0);
    public static native int nbInferraxQuantFormatOrd(long a0);
    public static native float nbInferraxQuantTensorScale(long a0);
    public static native long nbInferraxQuantBytesLen(long a0);
    public static native int nbInferraxQuantDequantize(long a0, float[] a1, int a2);
    public static native int nbInferraxQuantMatmul(long a0, float[] a1, int a2, float[] a3, int a4);
    public static native double nbInferraxQuantSqnr(long a0, float[] a1, int a2);
    public static native String nbInferraxQuantAsBytesJson(long a0);
    public static native int nbInferraxQuantCopyBytes(long a0, byte[] a1, int a2);
    public static native int nbInferraxMoeReference(int a0, int a1, int a2, int a3, float[] a4, int a5, byte[] a6, int a7, float[] a8, int a9, float[] a10, int a11, float[] a12, int a13);
    public static native long nbInferraxCheckpointOpen(String a0);
    public static native void nbInferraxCheckpointDelete(long a0);
    public static native String nbInferraxCheckpointSummary(long a0);
    public static native String nbInferraxCheckpointTensorsJson(long a0);
    public static native int nbInferraxCheckpointHas(long a0, String a1);
    public static native String nbInferraxCheckpointShapeJson(long a0, String a1);
    public static native String nbInferraxCheckpointEosJson(long a0);
    public static native int nbInferraxCheckpointIsEos(long a0, int a1);
    public static native String nbInferraxCheckpointConfigJson(long a0);
    public static native int nbInferraxCheckpointRow(long a0, String a1, int a2, float[] a3, int a4);
    public static native int nbInferraxCheckpointLinear(long a0, String a1, float[] a2, int a3, float[] a4, int a5);
    public static native void nbInferraxCheckpointSetSharedCache(long a0, long a1);
    public static native long nbInferraxCheckpointSharedCacheBytes(long a0);
    public static native void nbInferraxCheckpointSetExpertCache(long a0, long a1);
    public static native int nbInferraxCheckpointExpert(long a0, String a1, int a2, float[] a3, int a4, float[] a5, int a6);
    public static native int nbInferraxCheckpointPrefetchExpert(long a0, String a1, int a2);
    public static native String nbInferraxCheckpointExpertStatsJson(long a0);
    public static native int nbInferraxCheckpointMatrixDims(long a0, String a1, int a2, long[] a3);
    public static native long nbInferraxSchedulerNew(int a0, String a1, long a2, int a3, int a4, int a5);
    public static native void nbInferraxSchedulerDelete(long a0);
    public static native long nbInferraxSchedulerSubmit(long a0, String a1, int[] a2, int a3, int a4);
    public static native String nbInferraxSchedulerPlan(long a0);
    public static native String nbInferraxSchedulerCommit(long a0, String a1);
    public static native int nbInferraxSchedulerCancel(long a0, String a1);
    public static native int nbInferraxSchedulerIsEmpty(long a0);
    public static native String nbInferraxSchedulerStatsJson(long a0);
    public static native void nbInferraxSchedulerSetPrefixCapacity(long a0, int a1);
    public static native void nbInferraxSchedulerClearPrefix(long a0);
    
 public static native int nbInferraxSchedulerSubmitWithCache(long a0,String a1,int[] a2,int a3,int a4,long[] a5);
 public static native int nbInferraxQuantMatmulBatch(long a0,int a1,float[] a2,int a3,float[] a4,int a5);
 public static native String nbInferraxCheckpointTextJson(long a0);
 public static native void nbInferraxCheckpointSetKvFp16(long a0,int a1);
 public static native int nbInferraxCheckpointKvFp16(long a0);
 public static native void nbInferraxCheckpointSetTargetQuant(long a0,int a1);
 public static native int nbInferraxCheckpointTargetQuant(long a0);
 public static native void nbInferraxCheckpointSetQuantLmHead(long a0,int a1);
 public static native int nbInferraxCheckpointQuantLmHead(long a0);
 public static native void nbInferraxCheckpointSetActQuant(long a0,int a1);
 public static native int nbInferraxCheckpointActQuant(long a0);
 public static native String nbInferraxCheckpointMemoryStatsJson(long a0);
 public static native int nbInferraxSiluVec(float[] a0,int a1,float[] a2,int a3);
 public static native int nbInferraxSoftmax(float[] a0,int a1,float[] a2,int a3);
 public static native int nbInferraxGroupedRmsNorm(float[] a0,int a1,float[] a2,float a3,float[] a4,int a5);
 public static native int nbInferraxHcMix(float[] a0,int a1,float[] a2,float[] a3,int a4);
 public static native int nbInferraxHcInject(float[] a0,int a1,float[] a2,int a3,float[] a4);
 public static native int nbInferraxPleGate(float[] a0,int a1,float[] a2,float[] a3,float[] a4,int a5);
 public static native int nbInferraxRouteTopk(float[] a0,int a1,int a2,int a3,int[] a4,float[] a5,int a6);
 public static native int nbInferraxFixture(int a0,int a1,int a2,float[] a3,int a4,byte[] a5,int a6,float[] a7,int a8,float[] a9,int a10);
 public static native int nbInferraxShortconvPush(float[] a0,int a1,int a2,int a3,float[] a4,int a5,int a6,float[] a7,float[] a8,int a9);
 public static native int nbInferraxLookaheadPropose(int[] a0,int a1,int[] a2,int a3,int a4,int a5,int[] a6,int[] a7,int a8);

 public static native void nbInferraxRequestInterrupt();
 public static native void nbInferraxClearInterrupt();
 public static native int nbInferraxSigintCount();
 public static native int nbInferraxInterruptRequested();
 public static native int nbInferraxGenerationPositive(String a0, String a1, int a2);
 public static native int nbInferraxIsHelpFlag(String a0);
 public static native int nbInferraxAllFinite(float[] a0, int a1);
 public static native String nbInferraxMemoryStatsJson();
 public static native int nbInferraxVerifyPrefixLen(int[] a0, int a1, int[] a2, int a3);
 public static native float nbInferraxFixtureMaxError(float[] a0, float[] a1, int a2);
 public static native int nbInferraxPrismBlockValid(int a0);
 public static native int nbInferraxSignedHadamard(float[] a0, int a1, float[] a2, int a3, int a4, int a5, float[] a6, int a7);
 public static native int nbInferraxQwenRms(float[] a0, int a1, float[] a2, float a3, float a4, float[] a5, int a6);
 public static native float nbInferraxQwen35NormOffset(int[] a0, int a1);
 public static native float nbInferraxSigmoidScalar(float a0);
 public static native int nbInferraxShortconvPlanes(float[] a0, int a1, int a2, int a3, float[] a4, int a5);
 public static native int nbInferraxNgramsRows(int a0, int a1, int a2, int a3, long[] a4, int a5, long[] a6, int a7, long[] a8, int a9, int[] a10, int a11, int[] a12, int a13);
 public static native int nbInferraxM5RmsNorm(float[] a0, int a1, float[] a2, float a3, float[] a4, int a5);
 public static native float nbInferraxM5Dot(float[] a0, float[] a1, int a2);
 public static native int nbInferraxM5Accumulate(float[] a0, int a1, float[] a2, int a3, float a4);
 public static native int nbInferraxM5ReadStreams(float[] a0, int a1, float[] a2, int a3, int a4, float[] a5, int a6);
 public static native int nbInferraxM5WriteStreams(float[] a0, int a1, float[] a2, int a3, float[] a4, float[] a5, int a6, float a7);
 public static native int nbInferraxM5Activate(float[] a0, int a1, float a2, float[] a3, int a4);
 public static native int nbInferraxM5Route(float[] a0, int a1, float[] a2, int a3, float a4, int[] a5, float[] a6, int a7);
 public static native int nbInferraxM5Convolve(float[] a0, int a1, float[] a2, int a3, float[] a4, int a5);
 public static native float nbInferraxM5Decay(float a0, float a1, float a2);
 public static native int nbInferraxM5GatedNorm(float[] a0, int a1, float[] a2, int a3, float[] a4, int a5, int a6, float a7);
 public static native int nbInferraxM5DeltaProduct(float[] a0, int a1, float[] a2, int a3, float[] a4, int a5, float[] a6, int a7, float a8, float[] a9, int a10, float[] a11, int a12);
 public static native int nbInferraxM5KvAttend(float[] a0, int a1, float[] a2, int a3, float[] a4, int a5, int a6, float[] a7, int a8);
 public static native int nbInferraxDflash2CpuTopk(float[] a0, int a1, int a2, int[] a3, float[] a4, int a5);
 public static native long nbInferraxDflash2DepthNew(int a0);
 public static native void nbInferraxDflash2DepthDelete(long a0);
 public static native void nbInferraxDflash2DepthObserve(long a0, int a1, int a2, float a3);
 public static native float nbInferraxDflash2DepthVerifyCost(long a0, int a1);
 public static native float nbInferraxDflash2DepthRate(long a0);
 public static native int nbInferraxDflash2DepthState(long a0, float[] a1, int a2);
 public static native int nbInferraxDflash2ChooseDepth(long a0, float[] a1, int a2, int a3, float a4, float a5);
 public static native float nbInferraxDflash2ObserveVerification(float a0, float[] a1, int a2, int a3, int a4, int a5);
 public static native long nbInferraxFnv1a64(byte[] a0, int a1);
 public static native int nbInferraxDecodeBase64(String a0, byte[] a1, int a2);
 public static native int nbInferraxSmartResize(int a0, int a1, int a2, int a3, int a4, int[] a5, int a6);
 public static native int nbInferraxMropeAxisBits(int[] a0, int a1, int a2, int a3, long[] a4, int a5);
 public static native int nbInferraxUiVisibleLen(String a0);
 public static native String nbInferraxUiTruncateAnsi(String a0, int a1);
 public static native String nbInferraxUiFitAnsi(String a0, int a1);
 public static native String nbInferraxUiClockHms(long a0);
 public static native String nbInferraxUiFmtUptime(long a0);
 public static native String nbInferraxUiFmtBytes(long a0);
 public static native String nbInferraxUiFmtNum(long a0);
 public static native double nbInferraxUiComputeTokS(int a0, double a1, double a2, int a3);
 public static native int nbInferraxUiSparklineLevels(double[] a0, int a1, int a2, int[] a3, int a4);
 public static native int nbInferraxUiTermSize(int[] a0, int a1);
 public static native long nbInferraxTotalMemoryBytes();
 public static native long nbInferraxDefaultExpertCacheBytes();
 public static native int nbInferraxSuffixPrefixOverlap(String a0, String a1);
 public static native long nbInferraxSlruNew(long a0);
 public static native void nbInferraxSlruDelete(long a0);
 public static native void nbInferraxSlruInsert(long a0, long a1, long a2);
 public static native void nbInferraxSlruTouch(long a0, long a1);
 public static native void nbInferraxSlruTouchScan(long a0, long a1);
 public static native int nbInferraxSlruContains(long a0, long a1);
 public static native String nbInferraxSlruStatsJson(long a0);
 public static native long nbInferraxSurgecoreCdiv(long a0, long a1);
 public static native long nbInferraxSurgecoreKindFromCode(int a0, long a1);
 public static native int nbInferraxSurgecorePagesPerShard(int a0, int a1, int[] a2, int a3);
 public static native int nbInferraxSurgecorePutVarint(long a0, byte[] a1, int a2);
 public static native int nbInferraxVarintLen(long a0);
 public static native int nbInferraxSurgecoreNextI64(byte[] a0, int a1, int a2, long[] a3);
 public static native int nbInferraxSurgecorePageKey(long a0, long a1, int[] a2, int a3, long a4, long a5, long[] a6, int a7);
 public static native int nbInferraxSurgecoreChain(int[] a0, int a1, int a2, long a3, long a4, long[] a5, int a6);
 public static native int nbInferraxPrefillMaxSlots();
 public static native int nbInferraxPrefillOuterMax();
 public static native int nbInferraxM5BatchTokens();
 public static native int nbInferraxM5PrefillOuterMax();
 public static native int nbInferraxM5PrefillMaxSlots();
 public static native int nbInferraxQwen4BatchTokens();
 public static native int nbInferraxQwen4BatchRows();
 public static native int nbInferraxMaxRoutedRows();
 public static native int nbInferraxMaxResidentExperts();
 public static native long nbInferraxMaxImageFileBytes();
 public static native int nbInferraxDefaultMaxPixelsCap();
 public static native int nbInferraxRecordVersion();
 public static native int nbInferraxRecordMinVersion();

 public static native int nbInferraxLayoutChecked(long a0,long a1,int a2,long a3,long a4,long a5,long a6,long a7,long[] a8,float[] a9);
 public static native int nbInferraxStateValidate(int a0,int a1,int a2,int a3,int a4,int a5,int a6,int a7,float a8,float a9,int a10,int a11,int a12,int a13,float[] a14,int a15);
 public static native int nbInferraxSwigluCpu(float[] a0,int a1,int a2,float[] a3,float[] a4,int a5,float[] a6,int a7,float[] a8,int a9);
 public static native int nbInferraxSwigluValidate(long a0);
 public static native long nbInferraxDeltaLogBytes(long a0,long a1,long a2,long a3,long a4);
 public static native int nbInferraxDeltaRecordFits(long a0,long a1,long a2,long a3,long a4,long a5,long a6);
 public static native int nbInferraxQwenConvolve(float[] a0,int a1,float[] a2,int a3,int a4,float[] a5,int a6,float[] a7,int a8,float[] a9,int a10);
 public static native int nbInferraxQwenDeltaStep(float[] a0,int a1,float[] a2,int a3,float[] a4,int a5,float[] a6,int a7,float a8,float a9);
 public static native int nbInferraxQwenRotate(float[] a0,int a1,int a2,float a3,int a4);
 public static native int nbInferraxQwenSoftmaxInplace(float[] a0,int a1);
 public static native int nbInferraxQwenSplitNext(float[] a0,int a1,float[] a2,int a3,long a4,long a5,long a6,long a7,float[] a8,float[] a9,float[] a10,float[] a11);
 public static native int nbInferraxQwenIsLinear(int a0,String a1,int a2,long a3,long a4);
 public static native long nbInferraxQwenResidentSpan(long a0,long a1);
 public static native int nbInferraxQwenResidentLinearEligible(String a0,long a1,long a2,long a3,long a4,long a5,int a6);
 public static native int nbInferraxMlpNextRoutes(int[] a0,int a1,float[] a2,int[] a3,int a4,int[] a5,int[] a6,int a7);
 public static native int nbInferraxMlpCompleteTriples(int[] a0,int a1);
 public static native long nbInferraxShortconvFinishWindow(long a0,long a1,long a2,long a3);
 public static native int nbInferraxPrefillAssignSlots(int[] a0,int[] a1,float[] a2,int a3,int[] a4,int a5,int a6,int a7,int[] a8,int[] a9,float[] a10,int[] a11,int a12,int[] a13,int a14,long[] a15);
 public static native int nbInferraxPrefillGroupPlan(int a0,int a1,int a2,long a3,long a4,long a5,long[] a6);
 public static native int nbInferraxPrefillOuterSlabs(long a0,long[] a1,int a2);
 public static native long nbInferraxPrefillCaptureWindow(long a0,long a1);
 public static native int nbInferraxPrefillCaptureSlot(int[] a0,int a1,int a2);
 public static native int nbInferraxSchedulerMultimodalLcp(int[] a0,int a1,int[] a2,int a3,long[] a4,int a5,long[] a6,int a7);
 public static native int nbInferraxSchedulerTrimSnapshots(long[] a0,int a1,long a2,long[] a3,int a4);
 public static native int nbInferraxSchedulerSelectCheckpoints(long[] a0,int a1,long a2,long a3,long[] a4,int a5);
 public static native int nbInferraxSchedulerValidateOptions(long a0,long a1,long a2,int a3,long a4);
 public static native int nbInferraxLookaheadCounters(int[] a0,int a1,int[] a2,long a3,int[] a4,int a5);
 public static native void nbInferraxFreeString(long a0);
}
