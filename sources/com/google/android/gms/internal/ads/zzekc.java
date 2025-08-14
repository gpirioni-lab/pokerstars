package com.google.android.gms.internal.ads;

final class zzekc implements zzelm {
    final /* synthetic */ zzekd zza;

    zzekc(zzekd zzekd) {
        this.zza = zzekd;
    }

    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzi = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcqc zzcqc = (zzcqc) obj;
        synchronized (this.zza) {
            zzekd zzekd = this.zza;
            if (zzekd.zzi != null) {
                zzekd.zzi.zzb();
            }
            this.zza.zzi = zzcqc;
            this.zza.zzi.zzj();
        }
    }
}
