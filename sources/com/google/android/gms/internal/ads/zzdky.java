package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdky implements zzfxl {
    public final /* synthetic */ ListenableFuture zza;

    public /* synthetic */ zzdky(ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    public final ListenableFuture zza(Object obj) {
        ListenableFuture listenableFuture = this.zza;
        if (((zzcfi) obj) != null) {
            return listenableFuture;
        }
        throw new zzehf(1, "Retrieve Web View from image ad response failed.");
    }
}
