package org.bytedeco.inferrax.core;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.bytedeco.inferrax.checkpoint.Checkpoint;
import org.bytedeco.inferrax.checkpoint.Entry;
import org.bytedeco.inferrax.linear.Linear;
import org.bytedeco.inferrax.QuantFormat;
import org.json.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
public final class ReplicaCheckpoint extends org.bytedeco.inferrax.core.AbstractInferraxCheckpoint {
 private record Entry(String dtype,long[] shape,int shard,long start,long end){}
 private record Loc(int shard,long start,long end){}
 private static final class MatrixView{int rows,width,count=1;String dtype;Loc data;int bits,group;String affineDtype;Loc scalesLoc,biasLoc;QuantFormat nativeFmt;Loc nativeScales;float nativeTs;boolean hasAffine,hasNative;}
 private record Key(String base,int expert){}
 private final JSONObject config; private final List<Integer> eos=new ArrayList<>();
 private final List<byte[]> files=new ArrayList<>(); private final List<Entry> entries=new ArrayList<>();
 private final Map<String,Integer> index=new HashMap<>(); private final List<String> names=new ArrayList<>();
 private long expertBudget=0,expertReserved=0; private final long[] st=new long[5];
 private final Map<Key,byte[]> expertCache=new HashMap<>(); private final Map<Key,Integer> segOf=new HashMap<>(); private final Map<Key,Boolean> delivered=new HashMap<>();
 private final Deque<Key> q0=new ArrayDeque<>(),q1=new ArrayDeque<>();
 private long sharedBudget=0,sharedUsed=0; private final Map<String,Long> cachedProj=new HashMap<>();
 private boolean kvFp16=false,quantLmHead=false; private int targetQuantOrd=-1; private int actQuantOrd=1;
 private ReplicaCheckpoint(JSONObject c){config=c;}
 private static JSONObject readJson(Path p)throws IOException{byte[] b=Files.readAllBytes(p);if(b.length>(64<<20))throw new IllegalArgumentException("oversized metadata: "+p);return new JSONObject(new String(b,StandardCharsets.UTF_8));}
 public static ReplicaCheckpoint Open(Path dir)throws IOException{ return open(dir); }
 public static ReplicaCheckpoint open(Path dir)throws IOException{
  JSONObject cfg=readJson(dir.resolve("config.json"));
  Map<String,String> mapping=new HashMap<>(); Set<String> filesSet=new TreeSet<>();
  Path idx=dir.resolve("model.safetensors.index.json");
  if(Files.exists(idx)){JSONObject o=readJson(idx);JSONObject wm=o.getJSONObject("weight_map");if(wm.length()==0)throw new IllegalArgumentException("missing or empty SafeTensors weight_map");
   for(String t:JSONObject.getNames(wm)){String f=wm.getString(t);Path fp=Path.of(f);if(fp.getNameCount()!=1||!f.endsWith(".safetensors"))throw new IllegalArgumentException("invalid shard name: "+f);mapping.put(t,f);filesSet.add(f);}}
  else filesSet.add("model.safetensors");
  ReplicaCheckpoint ck=new ReplicaCheckpoint(cfg);
  for(String f:filesSet){Path path=dir.resolve(f);byte[] bytes=Files.readAllBytes(path);if(bytes.length<8)throw new IllegalArgumentException("not a regular SafeTensors file: "+f);
   int before=ck.names.size();ck.parseShard(bytes,ck.files.size());
   if(!mapping.isEmpty())for(int i=before;i<ck.names.size();i++){String n=ck.names.get(i);if(!f.equals(mapping.get(n)))throw new IllegalArgumentException("unexpected tensor "+n+" in "+f);}
   ck.files.add(bytes);}
  if(ck.entries.isEmpty()||(!mapping.isEmpty()&&mapping.size()!=ck.entries.size()))throw new IllegalArgumentException("missing tensor(s) in SafeTensors checkpoint");
  JSONObject gen=Files.exists(dir.resolve("generation_config.json"))?readJson(dir.resolve("generation_config.json")):new JSONObject();
  Object node=null; if(gen.has("eos_token_id")&&!gen.isNull("eos_token_id"))node=gen.get("eos_token_id"); else if(cfg.has("eos_token_id")&&!cfg.isNull("eos_token_id"))node=cfg.get("eos_token_id"); else if(cfg.has("text_config")&&cfg.getJSONObject("text_config").has("eos_token_id"))node=cfg.getJSONObject("text_config").get("eos_token_id");
  if(node instanceof JSONArray a)for(int i=0;i<a.length();i++)ck.eos.add(a.getInt(i)); else if(node!=null)ck.eos.add(((Number)node).intValue());
  return ck;
 }
 private void parseShard(byte[] bytes,int shard){
  long n=0;for(int i=0;i<8;i++)n|=(bytes[i]&255L)<<(8*i); if(n==0||n>100_000_000)throw new IllegalArgumentException("invalid header length "+n);
  int hlen=(int)n;if(8+hlen>bytes.length)throw new IllegalArgumentException("truncated safetensors header");
  JSONObject hdr=new JSONObject(new String(bytes,8,hlen,StandardCharsets.UTF_8));
  List<String> keys=new ArrayList<>();for(String k:JSONObject.getNames(hdr))if(!k.equals("__metadata__"))keys.add(k);
  keys.sort(Comparator.comparingLong(k->{JSONArray o=hdr.getJSONObject(k).optJSONArray("data_offsets");return o!=null&&o.length()>0?o.getLong(0):0;}));
  for(String name:keys){JSONObject v=hdr.getJSONObject(name);String dt=v.getString("dtype");JSONArray sh=v.optJSONArray("shape");long[] shape=new long[sh==null?0:sh.length()];for(int i=0;i<shape.length;i++)shape[i]=sh.getLong(i);
   JSONArray off=v.getJSONArray("data_offsets");long s=8L+hlen+off.getLong(0),e=8L+hlen+off.getLong(1);if(e>bytes.length)throw new IllegalArgumentException("tensor "+name+" exceeds shard");
   if(index.containsKey(name))throw new IllegalArgumentException("duplicate tensor "+name);index.put(name,entries.size());names.add(name);entries.add(new Entry(dt,shape,shard,s,e));}
 }
 private Entry entry(String n){Integer i=index.get(n);if(i==null)throw new IllegalArgumentException("missing tensor "+n);return entries.get(i);}
 private byte[] data(Entry e){return Arrays.copyOfRange(files.get(e.shard()),(int)e.start(),(int)e.end());}
 private Loc loc(Entry e){return new Loc(e.shard(),e.start(),e.end());}
 private byte[] slice(Loc l){byte[] f=files.get(l.shard());return Arrays.copyOfRange(f,(int)l.start(),(int)l.end());}
 private JSONObject findObj(JSONObject t,String base){ if(t==null)return null; String[] cand={base, base.startsWith("language_model.")?base.substring(15):"language_model."+base}; for(String c:cand)if(t.has(c)&&t.get(c)instanceof JSONObject o)return o; return null;}
 private JSONObject[] quantSpec(String base){JSONObject def=config.has("quantization")?config.optJSONObject("quantization"):config.optJSONObject("quantization_config"); if(def==null)def=new JSONObject(); JSONObject spec=findObj(def,base); if(spec==null&&config.has("quantization_config"))spec=findObj(config.getJSONObject("quantization_config"),base); if(spec==null)spec=def; return new JSONObject[]{def,spec};}
 private MatrixView matrixEntry(Entry t,String base,Integer expert){
  int count,index=0; long rows,cols;
  if(t.shape().length==2&&expert==null){count=1;rows=t.shape()[0];cols=t.shape()[1];}
  else if(t.shape().length==3&&expert!=null&&expert>=0&&expert<t.shape()[0]){count=(int)t.shape()[0];index=expert;rows=t.shape()[1];cols=t.shape()[2];}
  else throw new IllegalArgumentException(base+": invalid shape "+Arrays.toString(t.shape())+" for expert "+expert);
  if(rows<=0||cols<=0||cols>1048576)throw new IllegalArgumentException("invalid matrix size for "+base+": "+Arrays.toString(t.shape()));
  MatrixView m=new MatrixView();m.rows=(int)rows;m.width=(int)cols;m.dtype=t.dtype();long len=t.end()-t.start(),sz=len/count;m.data=new Loc(t.shard(),t.start()+index*sz,t.start()+(index+1)*sz);m.count=count;
  if(t.dtype().equals("F16")||t.dtype().equals("BF16")||t.dtype().equals("F32"))return m;
  if(t.dtype().equals("U32")||t.dtype().equals("U8")){MatrixView nv=tryNative(base,t,(int)cols);if(nv!=null)return nv;}
  if(!t.dtype().equals("U32"))throw new IllegalArgumentException("unsupported weight dtype "+t.dtype()+" for "+base);
  // affine
  JSONObject[] ds=quantSpec(base);JSONObject def=ds[0],spec=ds[1];
  int bits=spec.has("bits")?spec.getInt("bits"):def.optInt("bits",0); int group=spec.has("group_size")?spec.getInt("group_size"):def.optInt("group_size",0);
  String mode=spec.has("mode")&&!spec.isNull("mode")?spec.getString("mode"):(def.has("mode")&&!def.isNull("mode")?def.getString("mode"):null);
  if(!Set.of(2,3,4,5,6,8).contains(bits)||!Set.of(32,64,128).contains(group)||(mode!=null&&!mode.equals("affine"))||((cols*32)%((long)bits*group)!=0))throw new IllegalArgumentException("unsupported quantization or packed width for "+base+": bits="+bits+", group="+group+", mode="+mode);
  Entry se=entry(base+".scales"),be=entry(base+".biases"); long[] exp=t.shape().clone();exp[exp.length-1]=cols*32/bits/group;
  if(!Arrays.equals(se.shape(),exp)||!Arrays.equals(be.shape(),exp)||!se.dtype().equals(be.dtype())||!Set.of("F16","BF16","F32").contains(se.dtype()))throw new IllegalArgumentException("invalid scales/biases for "+base);
  m.width=(int)(cols*32/bits);m.bits=bits;m.group=group;m.affineDtype=se.dtype();m.scalesLoc=loc(se);m.biasLoc=loc(be);m.hasAffine=true;return m;
 }
 private MatrixView tryNative(String base,Entry t,int rawCols){
  JSONObject[] ds=quantSpec(base);JSONObject def=ds[0],spec=ds[1];
  String mode=spec.has("mode")&&!spec.isNull("mode")?spec.getString("mode"):(def.has("mode")&&!def.isNull("mode")?def.getString("mode"):null);
  if(mode==null)return null; QuantFormat fmt; switch(mode){case "nvfp4": fmt=QuantFormat.NVFP4; break; case "mxfp4": fmt=QuantFormat.MXFP4; break; case "mxfp8": fmt=QuantFormat.MXFP8; break; default: return null;}
  int bpe=t.dtype().equals("U32")?4:t.dtype().equals("U8")?1:0; if(bpe==0)return null;
  int cols=(fmt==QuantFormat.MXFP8)?rawCols*bpe:rawCols*bpe*2;
  Entry se=entry(base+".scales");int group=fmt==QuantFormat.NVFP4?16:32;long[] exp=t.shape().clone();exp[exp.length-1]=cols/group;
  if(!Arrays.equals(se.shape(),exp)||!se.dtype().equals("U8"))throw new IllegalArgumentException("invalid "+mode+" scales for "+base);
  float ts=1f;
  if(fmt==QuantFormat.NVFP4)for(String suf:new String[]{"tensor_scale","weight_scale_2","global_scale"}){try{Entry e=entry(base+"."+suf);float[] v=floatsOf(e.dtype(),data(e));if(v.length>0&&v[0]>0&&Float.isFinite(v[0])){ts=v[0];break;}}catch(Exception ignored){}}
  MatrixView m=new MatrixView();m.rows=(int)t.shape()[t.shape().length-2];m.dtype=t.dtype();int cnt=m.rows>0&&t.shape().length==3?(int)t.shape()[0]:1;m.count=cnt;
  // data loc handled by caller recompute: replicate width only; data set below in matrixEntry path is lost, so recompute here for 2D/3D non-expert case
  long len=t.end()-t.start(); // expert handled before tryNative in Rust via part(); here width only, data replaced in matrixEntry caller
  m.width=(fmt==QuantFormat.MXFP8)?rawCols*(t.dtype().equals("U32")?4:1):rawCols*(t.dtype().equals("U32")?8:2);
  m.hasNative=true;m.nativeFmt=fmt;m.nativeScales=loc(se);m.nativeTs=ts;m.data=new Loc(t.shard(),t.start(),t.end());
  return m;
 }
 private float[] floatsOf(String dtype,byte[] bytes){
  if(bytes.length>(64<<20))throw new IllegalArgumentException("oversized auxiliary tensor; use a projection or row lookup");
  float[] r;
  if(dtype.equals("F32")){r=new float[bytes.length/4];for(int i=0;i<r.length;i++)r[i]=Float.intBitsToFloat(le32(bytes,i*4));}
  else if(dtype.equals("BF16")){r=new float[bytes.length/2];for(int i=0;i<r.length;i++)r[i]=ReplicaCodecs.Bf16ToF32(le16(bytes,i*2));}
  else if(dtype.equals("F16")){r=new float[bytes.length/2];for(int i=0;i<r.length;i++)r[i]=ReplicaCodecs.F16ToF32(le16(bytes,i*2));}
  else throw new IllegalArgumentException("expected float tensor, found "+dtype);
  for(float v:r)if(!Float.isFinite(v))throw new IllegalArgumentException("non-finite checkpoint values"); return r;
 }
 private static int le16(byte[]b,int o){return (b[o]&255)|((b[o+1]&255)<<8);}
 private static int le32(byte[]b,int o){return (b[o]&255)|((b[o+1]&255)<<8)|((b[o+2]&255)<<16)|((b[o+3]&255)<<24);}
 private byte[] rowBytes(byte[] bytes,int rows,int row){int stride=rows==0?0:bytes.length/rows;return Arrays.copyOfRange(bytes,row*stride,(row+1)*stride);}
 private float[] rowOf(MatrixView m,String base,int row){
  if(row>=m.rows)throw new IllegalArgumentException("row "+row+" outside "+base+" ("+m.rows+" rows)");
  byte[] bytes=rowBytes(slice(m.data),m.rows,row); float[] out;
  if(m.hasNative){
   // full-matrix dequant for this expert part (2D case identical to Rust) - reconstruct via raw planes on slice
   byte[] scales=slice(m.nativeScales); byte[] data=slice(m.data);
   ReplicaQuantMatrix qm=ReplicaQuantMatrix.FromRawPlanes(m.nativeFmt,m.rows,m.width,data,scales,m.nativeTs);
   float[] all=qm.Dequantize(); return Arrays.copyOfRange(all,row*m.width,(row+1)*m.width);
  }
  if(m.hasAffine){
   int bits=m.bits,group=m.group;
   if(bits==4&&group==64&&m.affineDtype.equals("BF16")&&m.width%64==0){
    byte[] sb=rowBytes(slice(m.scalesLoc),m.rows,row),bb=rowBytes(slice(m.biasLoc),m.rows,row);out=new float[m.width];
    for(int g=0;g<m.width/64;g++){float s=ReplicaCodecs.Bf16ToF32(le16(sb,2*g)),bias=ReplicaCodecs.Bf16ToF32(le16(bb,2*g));if(!Float.isFinite(s)||!Float.isFinite(bias)||!Float.isFinite(15f*s+bias))throw new IllegalArgumentException("non-finite checkpoint values");for(int j=0;j<64;j+=2){int by=bytes[g*32+j/2]&255;out[g*64+j]=(by&15)*s+bias;out[g*64+j+1]=((by>>>4)&15)*s+bias;}}
   }else if(bits==8&&group==64&&m.affineDtype.equals("BF16")&&m.width%64==0){
    byte[] sb=rowBytes(slice(m.scalesLoc),m.rows,row),bb=rowBytes(slice(m.biasLoc),m.rows,row);out=new float[m.width];
    for(int g=0;g<m.width/64;g++){float s=ReplicaCodecs.Bf16ToF32(le16(sb,2*g)),bias=ReplicaCodecs.Bf16ToF32(le16(bb,2*g));if(!Float.isFinite(s)||!Float.isFinite(bias)||!Float.isFinite(255f*s+bias))throw new IllegalArgumentException("non-finite checkpoint values");for(int j=0;j<64;j++)out[g*64+j]=(bytes[g*64+j]&255)*s+bias;}
   }else{
    float[] scales=floatsOf(m.affineDtype,rowBytes(slice(m.scalesLoc),m.rows,row));float[] biases=floatsOf(m.affineDtype,rowBytes(slice(m.biasLoc),m.rows,row));out=new float[m.width];int mask=(1<<bits)-1;
    for(int i=0;i<m.width;i++){int bit=i*bits,pos=bit/8;int pair=(bytes[pos]&255)|((pos+1<bytes.length?bytes[pos+1]&255:0)<<8);int code=(pair>>>(bit%8))&mask;out[i]=code*scales[i/group]+biases[i/group];}
   }
  }else out=floatsOf(m.dtype,bytes);
  for(float v:out)if(!Float.isFinite(v))throw new IllegalArgumentException("non-finite embedding row "+row+" in "+base); return out;
 }
 private float[] linearOf(String base,float[] x){
  Entry t=entry(base+".weight");MatrixView m=withDataPart(matrixEntryRaw(t,base,null),t,base,null);
  if(x.length!=m.width)throw new IllegalArgumentException(base+": expected width "+m.width+", got "+x.length);
  float[] y=new float[m.rows];for(int r=0;r<m.rows;r++){float[] row=rowOf(m,base,r);float s=0;for(int c=0;c<m.width;c++)s+=row[c]*x[c];y[r]=s;}
  if(sharedBudget>0&&!base.contains(".experts.")&&!cachedProj.containsKey(base)){
   long blen=m.data.end()-m.data.start()+(m.hasAffine?(m.scalesLoc.end()-m.scalesLoc.start())+(m.biasLoc.end()-m.biasLoc.start()):0);
   if(blen>0){long total; if(m.hasAffine){long so=alignUp(m.data.end()-m.data.start(),256);long bo=so+alignUp(m.scalesLoc.end()-m.scalesLoc.start(),256);total=bo+(m.biasLoc.end()-m.biasLoc.start());}else total=blen;
    if(total<=sharedBudget-sharedUsed)cachedProj.put(base,total);}}
  return y;
 }
 private MatrixView matrixEntryRaw(Entry t,String base,Integer expert){return matrixEntry(t,base,expert);}
 private MatrixView withDataPart(MatrixView m,Entry t,String base,Integer expert){
  // matrixEntry already sets data part for dense/affine; for native 3D expert it is full - adjust
  if(m.hasNative&&expert!=null){long len=t.end()-t.start(),sz=len/m.count;m.data=new Loc(t.shard(),t.start()+expert*sz,t.start()+(expert+1)*sz);}
  return m;}
 private static long alignUp(long n,long a){return (n+a-1)/a*a;}
 private void rebuildShared(){sharedUsed=0;for(long v:cachedProj.values())sharedUsed+=v;}
 // ---------- public API (mirrors Checkpoint) ----------
 public String Summary(){JSONObject cfg=config.has("text_config")&&config.get("text_config")instanceof JSONObject?config.getJSONObject("text_config"):config;JSONObject q=config.optJSONObject("quantization");String bits=q!=null&&q.has("bits")?String.valueOf(q.get("bits")):"null";String grp=q!=null&&q.has("group_size")?String.valueOf(q.get("group_size")):"null";return "model_type="+config.optString("model_type","unknown")+" text="+cfg.optString("model_type","unknown")+" layers="+cfg.opt("num_hidden_layers")+" width="+cfg.opt("hidden_size")+" shards="+files.size()+" tensors="+entries.size()+" bits="+bits+" group="+grp;}
 public String TensorsJson(){JSONArray a=new JSONArray();for(String n:names){Entry e=entry(n);JSONArray row=new JSONArray();row.put(n);row.put(e.dtype());JSONArray sh=new JSONArray();for(long v:e.shape())sh.put(v);row.put(sh);a.put(row);}return a.toString();}
 public String ConfigJson(){return config.toString();}
 public String EosJson(){JSONArray a=new JSONArray();for(int t:eos)a.put(t);return a.toString();}
 public boolean Has(String n){return index.containsKey(n);}
 public String ShapeJson(String n){JSONArray a=new JSONArray();for(long v:entry(n).shape())a.put(v);return a.toString();}
 public boolean IsEos(int t){return eos.contains(t);}
 public long[] MatrixDims(String base,int expert){Entry t=entry(base+".weight");MatrixView m=matrixEntryRaw(t,base,expert<0?null:expert);return new long[]{m.rows,m.width};}
 public float[] Row(String base,int row){Entry t=entry(base+".weight");MatrixView m=withDataPart(matrixEntryRaw(t,base,null),t,base,null);return rowOf(m,base,row);}
 public float[] Linear(String base,float[] x){float[] y=linearOf(base,x);rebuildShared();return y;}
 public void SetSharedCacheBytes(long b){if(sharedUsed!=0)cachedProj.clear();sharedBudget=Math.max(0,b);sharedUsed=0;}
 public long SharedCacheBytes(){return sharedUsed;}
 public void SetExpertCacheBytes(long b){expertBudget=Math.max(0,b);if(b==0){expertCache.clear();expertReserved=0;q0.clear();q1.clear();segOf.clear();delivered.clear();}}
 public int PrefetchExpert(String base,int expert){expertSchedule(base,expert);return 0;}
 public float[] ExpertLinear(String base,int expert,float[] x){
  try{expertSchedule(base,expert);}catch(Exception ignored){} expertGet(base,expert,false);
  Entry t=entry(base+".weight");MatrixView m=withDataPart(matrixEntryRaw(t,base,expert),t,base,expert);
  if(x.length!=m.width)throw new IllegalArgumentException(base+" expert "+expert+": expected width "+m.width+", got "+x.length);
  float[] y=new float[m.rows];for(int r=0;r<m.rows;r++){float[] row=rowOf(m,base,r);float s=0;for(int c=0;c<m.width;c++)s+=row[c]*x[c];y[r]=s;}return y;}
 public String ExpertStatsJson(){JSONObject o=new JSONObject();o.put("hits",st[0]);o.put("misses",st[1]);o.put("bytes_read",st[2]);o.put("evictions",st[3]);o.put("resident_bytes",st[4]);return o.toString();}
 // SLRU port
 private void unlink(Key k){if(segOf.getOrDefault(k,0)==1)q1.remove(k);else q0.remove(k);}
 private void append(Key k){if(segOf.getOrDefault(k,0)==1)q1.addLast(k);else q0.addLast(k);}
 private long slruBytes(Deque<Key> q){long s=0;for(Key k:q){byte[] v=expertCache.get(k);if(v!=null)s+=v.length;}return s;}
 private void touch(Key key){
  int seg=segOf.getOrDefault(key,0);boolean del=delivered.getOrDefault(key,false);
  if(del&&seg==1){st[0]++;if(!q1.isEmpty()&&q1.peekLast().equals(key))return;unlink(key);segOf.put(key,1);append(key);return;}
  unlink(key);if(del){st[0]++;segOf.put(key,1);} delivered.put(key,true);append(key);
  long target=expertBudget-expertBudget/4;
  while(slruBytes(q1)>target&&q1.size()>1){Key dem=q1.pollFirst();segOf.put(dem,0);append(dem);}
 }
 private byte[] payload(String base,int expert){
  Entry t=entry(base+".weight");MatrixView m=withDataPart(matrixEntryRaw(t,base,expert),t,base,expert);
  byte[] out=slice(m.data);
  if(m.hasAffine){out=concat(out,slice(m.scalesLoc));out=concat(out,slice(m.biasLoc));}
  if(m.hasNative)out=concat(out,slice(m.nativeScales)); return out;
 }
 private static byte[] concat(byte[] a,byte[] b){byte[] r=Arrays.copyOf(a,a.length+b.length);System.arraycopy(b,0,r,a.length,b.length);return r;}
 private int expertSchedule(String base,int expert){Key k=new Key(base,expert);if(expertCache.containsKey(k))return 1;return expertGet(base,expert,false);}
 private int expertGet(String base,int expert,boolean scan){
  Key key=new Key(base,expert);
  if(!expertCache.containsKey(key)){
   if(expertBudget==0)return 0; byte[] p=payload(base,expert);long bytes=p.length;st[1]++;
   if(bytes==0||bytes>expertBudget)return 0;
   while(expertReserved+bytes>expertBudget){Key v=!q0.isEmpty()?q0.peekFirst():q1.peekFirst();if(v==null)break;unlink(v);byte[] rem=expertCache.remove(v);if(rem!=null){st[4]=Math.max(0,st[4]-rem.length);expertReserved=Math.max(0,expertReserved-rem.length);}st[3]++;}
   if(expertReserved+bytes>expertBudget)return 0; st[2]+=bytes;st[4]+=bytes;expertReserved+=bytes;expertCache.put(key,p);segOf.put(key,0);delivered.put(key,false);append(key);return 1;
  }
  if(scan){int seg=segOf.getOrDefault(key,0);boolean del=delivered.getOrDefault(key,false);if(del)st[0]++;if(seg==1){delivered.put(key,true);if(!q1.isEmpty()&&q1.peekLast().equals(key))return 1;unlink(key);segOf.put(key,1);append(key);return 1;}long nb=expertCache.get(key).length;long target=expertBudget-expertBudget/4;unlink(key);delivered.put(key,true);if(slruBytes(q1)+nb<=target)segOf.put(key,1);append(key);return 1;}
  touch(key);return 1;
 }
 public String TextJson(){ JSONObject c=config; if(c.has("text_config")&&c.get("text_config") instanceof JSONObject) return c.getJSONObject("text_config").toString(); return c.toString(); }
 public void SetKvFp16(boolean e){kvFp16=e;}
 public boolean KvFp16(){return kvFp16;}
 public void SetTargetQuant(int ord){targetQuantOrd=ord;}
 public int TargetQuant(){return targetQuantOrd;}
 public boolean HasTargetQuant(){return targetQuantOrd>=0;}
 public void SetQuantLmHead(boolean e){quantLmHead=e;}
 public boolean QuantLmHead(){return quantLmHead;}
 public void SetActQuant(int ord){actQuantOrd=ord;}
 public int ActQuant(){return actQuantOrd;}
 public String MemoryStatsJson(){ long rss=0; try{ for(String ln:Files.readAllLines(Path.of("/proc/self/status"))){ if(ln.startsWith("VmRSS:")){ rss=Long.parseLong(ln.split("\\s+")[1])*1024L; break; } } }catch(Throwable ignored){} Runtime rt=Runtime.getRuntime(); JSONObject o=new JSONObject(); o.put("phys_footprint_bytes",rt.totalMemory()-rt.freeMemory()); o.put("phys_footprint_peak_bytes",0); o.put("rss_peak_bytes",rss); o.put("metal_allocated_bytes",0); return o.toString(); }
 @Override public void Close(){files.clear();} public void close(){Close();}
}
