package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

final class zzbnl implements zzbjf {
    final /* synthetic */ zzbnm zza;
    private final zzbmo zzb;
    private final zzcas zzc;

    public zzbnl(zzbnm zzbnm, zzbmo zzbmo, zzcas zzcas) {
        this.zza = zzbnm;
        this.zzb = zzbmo;
        this.zzc = zzcas;
    }

    public final void zza(@Nullable String str) {
        zzbmo zzbmo;
        if (str == null) {
            try {
                this.zzc.zzd(new zzbmx());
            } catch (IllegalStateException unused) {
                zzbmo = this.zzb;
            } catch (Throwable th2) {
                this.zzb.zzb();
                throw th2;
            }
        } else {
            this.zzc.zzd(new zzbmx(str));
        }
        zzbmo = this.zzb;
        zzbmo.zzb();
    }

    public final void zzb(JSONObject jSONObject) {
        zzbmo zzbmo;
        try {
            this.zzc.zzc(this.zza.zza.zza(jSONObject));
            zzbmo = this.zzb;
        } catch (IllegalStateException unused) {
            zzbmo = this.zzb;
        } catch (JSONException e10) {
            this.zzc.zzd(e10);
            zzbmo = this.zzb;
        } catch (Throwable th2) {
            this.zzb.zzb();
            throw th2;
        }
        zzbmo.zzb();
    }
}
