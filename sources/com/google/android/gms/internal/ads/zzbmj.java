package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;

final class zzbmj implements zzcaw {
    final /* synthetic */ zzbmt zza;
    final /* synthetic */ zzfhg zzb;
    final /* synthetic */ zzbmu zzc;

    zzbmj(zzbmu zzbmu, zzbmt zzbmt, zzfhg zzfhg) {
        this.zzc = zzbmu;
        this.zza = zzbmt;
        this.zzb = zzfhg;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        zzblp zzblp = (zzblp) obj;
        synchronized (this.zzc.zza) {
            this.zzc.zzi = 0;
            zzbmu zzbmu = this.zzc;
            if (!(zzbmu.zzh == null || this.zza == zzbmu.zzh)) {
                zze.zza("New JS engine is loaded, marking previous one as destroyable.");
                this.zzc.zzh.zzb();
            }
            this.zzc.zzh = this.zza;
            if (((Boolean) zzbdd.zzd.zze()).booleanValue()) {
                zzbmu zzbmu2 = this.zzc;
                if (zzbmu2.zze != null) {
                    zzfhu zze = zzbmu2.zze;
                    zzfhg zzfhg = this.zzb;
                    zzfhg.zzf(true);
                    zze.zzb(zzfhg.zzl());
                }
            }
        }
    }
}
