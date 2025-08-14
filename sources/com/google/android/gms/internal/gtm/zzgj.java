package com.google.android.gms.internal.gtm;

final class zzgj implements Runnable {
    final /* synthetic */ zzgs zza;

    zzgj(zzgs zzgs) {
        this.zza = zzgs;
    }

    public final void run() {
        zzgs zzgs = this.zza;
        zzgs.zzg.execute(new zzgq(zzgs, (zzgp) null));
    }
}
