package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzclq implements Runnable {
    public final /* synthetic */ zzcls zza;
    public final /* synthetic */ Runnable zzb;

    public /* synthetic */ zzclq(zzcls zzcls, Runnable runnable) {
        this.zza = zzcls;
        this.zzb = runnable;
    }

    public final void run() {
        zzcan.zze.execute(new zzclr(this.zza, this.zzb));
    }
}
