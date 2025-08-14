package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

public final /* synthetic */ class zzdya implements zzfxl {
    public static final /* synthetic */ zzdya zza = new zzdya();

    private /* synthetic */ zzdya() {
    }

    public final ListenableFuture zza(Object obj) {
        Throwable th2 = (ExecutionException) obj;
        if (th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return zzfye.zzg(th2);
    }
}
