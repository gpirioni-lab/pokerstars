package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzcso implements zzfxl {
    public final /* synthetic */ zzcss zza;
    public final /* synthetic */ zzfya zzb;
    public final /* synthetic */ ListenableFuture zzc;

    public /* synthetic */ zzcso(zzcss zzcss, zzfya zzfya, ListenableFuture listenableFuture) {
        this.zza = zzcss;
        this.zzb = zzfya;
        this.zzc = listenableFuture;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zza(this.zzb, this.zzc, (zzcse) obj);
    }
}
