package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzclr implements Runnable {
    public final /* synthetic */ zzcls zza;
    public final /* synthetic */ Runnable zzb;

    public /* synthetic */ zzclr(zzcls zzcls, Runnable runnable) {
        this.zza = zzcls;
        this.zzb = runnable;
    }

    public final void run() {
        this.zza.zzc(this.zzb);
    }
}
