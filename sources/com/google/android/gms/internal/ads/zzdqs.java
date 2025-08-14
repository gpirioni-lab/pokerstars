package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;

public final class zzdqs implements zzczd, zzcxw, zzcwl {
    private final zzdrc zza;
    private final zzdrm zzb;

    public zzdqs(zzdrc zzdrc, zzdrm zzdrm) {
        this.zza = zzdrc;
        this.zzb = zzdrm;
    }

    public final void zzbF(zze zze) {
        this.zza.zza().put("action", "ftl");
        this.zza.zza().put("ftl", String.valueOf(zze.zza));
        this.zza.zza().put("ed", zze.zzc);
        this.zzb.zze(this.zza.zza());
    }

    public final void zzbr(zzbun zzbun) {
        this.zza.zzc(zzbun.zza);
    }

    public final void zzbs(zzfbr zzfbr) {
        this.zza.zzb(zzfbr);
    }

    public final void zzr() {
        this.zza.zza().put("action", "loaded");
        this.zzb.zze(this.zza.zza());
    }
}
