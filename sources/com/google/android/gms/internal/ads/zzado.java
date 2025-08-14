package com.google.android.gms.internal.ads;

final class zzado extends zzabp {
    private final long zza;

    public zzado(zzabc zzabc, long j10) {
        super(zzabc);
        boolean z10;
        if (zzabc.zzf() >= j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzd(z10);
        this.zza = j10;
    }

    public final long zzd() {
        return super.zzd() - this.zza;
    }

    public final long zze() {
        return super.zze() - this.zza;
    }

    public final long zzf() {
        return super.zzf() - this.zza;
    }
}
