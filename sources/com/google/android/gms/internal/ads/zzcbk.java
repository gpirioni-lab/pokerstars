package com.google.android.gms.internal.ads;

final class zzcbk implements Runnable {
    final /* synthetic */ zzcbn zza;

    zzcbk(zzcbn zzcbn) {
        this.zza = zzcbn;
    }

    public final void run() {
        zzcbn zzcbn = this.zza;
        if (zzcbn.zzq != null) {
            zzcbn.zzq.zzd();
            this.zza.zzq.zzi();
        }
    }
}
