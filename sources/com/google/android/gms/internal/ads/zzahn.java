package com.google.android.gms.internal.ads;

final class zzahn implements zzaht {
    private final zzabo zza;
    private final zzabn zzb;
    private long zzc = -1;
    private long zzd = -1;

    public zzahn(zzabo zzabo, zzabn zzabn) {
        this.zza = zzabo;
        this.zzb = zzabn;
    }

    public final void zza(long j10) {
        this.zzc = j10;
    }

    public final long zzd(zzabc zzabc) {
        long j10 = this.zzd;
        if (j10 < 0) {
            return -1;
        }
        this.zzd = -1;
        return -(j10 + 2);
    }

    public final zzaca zze() {
        zzdy.zzf(this.zzc != -1);
        return new zzabm(this.zza, this.zzc);
    }

    public final void zzg(long j10) {
        long[] jArr = this.zzb.zza;
        this.zzd = jArr[zzfk.zzc(jArr, j10, true, true)];
    }
}
