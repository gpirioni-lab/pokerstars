package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzemm implements zzesj {
    private final ListenableFuture zza;
    private final Executor zzb;

    public zzemm(ListenableFuture listenableFuture, Executor executor) {
        this.zza = listenableFuture;
        this.zzb = executor;
    }

    public final int zza() {
        return 6;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzn(this.zza, zzeml.zza, this.zzb);
    }
}
