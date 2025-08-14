package com.google.android.gms.measurement.internal;

final class zzmb implements Runnable {
    long zza;
    long zzb;
    final /* synthetic */ zzmc zzc;

    zzmb(zzmc zzmc, long j10, long j11) {
        this.zzc = zzmc;
        this.zza = j10;
        this.zzb = j11;
    }

    public final void run() {
        this.zzc.zza.zzl().zzb((Runnable) new zzme(this));
    }
}
