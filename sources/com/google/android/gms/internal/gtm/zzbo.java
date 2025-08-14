package com.google.android.gms.internal.gtm;

final class zzbo implements Runnable {
    final /* synthetic */ zzez zza;
    final /* synthetic */ zzbs zzb;

    zzbo(zzbs zzbs, zzez zzez) {
        this.zzb = zzbs;
        this.zza = zzez;
    }

    public final void run() {
        this.zzb.zza.zzj(this.zza);
    }
}
