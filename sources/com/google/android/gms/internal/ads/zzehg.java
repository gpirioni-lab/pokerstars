package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzehg implements zzfxl {
    public final /* synthetic */ zzehh zza;
    public final /* synthetic */ zzfbe zzb;
    public final /* synthetic */ zzfbr zzc;
    public final /* synthetic */ zzedn zzd;

    public /* synthetic */ zzehg(zzehh zzehh, zzfbe zzfbe, zzfbr zzfbr, zzedn zzedn) {
        this.zza = zzehh;
        this.zzb = zzfbe;
        this.zzc = zzfbr;
        this.zzd = zzedn;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzb(this.zzb, this.zzc, this.zzd, (Throwable) obj);
    }
}
