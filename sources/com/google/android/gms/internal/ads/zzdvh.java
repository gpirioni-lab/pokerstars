package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdvh implements zzfxl {
    public final /* synthetic */ zzdvi zza;
    public final /* synthetic */ zzbun zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzdvh(zzdvi zzdvi, zzbun zzbun, int i10) {
        this.zza = zzdvi;
        this.zzb = zzbun;
        this.zzc = i10;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zza(this.zzb, this.zzc, (zzdxh) obj);
    }
}
