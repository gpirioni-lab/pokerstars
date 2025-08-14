package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

public final class zzcrt implements zzcxw, zzauf {
    private final zzfbe zza;
    private final zzcxa zzb;
    private final zzcyf zzc;
    private final AtomicBoolean zzd = new AtomicBoolean();
    private final AtomicBoolean zze = new AtomicBoolean();

    public zzcrt(zzfbe zzfbe, zzcxa zzcxa, zzcyf zzcyf) {
        this.zza = zzfbe;
        this.zzb = zzcxa;
        this.zzc = zzcyf;
    }

    private final void zza() {
        if (this.zzd.compareAndSet(false, true)) {
            this.zzb.zza();
        }
    }

    public final void zzbt(zzaue zzaue) {
        if (this.zza.zzf == 1 && zzaue.zzj) {
            zza();
        }
        if (zzaue.zzj && this.zze.compareAndSet(false, true)) {
            this.zzc.zza();
        }
    }

    public final synchronized void zzr() {
        if (this.zza.zzf != 1) {
            zza();
        }
    }
}
