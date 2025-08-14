package com.google.android.gms.measurement.internal;

final class zzkn implements Runnable {
    private final /* synthetic */ zzki zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzkh zzc;

    zzkn(zzkh zzkh, zzki zzki, long j10) {
        this.zzc = zzkh;
        this.zza = zzki;
        this.zzb = j10;
    }

    public final void run() {
        this.zzc.zza(this.zza, false, this.zzb);
        zzkh zzkh = this.zzc;
        zzkh.zza = null;
        zzkh.zzo().zza((zzki) null);
    }
}
