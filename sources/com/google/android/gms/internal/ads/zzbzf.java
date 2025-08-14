package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzb;
import com.google.android.gms.ads.internal.zzt;

final class zzbzf extends zzb {
    final /* synthetic */ zzbzj zza;

    zzbzf(zzbzj zzbzj) {
        this.zza = zzbzj;
    }

    public final void zza() {
        zzbzj zzbzj = this.zza;
        zzbbx zzbbx = new zzbbx(zzbzj.zze, zzbzj.zzf.zza);
        synchronized (this.zza.zza) {
            try {
                zzt.zze();
                zzbca.zza(this.zza.zzh, zzbbx);
            } catch (IllegalArgumentException e10) {
                zzcaa.zzk("Cannot config CSI reporter.", e10);
            }
        }
    }
}
