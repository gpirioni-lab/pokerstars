package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzesl implements Callable {
    public final /* synthetic */ List zza;
    public final /* synthetic */ Object zzb;

    public /* synthetic */ zzesl(List list, Object obj) {
        this.zza = list;
        this.zzb = obj;
    }

    public final Object call() {
        List<ListenableFuture> list = this.zza;
        Object obj = this.zzb;
        for (ListenableFuture listenableFuture : list) {
            zzesi zzesi = (zzesi) listenableFuture.get();
            if (zzesi != null) {
                zzesi.zzj(obj);
            }
        }
        return obj;
    }
}
