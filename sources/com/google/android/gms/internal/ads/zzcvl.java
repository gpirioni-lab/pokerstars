package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzcvl implements Callable {
    public final /* synthetic */ zzcvm zza;
    public final /* synthetic */ ListenableFuture zzb;

    public /* synthetic */ zzcvl(zzcvm zzcvm, ListenableFuture listenableFuture) {
        this.zza = zzcvm;
        this.zzb = listenableFuture;
    }

    public final Object call() {
        return this.zza.zza(this.zzb);
    }
}
