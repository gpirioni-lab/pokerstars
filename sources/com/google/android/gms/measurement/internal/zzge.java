package com.google.android.gms.measurement.internal;

final class zzge implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzgb zzb;

    zzge(zzgb zzgb, boolean z10) {
        this.zzb = zzgb;
        this.zza = z10;
    }

    public final void run() {
        this.zzb.zzb.zza(this.zza);
    }
}
