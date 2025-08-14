package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class zzehv implements zzedp {
    private final Map zza = new HashMap();
    private final zzdpc zzb;

    public zzehv(zzdpc zzdpc) {
        this.zzb = zzdpc;
    }

    @Nullable
    public final zzedq zza(String str, JSONObject jSONObject) throws zzfcf {
        zzedq zzedq;
        synchronized (this) {
            zzedq = (zzedq) this.zza.get(str);
            if (zzedq == null) {
                zzedq = new zzedq(this.zzb.zzc(str, jSONObject), new zzefk(), str);
                this.zza.put(str, zzedq);
            }
        }
        return zzedq;
    }
}
