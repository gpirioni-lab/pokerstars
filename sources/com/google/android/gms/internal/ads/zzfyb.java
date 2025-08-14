package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

final class zzfyb implements Runnable {
    final Future zza;
    final zzfya zzb;

    zzfyb(Future future, zzfya zzfya) {
        this.zza = future;
        this.zzb = zzfya;
    }

    public final void run() {
        Throwable zza2;
        Future future = this.zza;
        if (!(future instanceof zzfzg) || (zza2 = zzfzh.zza((zzfzg) future)) == null) {
            try {
                this.zzb.zzb(zzfye.zzp(this.zza));
            } catch (ExecutionException e10) {
                this.zzb.zza(e10.getCause());
            } catch (Error | RuntimeException e11) {
                this.zzb.zza(e11);
            }
        } else {
            this.zzb.zza(zza2);
        }
    }

    public final String toString() {
        zzfrb zza2 = zzfrc.zza(this);
        zza2.zza(this.zzb);
        return zza2.toString();
    }
}
