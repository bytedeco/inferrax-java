package org.bytedeco.inferrax.core;
import org.json.JSONObject;
public abstract class AbstractInferraxCheckpoint implements IInferraxCheckpoint {
 public final boolean HasMistral5Mtp(){
   try{ JSONObject t=new JSONObject(TextJson()); JSONObject cfg=new JSONObject(ConfigJson());
     String mt=t.optString("model_type",cfg.optString("model_type",""));
     return "mistral_large5".equals(mt)&&Has("language_model.mtp.eagle_linear.weight")&&Has("language_model.mtp.layers.0.self_attn.qkv_proj.weight");
   }catch(Throwable e){ return false; }
 }

 public final String ConfigModelType(){
   try{ JSONObject tt=new JSONObject(TextJson()); String mt=tt.optString("model_type",""); if(!mt.isEmpty()) return mt; }catch(Throwable ignored){}
   try{ return new JSONObject(ConfigJson()).optString("model_type",""); }catch(Throwable e){ return ""; }
 }
}
