package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzccx implements Runnable {
    public final /* synthetic */ zzcdb zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzccx(zzcdb zzcdb, boolean z10, long j10) {
        this.zza = zzcdb;
        this.zzb = z10;
        this.zzc = j10;
    }

    public final void run() {
        this.zza.zzJ(this.zzb, this.zzc);
    }
}
