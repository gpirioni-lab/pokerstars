package com.google.android.gms.internal.ads;

final class zzcbl implements Runnable {
    final /* synthetic */ zzcbn zza;

    zzcbl(zzcbn zzcbn) {
        this.zza = zzcbn;
    }

    public final void run() {
        zzcbn zzcbn = this.zza;
        if (zzcbn.zzq != null) {
            if (!zzcbn.zzr) {
                zzcbn.zzq.zzg();
                this.zza.zzr = true;
            }
            this.zza.zzq.zze();
        }
    }
}
