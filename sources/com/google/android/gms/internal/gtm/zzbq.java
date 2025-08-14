package com.google.android.gms.internal.gtm;

final class zzbq implements Runnable {
    final /* synthetic */ zzdb zza;
    final /* synthetic */ zzbs zzb;

    zzbq(zzbs zzbs, zzdb zzdb) {
        this.zzb = zzbs;
        this.zza = zzdb;
    }

    public final void run() {
        this.zzb.zza.zzf(this.zza);
    }
}
