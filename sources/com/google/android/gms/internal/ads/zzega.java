package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

public final class zzega implements zzedp {
    private final zzdpc zza;

    public zzega(zzdpc zzdpc) {
        this.zza = zzdpc;
    }

    @Nullable
    public final zzedq zza(String str, JSONObject jSONObject) throws zzfcf {
        return new zzedq(this.zza.zzc(str, jSONObject), new zzefj(), str);
    }
}
