package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;

final class zzbmk implements zzcau {
    final /* synthetic */ zzbmt zza;
    final /* synthetic */ zzfhg zzb;
    final /* synthetic */ zzbmu zzc;

    zzbmk(zzbmu zzbmu, zzbmt zzbmt, zzfhg zzfhg) {
        this.zzc = zzbmu;
        this.zza = zzbmt;
        this.zzb = zzfhg;
    }

    public final void zza() {
        synchronized (this.zzc.zza) {
            this.zzc.zzi = 1;
            zze.zza("Failed loading new engine. Marking new engine destroyable.");
            this.zza.zzb();
            if (((Boolean) zzbdd.zzd.zze()).booleanValue()) {
                zzbmu zzbmu = this.zzc;
                if (zzbmu.zze != null) {
                    zzfhu zze = zzbmu.zze;
                    zzfhg zzfhg = this.zzb;
                    zzfhg.zzc("Failed loading new engine");
                    zzfhg.zzf(false);
                    zze.zzb(zzfhg.zzl());
                }
            }
        }
    }
}
