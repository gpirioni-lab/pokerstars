package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.io.IOException;

public final /* synthetic */ class zzawv implements Runnable {
    public final /* synthetic */ zzawy zza;
    public final /* synthetic */ zzawp zzb;
    public final /* synthetic */ zzawq zzc;
    public final /* synthetic */ zzcas zzd;

    public /* synthetic */ zzawv(zzawy zzawy, zzawp zzawp, zzawq zzawq, zzcas zzcas) {
        this.zza = zzawy;
        this.zzb = zzawp;
        this.zzc = zzawq;
        this.zzd = zzcas;
    }

    public final void run() {
        zzawn zzawn;
        zzawy zzawy = this.zza;
        zzawp zzawp = this.zzb;
        zzawq zzawq = this.zzc;
        zzcas zzcas = this.zzd;
        try {
            zzaws zzq = zzawp.zzq();
            if (zzawp.zzp()) {
                zzawn = zzq.zzg(zzawq);
            } else {
                zzawn = zzq.zzf(zzawq);
            }
            if (!zzawn.zze()) {
                zzcas.zzd(new RuntimeException("No entry contents."));
                zzaxa.zze(zzawy.zzc);
                return;
            }
            zzawx zzawx = new zzawx(zzawy, zzawn.zzc(), 1);
            int read = zzawx.read();
            if (read != -1) {
                zzawx.unread(read);
                zzcas.zzc(zzaxc.zzb(zzawx, zzawn.zzd(), zzawn.zzg(), zzawn.zza(), zzawn.zzf()));
                return;
            }
            throw new IOException("Unable to read from cache.");
        } catch (RemoteException | IOException e10) {
            zzcaa.zzh("Unable to obtain a cache service instance.", e10);
            zzcas.zzd(e10);
            zzaxa.zze(zzawy.zzc);
        }
    }
}
