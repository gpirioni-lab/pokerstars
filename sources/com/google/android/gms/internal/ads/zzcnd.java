package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import org.json.JSONObject;

public final class zzcnd implements zzcmt {
    private final zzdue zza;

    zzcnd(zzdue zzdue) {
        this.zza = zzdue;
    }

    public final void zza(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziP)).booleanValue()) {
                this.zza.zzm(jSONObject);
            }
        }
    }
}
