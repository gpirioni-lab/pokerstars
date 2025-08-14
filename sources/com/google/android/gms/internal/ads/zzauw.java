package com.google.android.gms.internal.ads;

final class zzauw implements Runnable {
    final /* synthetic */ zzaux zza;

    zzauw(zzaux zzaux) {
        this.zza = zzaux;
    }

    public final void run() {
        synchronized (this.zza.zzc) {
            zzaux zzaux = this.zza;
            if (!zzaux.zzd || !zzaux.zze) {
                zzcaa.zze("App is still foreground");
            } else {
                zzaux.zzd = false;
                zzcaa.zze("App went background");
                for (zzauy zza2 : this.zza.zzf) {
                    try {
                        zza2.zza(false);
                    } catch (Exception e10) {
                        zzcaa.zzh("", e10);
                    }
                }
            }
        }
    }
}
