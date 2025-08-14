package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzcrj implements Runnable {
    public final /* synthetic */ zzcrk zza;
    public final /* synthetic */ Runnable zzb;

    public /* synthetic */ zzcrj(zzcrk zzcrk, Runnable runnable) {
        this.zza = zzcrk;
        this.zzb = runnable;
    }

    public final void run() {
        this.zza.zzk(this.zzb);
    }
}
