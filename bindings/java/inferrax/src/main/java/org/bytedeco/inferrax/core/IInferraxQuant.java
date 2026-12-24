package org.bytedeco.inferrax.core;
import org.bytedeco.inferrax.quant.ActQuantMode;
/** quant.rs: QuantFormat (12, see transpiled.QuantFormat), ActQuantMode ordinals Off=0 Auto=1 Int8=2 Fp8=3 MxFp4=4. QuantMatrix lives in IInferraxQuantMatrix. */
public interface IInferraxQuant {
 int FormatCount(); String ActQuantName(int ord); int ActQuantParse(String name); int ActQuantDefault();
}
