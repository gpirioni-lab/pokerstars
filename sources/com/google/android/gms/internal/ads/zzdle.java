package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdle implements zzfxl {
    public final /* synthetic */ ListenableFuture zza;

    public /* synthetic */ zzdle(ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    public final ListenableFuture zza(Object obj) {
        ListenableFuture listenableFuture = this.zza;
        zzcfi zzcfi = (zzcfi) obj;
        if (zzcfi != null && zzcfi.zzq() != null) {
            return listenableFuture;
        }
        throw new zzehf(1, "Retrieve video view in html5 ad response failed.");
    }
}
