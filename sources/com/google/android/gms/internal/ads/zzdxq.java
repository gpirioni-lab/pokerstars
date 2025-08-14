package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdxq implements zzfxl {
    public final /* synthetic */ zzdxs zza;
    public final /* synthetic */ zzdxr zzb;
    public final /* synthetic */ zzbun zzc;
    public final /* synthetic */ zzfxl zzd;

    public /* synthetic */ zzdxq(zzdxs zzdxs, zzdxr zzdxr, zzbun zzbun, zzfxl zzfxl) {
        this.zza = zzdxs;
        this.zzb = zzdxr;
        this.zzc = zzbun;
        this.zzd = zzfxl;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, this.zzc, this.zzd, (zzdxh) obj);
    }
}
