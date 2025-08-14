package com.google.android.gms.internal.ads;

final class zzexj implements zzelm {
    final /* synthetic */ zzexk zza;

    zzexj(zzexk zzexk) {
        this.zza = zzexk;
    }

    public final void zza() {
        synchronized (this.zza) {
            this.zza.zza = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcpw zzcpw = (zzcpw) obj;
        synchronized (this.zza) {
            zzcpw zzcpw2 = this.zza.zza;
            if (zzcpw2 != null) {
                zzcpw2.zzb();
            }
            zzexk zzexk = this.zza;
            zzexk.zza = zzcpw;
            zzcpw.zzc(zzexk);
            zzexk zzexk2 = this.zza;
            zzexk2.zzg.zzk(new zzcpx(zzcpw, zzexk2, zzexk2.zzg, zzexk2.zzi));
            zzcpw.zzj();
        }
    }
}
