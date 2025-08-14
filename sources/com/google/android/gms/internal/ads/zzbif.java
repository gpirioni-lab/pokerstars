package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzby;
import com.google.android.gms.ads.internal.zzt;

final class zzbif implements zzfya {
    final /* synthetic */ zzcfi zza;

    zzbif(zzcfi zzcfi) {
        this.zza = zzcfi;
    }

    public final void zza(Throwable th2) {
        zzt.zzo().zzu(th2, "DefaultGmsgHandlers.attributionReportingManager");
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        new zzby(this.zza.getContext(), this.zza.zzn().zza, (String) obj).zzb();
    }
}
