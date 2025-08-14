package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;

public final /* synthetic */ class zzaww implements Runnable {
    public final /* synthetic */ zzcas zza;
    public final /* synthetic */ Future zzb;

    public /* synthetic */ zzaww(zzcas zzcas, Future future) {
        this.zza = zzcas;
        this.zzb = future;
    }

    public final void run() {
        zzcas zzcas = this.zza;
        Future future = this.zzb;
        if (zzcas.isCancelled()) {
            future.cancel(true);
        }
    }
}
