package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;

final class zzfau implements zzelm {
    final /* synthetic */ zzfav zza;

    zzfau(zzfav zzfav) {
        this.zza = zzfav;
    }

    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzi = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        synchronized (this.zza) {
            this.zza.zzi = (zzdnq) obj;
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzdm)).booleanValue()) {
                ((zzdnq) obj).zzd().zza = this.zza.zzd;
            }
            this.zza.zzi.zzj();
        }
    }
}
