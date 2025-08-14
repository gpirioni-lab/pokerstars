package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;

final class zzefg implements zzfya {
    final /* synthetic */ zzefh zza;

    zzefg(zzefh zzefh) {
        this.zza = zzefh;
    }

    public final void zza(Throwable th2) {
        zze zza2 = this.zza.zza.zzd().zza(th2);
        this.zza.zzd.zzbF(zza2);
        zzfcv.zzb(zza2.zza, th2, "DelayedBannerAd.onFailure");
    }

    public final /* synthetic */ void zzb(Object obj) {
        ((zzcqc) obj).zzj();
    }
}
