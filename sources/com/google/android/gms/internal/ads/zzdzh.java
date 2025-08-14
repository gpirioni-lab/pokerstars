package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzdzh implements Callable {
    public final /* synthetic */ ListenableFuture zza;
    public final /* synthetic */ ListenableFuture zzb;

    public /* synthetic */ zzdzh(ListenableFuture listenableFuture, ListenableFuture listenableFuture2) {
        this.zza = listenableFuture;
        this.zzb = listenableFuture2;
    }

    public final Object call() {
        ListenableFuture listenableFuture = this.zza;
        ListenableFuture listenableFuture2 = this.zzb;
        return new zzdzn((zzeab) listenableFuture.get(), ((zzdzl) listenableFuture2.get()).zzb, ((zzdzl) listenableFuture2.get()).zza);
    }
}
