package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

final class zzfyx implements Runnable {
    zzfza zza;

    zzfyx(zzfza zzfza) {
        this.zza = zzfza;
    }

    public final void run() {
        ListenableFuture zze;
        String str;
        zzfza zzfza = this.zza;
        if (zzfza != null && (zze = zzfza.zza) != null) {
            this.zza = null;
            if (zze.isDone()) {
                zzfza.zzs(zze);
                return;
            }
            try {
                ScheduledFuture zzv = zzfza.zzb;
                zzfza.zzb = null;
                str = "Timed out";
                if (zzv != null) {
                    long abs = Math.abs(zzv.getDelay(TimeUnit.MILLISECONDS));
                    if (abs > 10) {
                        str = str + " (timeout delayed by " + abs + " ms after scheduled time)";
                    }
                }
                zzfza.zzd(new zzfyz(str + ": " + zze.toString(), (zzfyy) null));
                zze.cancel(true);
            } catch (Throwable th2) {
                zze.cancel(true);
                throw th2;
            }
        }
    }
}
