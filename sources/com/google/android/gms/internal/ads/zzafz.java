package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.C;

final class zzafz implements zzage {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzafz(long[] jArr, long[] jArr2, long j10) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j10 == C.TIME_UNSET ? zzfk.zzp(jArr2[jArr2.length - 1]) : j10;
    }

    public static zzafz zza(long j10, zzaew zzaew, long j11) {
        int length = zzaew.zzd.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (zzaew.zzb + zzaew.zzd[i12]);
            j12 += (long) (zzaew.zzc + zzaew.zze[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new zzafz(jArr, jArr2, j11);
    }

    private static Pair zzd(long j10, long[] jArr, long[] jArr2) {
        double d10;
        int zzc2 = zzfk.zzc(jArr, j10, true, true);
        long j11 = jArr[zzc2];
        long j12 = jArr2[zzc2];
        int i10 = zzc2 + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        long j14 = jArr2[i10];
        if (j13 == j11) {
            d10 = 0.0d;
        } else {
            d10 = (((double) j10) - ((double) j11)) / ((double) (j13 - j11));
        }
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) (d10 * ((double) (j14 - j12)))) + j12));
    }

    public final long zzb() {
        return -1;
    }

    public final long zzc(long j10) {
        return zzfk.zzp(((Long) zzd(j10, this.zza, this.zzb).second).longValue());
    }

    public final long zze() {
        return this.zzc;
    }

    public final zzaby zzg(long j10) {
        Pair zzd = zzd(zzfk.zzr(Math.max(0, Math.min(j10, this.zzc))), this.zzb, this.zza);
        zzacb zzacb = new zzacb(zzfk.zzp(((Long) zzd.first).longValue()), ((Long) zzd.second).longValue());
        return new zzaby(zzacb, zzacb);
    }

    public final boolean zzh() {
        return true;
    }
}
