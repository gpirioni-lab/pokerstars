package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdla implements zzfxl {
    public final /* synthetic */ ListenableFuture zza;

    public /* synthetic */ zzdla(ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    public final ListenableFuture zza(Object obj) {
        return obj != null ? this.zza : zzfye.zzg(new zzehf(1, "Retrieve required value in native ad response failed."));
    }
}
