package com.google.android.gms.internal.ads;

import android.os.SystemClock;

public final class zzlu implements zzkp {
    private final zzdz zza;
    private boolean zzb;
    private long zzc;
    private long zzd;
    private zzch zze = zzch.zza;

    public zzlu(zzdz zzdz) {
        this.zza = zzdz;
    }

    public final long zza() {
        long j10;
        long j11 = this.zzc;
        if (!this.zzb) {
            return j11;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.zzd;
        zzch zzch = this.zze;
        if (zzch.zzc == 1.0f) {
            j10 = zzfk.zzp(elapsedRealtime);
        } else {
            j10 = zzch.zza(elapsedRealtime);
        }
        return j11 + j10;
    }

    public final void zzb(long j10) {
        this.zzc = j10;
        if (this.zzb) {
            this.zzd = SystemClock.elapsedRealtime();
        }
    }

    public final zzch zzc() {
        return this.zze;
    }

    public final void zzd() {
        if (!this.zzb) {
            this.zzd = SystemClock.elapsedRealtime();
            this.zzb = true;
        }
    }

    public final void zze() {
        if (this.zzb) {
            zzb(zza());
            this.zzb = false;
        }
    }

    public final void zzg(zzch zzch) {
        if (this.zzb) {
            zzb(zza());
        }
        this.zze = zzch;
    }
}
