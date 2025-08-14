package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class zzdrg {
    final /* synthetic */ zzdrh zza;
    private final Map zzb = new ConcurrentHashMap();

    @VisibleForTesting
    zzdrg(zzdrh zzdrh) {
        this.zza = zzdrh;
    }

    public final zzdrg zzb(String str, String str2) {
        this.zzb.put(str, str2);
        return this;
    }

    public final zzdrg zzc(String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.zzb.put(str, str2);
        }
        return this;
    }

    public final zzdrg zzd(zzfbe zzfbe) {
        this.zzb.put("aai", zzfbe.zzx);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgS)).booleanValue()) {
            zzc("rid", zzfbe.zzao);
        }
        return this;
    }

    public final zzdrg zze(zzfbi zzfbi) {
        this.zzb.put("gqi", zzfbi.zzb);
        return this;
    }

    public final String zzf() {
        return this.zza.zza.zzb(this.zzb);
    }

    public final void zzg() {
        this.zza.zzb.execute(new zzdrf(this));
    }

    public final void zzh() {
        this.zza.zzb.execute(new zzdre(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzi() {
        this.zza.zza.zze(this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzj() {
        this.zza.zza.zzd(this.zzb);
    }
}
