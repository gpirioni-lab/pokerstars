package com.google.android.gms.internal.gtm;

final class zzbn implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbs zzb;

    zzbn(zzbs zzbs, int i10) {
        this.zzb = zzbs;
        this.zza = i10;
    }

    public final void run() {
        this.zzb.zza.zzY(((long) this.zza) * 1000);
    }
}
