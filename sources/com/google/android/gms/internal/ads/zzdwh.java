package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.regex.Matcher;

final class zzdwh implements zzfya {
    final /* synthetic */ zzdwi zza;

    zzdwh(zzdwi zzdwi) {
        this.zza = zzdwi;
    }

    public final void zza(Throwable th2) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue()) {
            Matcher matcher = zzdwi.zza.matcher(th2.getMessage());
            if (matcher.matches()) {
                this.zza.zzf.zzi(Integer.parseInt(matcher.group(1)));
            }
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfbr zzfbr = (zzfbr) obj;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue()) {
            this.zza.zzf.zzi(zzfbr.zzb.zzb.zze);
            this.zza.zzf.zzj(zzfbr.zzb.zzb.zzf);
        }
    }
}
