package com.google.android.gms.internal.ads;

import org.json.JSONObject;

final class zzcnm implements zzcmt {
    private final zzbxh zza;

    zzcnm(zzbxh zzbxh) {
        this.zza = zzbxh;
    }

    public final void zza(JSONObject jSONObject) {
        int i10;
        long optLong = jSONObject.optLong("timestamp");
        if (jSONObject.optBoolean("npa_reset")) {
            i10 = -1;
        } else {
            i10 = jSONObject.optBoolean("npa");
        }
        this.zza.zzb(i10, optLong);
    }
}
