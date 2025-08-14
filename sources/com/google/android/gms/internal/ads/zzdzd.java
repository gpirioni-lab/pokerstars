package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final /* synthetic */ class zzdzd implements Callable {
    public final /* synthetic */ ListenableFuture zza;
    public final /* synthetic */ ListenableFuture zzb;
    public final /* synthetic */ ListenableFuture zzc;

    public /* synthetic */ zzdzd(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3) {
        this.zza = listenableFuture;
        this.zzb = listenableFuture2;
        this.zzc = listenableFuture3;
    }

    public final Object call() {
        return new zzdzn((zzeab) this.zza.get(), (JSONObject) this.zzb.get(), (zzbuq) this.zzc.get());
    }
}
