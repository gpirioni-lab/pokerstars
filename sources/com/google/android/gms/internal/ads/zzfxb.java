package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzfxb implements Runnable {
    public final /* synthetic */ zzfxd zza;
    public final /* synthetic */ ListenableFuture zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzfxb(zzfxd zzfxd, ListenableFuture listenableFuture, int i10) {
        this.zza = zzfxd;
        this.zzb = listenableFuture;
        this.zzc = i10;
    }

    public final void run() {
        this.zza.zzw(this.zzb, this.zzc);
    }
}
