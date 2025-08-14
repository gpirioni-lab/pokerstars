package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdxc implements zzfxl {
    public final /* synthetic */ zzgzg zza;
    public final /* synthetic */ zzbun zzb;

    public /* synthetic */ zzdxc(zzgzg zzgzg, zzbun zzbun) {
        this.zza = zzgzg;
        this.zzb = zzbun;
    }

    public final ListenableFuture zza(Object obj) {
        zzgzg zzgzg = this.zza;
        zzdve zzdve = (zzdve) obj;
        return ((zzdxg) zzgzg.zzb()).zzb(this.zzb);
    }
}
