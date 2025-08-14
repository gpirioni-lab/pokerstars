package com.google.android.gms.internal.ads;

final class zzele implements zzelm {
    final /* synthetic */ zzelf zza;

    zzele(zzelf zzelf) {
        this.zza = zzelf;
    }

    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzj = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdep zzdep = (zzdep) obj;
        synchronized (this.zza) {
            this.zza.zzj = zzdep;
            this.zza.zzj.zzj();
        }
    }
}
