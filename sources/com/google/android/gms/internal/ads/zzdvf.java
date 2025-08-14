package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzdvf implements Callable {
    public final /* synthetic */ zzdvi zza;
    public final /* synthetic */ zzbun zzb;

    public /* synthetic */ zzdvf(zzdvi zzdvi, zzbun zzbun) {
        this.zza = zzdvi;
        this.zzb = zzbun;
    }

    public final Object call() {
        return this.zza.zzc(this.zzb);
    }
}
