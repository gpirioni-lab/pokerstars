package com.google.android.gms.internal.ads;

public final class zzabm implements zzaca {
    private final zzabo zza;
    private final long zzb;

    public zzabm(zzabo zzabo, long j10) {
        this.zza = zzabo;
        this.zzb = j10;
    }

    private final zzacb zza(long j10, long j11) {
        return new zzacb((j10 * 1000000) / ((long) this.zza.zze), this.zzb + j11);
    }

    public final long zze() {
        return this.zza.zza();
    }

    public final zzaby zzg(long j10) {
        long j11;
        zzdy.zzb(this.zza.zzk);
        zzabo zzabo = this.zza;
        zzabn zzabn = zzabo.zzk;
        long[] jArr = zzabn.zza;
        long[] jArr2 = zzabn.zzb;
        int zzc = zzfk.zzc(jArr, zzabo.zzb(j10), true, false);
        long j12 = 0;
        if (zzc == -1) {
            j11 = 0;
        } else {
            j11 = jArr[zzc];
        }
        if (zzc != -1) {
            j12 = jArr2[zzc];
        }
        zzacb zza2 = zza(j11, j12);
        if (zza2.zzb == j10 || zzc == jArr.length - 1) {
            return new zzaby(zza2, zza2);
        }
        int i10 = zzc + 1;
        return new zzaby(zza2, zza(jArr[i10], jArr2[i10]));
    }

    public final boolean zzh() {
        return true;
    }
}
