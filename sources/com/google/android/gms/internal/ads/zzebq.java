package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;

public final class zzebq implements zzfgf {
    private final zzebe zza;
    private final zzebi zzb;

    zzebq(zzebe zzebe, zzebi zzebi) {
        this.zza = zzebe;
        this.zzb = zzebi;
    }

    public final void zzbG(zzffy zzffy, String str) {
    }

    public final void zzbH(zzffy zzffy, String str, Throwable th2) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue() && zzffy.RENDERER == zzffy && this.zza.zzc() != 0) {
            this.zza.zzf(zzt.zzB().elapsedRealtime() - this.zza.zzc());
        }
    }

    public final void zzbI(zzffy zzffy, String str) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue()) {
            if (zzffy.RENDERER == zzffy) {
                this.zza.zzg(zzt.zzB().elapsedRealtime());
            } else if (zzffy.PRELOADED_LOADER == zzffy || zzffy.SERVER_TRANSACTION == zzffy) {
                this.zza.zzh(zzt.zzB().elapsedRealtime());
                zzebi zzebi = this.zzb;
                zzebi.zza.zza(new zzebh(zzebi, this.zza.zzd()));
            }
        }
    }

    public final void zzd(zzffy zzffy, String str) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue() && zzffy.RENDERER == zzffy && this.zza.zzc() != 0) {
            this.zza.zzf(zzt.zzB().elapsedRealtime() - this.zza.zzc());
        }
    }
}
