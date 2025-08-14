package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final class zzdyi {
    private final zzfyo zza;
    private final zzdyd zzb;
    private final zzfge zzc;

    zzdyi(zzfyo zzfyo, zzdyd zzdyd, zzfge zzfge) {
        this.zza = zzfyo;
        this.zzb = zzdyd;
        this.zzc = zzfge;
    }

    public final ListenableFuture zza(zzbun zzbun) {
        return zzfye.zzm(this.zzc.zzb(zzffy.GMS_SIGNALS, zzfye.zzm(zzfye.zzh((Object) null), new zzdyf(zzbun), this.zza)).zzf(new zzdyg(this.zzb)).zza(), new zzdyh(this, zzbun), this.zza);
    }
}
