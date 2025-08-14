package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;

final class zzfaz implements zzelm {
    final /* synthetic */ zzfbb zza;

    zzfaz(zzfbb zzfbb) {
        this.zza = zzfbb;
    }

    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzd = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        synchronized (this.zza) {
            this.zza.zzd = (zzdnq) obj;
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzdm)).booleanValue()) {
                ((zzdnq) obj).zzd().zza = this.zza.zzc;
            }
            this.zza.zzd.zzj();
        }
    }
}
