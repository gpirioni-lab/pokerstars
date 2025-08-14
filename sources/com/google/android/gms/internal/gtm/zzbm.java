package com.google.android.gms.internal.gtm;

final class zzbm implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzbs zzc;

    zzbm(zzbs zzbs, String str, Runnable runnable) {
        this.zzc = zzbs;
        this.zza = str;
        this.zzb = runnable;
    }

    public final void run() {
        this.zzc.zza.zzn(this.zza);
        this.zzb.run();
    }
}
