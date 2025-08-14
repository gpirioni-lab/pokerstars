package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdwc implements zzfxl {
    public final /* synthetic */ zzdwd zza;
    public final /* synthetic */ zzbun zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzdwc(zzdwd zzdwd, zzbun zzbun, int i10) {
        this.zza = zzdwd;
        this.zzb = zzbun;
        this.zzc = i10;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zza(this.zzb, this.zzc, (Throwable) obj);
    }
}
