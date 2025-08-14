package com.google.android.gms.internal.gtm;

final class zzgi implements Runnable {
    final /* synthetic */ zzgs zza;

    zzgi(zzgs zzgs) {
        this.zza = zzgs;
    }

    public final void run() {
        if (this.zza.zzm == 2) {
            this.zza.zzl.zze();
        }
    }
}
