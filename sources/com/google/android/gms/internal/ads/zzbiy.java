package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.zzt;
import java.util.Map;

final class zzbiy implements zzfya {
    final /* synthetic */ zza zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbjc zzd;

    zzbiy(zzbjc zzbjc, zza zza2, Map map, String str) {
        this.zzd = zzbjc;
        this.zza = zza2;
        this.zzb = map;
        this.zzc = str;
    }

    public final void zza(Throwable th2) {
        zzt.zzo().zzu(th2, "OpenGmsgHandler.attributionReportingManager");
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzd.zzh((String) obj, this.zza, this.zzb, this.zzc);
    }
}
