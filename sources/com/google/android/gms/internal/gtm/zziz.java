package com.google.android.gms.internal.gtm;

final class zziz implements Runnable {
    final /* synthetic */ zzja zza;

    zziz(zzja zzja) {
        this.zza = zzja;
    }

    public final void run() {
        zzho.zzd("App's UI deactivated. Dispatching hits.");
        this.zza.zza.zzf.zza();
    }
}
