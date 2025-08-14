package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzcpj implements zzgyt {
    private final zzgzg zza;

    public zzcpj(zzgzg zzgzg) {
        this.zza = zzgzg;
    }

    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        try {
            return new JSONObject(((zzcsu) this.zza).zza().zzA);
        } catch (JSONException unused) {
            return null;
        }
    }
}
