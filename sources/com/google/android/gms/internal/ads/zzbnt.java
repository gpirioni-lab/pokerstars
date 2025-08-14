package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

final class zzbnt implements zzbjf {
    final /* synthetic */ zzbnu zza;
    private final zzcas zzb;

    public zzbnt(zzbnu zzbnu, zzcas zzcas) {
        this.zza = zzbnu;
        this.zzb = zzcas;
    }

    public final void zza(@Nullable String str) {
        if (str == null) {
            try {
                this.zzb.zzd(new zzbmx());
            } catch (IllegalStateException unused) {
            }
        } else {
            this.zzb.zzd(new zzbmx(str));
        }
    }

    public final void zzb(JSONObject jSONObject) {
        try {
            this.zzb.zzc(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e10) {
            this.zzb.zzd(e10);
        }
    }
}
