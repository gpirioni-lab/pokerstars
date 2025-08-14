package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

public final class zzcmq {
    private final Map zza;
    private final Map zzb;

    zzcmq(Map map, Map map2) {
        this.zza = map;
        this.zzb = map2;
    }

    public final void zza(zzfbr zzfbr) throws Exception {
        for (zzfbp zzfbp : zzfbr.zzb.zzc) {
            if (this.zza.containsKey(zzfbp.zza)) {
                ((zzcmt) this.zza.get(zzfbp.zza)).zza(zzfbp.zzb);
            } else if (this.zzb.containsKey(zzfbp.zza)) {
                zzcms zzcms = (zzcms) this.zzb.get(zzfbp.zza);
                JSONObject jSONObject = zzfbp.zzb;
                HashMap hashMap = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String optString = jSONObject.optString(next);
                    if (optString != null) {
                        hashMap.put(next, optString);
                    }
                }
                zzcms.zza(hashMap);
            }
        }
    }
}
