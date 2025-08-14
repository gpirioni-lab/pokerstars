package com.google.android.gms.internal.gtm;

final class zzpy implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzpk zzc;
    final /* synthetic */ zzqa zzd;

    zzpy(zzqa zzqa, String str, String str2, zzpk zzpk) {
        this.zzd = zzqa;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzpk;
    }

    public final void run() {
        this.zzd.zzd(this.zza, this.zzb, this.zzc);
    }
}
