package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzcnt implements Runnable {
    public final /* synthetic */ zzcob zza;
    public final /* synthetic */ Throwable zzb;

    public /* synthetic */ zzcnt(zzcob zzcob, Throwable th2) {
        this.zza = zzcob;
        this.zzb = th2;
    }

    public final void run() {
        this.zza.zzh(this.zzb);
    }
}
