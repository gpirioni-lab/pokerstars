package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;

final class zzdth implements zzfya {
    final /* synthetic */ zzdtj zza;

    zzdth(zzdtj zzdtj) {
        this.zza = zzdtj;
    }

    public final void zza(Throwable th2) {
        synchronized (this) {
            this.zza.zzc = true;
            this.zza.zzv("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (zzt.zzB().elapsedRealtime() - this.zza.zzd));
            this.zza.zze.zzd(new Exception());
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = (String) obj;
        synchronized (this) {
            this.zza.zzc = true;
            this.zza.zzv("com.google.android.gms.ads.MobileAds", true, "", (int) (zzt.zzB().elapsedRealtime() - this.zza.zzd));
            this.zza.zzi.execute(new zzdtg(this, str));
        }
    }
}
