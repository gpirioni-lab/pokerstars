package com.google.android.play.core.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

final class zzq implements zzp {
    private final Object zza = new Object();
    private final int zzb;
    private final zzm zzc;
    private int zzd;
    private int zze;
    private Exception zzf;

    public zzq(int i10, zzm zzm) {
        this.zzb = i10;
        this.zzc = zzm;
    }

    private final void zza() {
        if (this.zzd + this.zze != this.zzb) {
            return;
        }
        if (this.zzf != null) {
            zzm zzm = this.zzc;
            int i10 = this.zze;
            int i11 = this.zzb;
            StringBuilder sb2 = new StringBuilder(54);
            sb2.append(i10);
            sb2.append(" out of ");
            sb2.append(i11);
            sb2.append(" underlying tasks failed");
            zzm.zza(new ExecutionException(sb2.toString(), this.zzf));
            return;
        }
        this.zzc.zzb((Object) null);
    }

    public final void onFailure(@NonNull Exception exc) {
        synchronized (this.zza) {
            this.zze++;
            this.zzf = exc;
            zza();
        }
    }

    public final void onSuccess(Object obj) {
        synchronized (this.zza) {
            this.zzd++;
            zza();
        }
    }
}
