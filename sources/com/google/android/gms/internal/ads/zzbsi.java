package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

public final class zzbsi {
    public final boolean zza;
    public final String zzb;

    public zzbsi(boolean z10, String str) {
        this.zza = z10;
        this.zzb = str;
    }

    @Nullable
    public static zzbsi zza(JSONObject jSONObject) {
        return new zzbsi(jSONObject.optBoolean("enable_prewarming", false), jSONObject.optString("prefetch_url", ""));
    }
}
