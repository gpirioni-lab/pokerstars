package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzehw implements zzfxl {
    public final /* synthetic */ zzeid zza;
    public final /* synthetic */ zzfbe zzb;
    public final /* synthetic */ zzfbr zzc;
    public final /* synthetic */ zzdoq zzd;

    public /* synthetic */ zzehw(zzeid zzeid, zzfbe zzfbe, zzfbr zzfbr, zzdoq zzdoq) {
        this.zza = zzeid;
        this.zzb = zzfbe;
        this.zzc = zzfbr;
        this.zzd = zzdoq;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, this.zzc, this.zzd, obj);
    }
}
