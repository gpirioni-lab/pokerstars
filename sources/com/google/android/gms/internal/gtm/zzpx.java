package com.google.android.gms.internal.gtm;

final class zzpx implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ zzpk zzb;
    final /* synthetic */ zzqa zzc;

    zzpx(zzqa zzqa, String str, zzpk zzpk) {
        this.zzc = zzqa;
        this.zza = str;
        this.zzb = zzpk;
    }

    public final void run() {
        this.zzc.zzf(this.zza, this.zzb);
    }
}
