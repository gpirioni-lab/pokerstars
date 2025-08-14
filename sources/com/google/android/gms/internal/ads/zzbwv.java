package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

final class zzbwv implements zzfya {
    final /* synthetic */ ListenableFuture zza;

    zzbwv(zzbww zzbww, ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    public final void zza(Throwable th2) {
        zzbww.zzc.remove(this.zza);
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Void voidR = (Void) obj;
        zzbww.zzc.remove(this.zza);
    }
}
