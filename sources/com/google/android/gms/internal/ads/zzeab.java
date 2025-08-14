package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import com.google.android.gms.ads.internal.util.zzbu;
import com.google.android.gms.common.util.IOUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public final class zzeab {
    public int zza = 0;
    public Map zzb = new HashMap();
    public String zzc = "";
    public long zzd = -1;

    public static zzeab zza(Reader reader) throws zzfbj {
        try {
            JsonReader jsonReader = new JsonReader(reader);
            HashMap hashMap = new HashMap();
            long j10 = -1;
            String str = "";
            jsonReader.beginObject();
            int i10 = 0;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if ("response".equals(nextName)) {
                    i10 = jsonReader.nextInt();
                } else if ("body".equals(nextName)) {
                    str = jsonReader.nextString();
                } else if ("latency".equals(nextName)) {
                    j10 = jsonReader.nextLong();
                } else if ("headers".equals(nextName)) {
                    hashMap = new HashMap();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        hashMap.put(jsonReader.nextName(), zzbu.zzd(jsonReader));
                    }
                    jsonReader.endObject();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            zzeab zzeab = new zzeab();
            zzeab.zza = i10;
            if (str != null) {
                zzeab.zzc = str;
            }
            zzeab.zzd = j10;
            zzeab.zzb = hashMap;
            IOUtils.closeQuietly((Closeable) reader);
            return zzeab;
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException e10) {
            throw new zzfbj("Unable to parse Response", e10);
        } catch (Throwable th2) {
            IOUtils.closeQuietly((Closeable) reader);
            throw th2;
        }
    }
}
