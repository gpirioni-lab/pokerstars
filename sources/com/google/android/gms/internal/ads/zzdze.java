package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzdze implements Callable {
    public final /* synthetic */ zzdzo zza;
    public final /* synthetic */ ListenableFuture zzb;
    public final /* synthetic */ ListenableFuture zzc;
    public final /* synthetic */ zzbun zzd;
    public final /* synthetic */ zzfhg zze;

    public /* synthetic */ zzdze(zzdzo zzdzo, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzbun zzbun, zzfhg zzfhg) {
        this.zza = zzdzo;
        this.zzb = listenableFuture;
        this.zzc = listenableFuture2;
        this.zzd = zzbun;
        this.zze = zzfhg;
    }

    public final Object call() {
        return this.zza.zzj(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
