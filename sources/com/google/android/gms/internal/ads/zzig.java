package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.android.exoplayer2.C;

public final class zzig {
    private final long zza;
    private final long zzb;
    private long zzc = C.TIME_UNSET;
    private long zzd = C.TIME_UNSET;
    private long zze = C.TIME_UNSET;
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;
    private float zzi = 1.03f;
    private float zzj = 0.97f;
    private float zzk = 1.0f;
    private long zzl = C.TIME_UNSET;
    private long zzm = C.TIME_UNSET;
    private long zzn = C.TIME_UNSET;

    /* synthetic */ zzig(float f10, float f11, long j10, float f12, long j11, long j12, float f13, zzif zzif) {
        this.zza = j11;
        this.zzb = j12;
    }

    private static long zzf(long j10, long j11, float f10) {
        return (long) ((((float) j10) * 0.999f) + (((float) j11) * 9.999871E-4f));
    }

    private final void zzg() {
        long j10 = this.zzc;
        if (j10 != C.TIME_UNSET) {
            long j11 = this.zzd;
            if (j11 != C.TIME_UNSET) {
                j10 = j11;
            }
            long j12 = this.zzf;
            if (j12 != C.TIME_UNSET && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.zzg;
            if (j13 != C.TIME_UNSET && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.zze != j10) {
            this.zze = j10;
            this.zzh = j10;
            this.zzm = C.TIME_UNSET;
            this.zzn = C.TIME_UNSET;
            this.zzl = C.TIME_UNSET;
        }
    }

    public final float zza(long j10, long j11) {
        if (this.zzc == C.TIME_UNSET) {
            return 1.0f;
        }
        long j12 = j10 - j11;
        long j13 = this.zzm;
        if (j13 == C.TIME_UNSET) {
            this.zzm = j12;
            this.zzn = 0;
        } else {
            long max = Math.max(j12, zzf(j13, j12, 0.999f));
            this.zzm = max;
            this.zzn = zzf(this.zzn, Math.abs(j12 - max), 0.999f);
        }
        if (this.zzl != C.TIME_UNSET && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j14 = this.zzm + (this.zzn * 3);
        if (this.zzh > j14) {
            float zzp = (float) zzfk.zzp(1000);
            long[] jArr = {j14, this.zze, this.zzh - (((long) ((this.zzk - 4.0f) * zzp)) + ((long) ((this.zzi - 4.0f) * zzp)))};
            for (int i10 = 1; i10 < 3; i10++) {
                long j15 = jArr[i10];
                if (j15 > j14) {
                    j14 = j15;
                }
            }
            this.zzh = j14;
        } else {
            j14 = Math.max(this.zzh, Math.min(j10 - ((long) (Math.max(0.0f, this.zzk - 4.0f) / 1.0E-7f)), j14));
            this.zzh = j14;
            long j16 = this.zzg;
            if (j16 != C.TIME_UNSET && j14 > j16) {
                this.zzh = j16;
                j14 = j16;
            }
        }
        long j17 = j10 - j14;
        if (Math.abs(j17) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float max2 = Math.max(this.zzj, Math.min((((float) j17) * 1.0E-7f) + 1.0f, this.zzi));
        this.zzk = max2;
        return max2;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long j10 = this.zzh;
        if (j10 != C.TIME_UNSET) {
            long j11 = j10 + this.zzb;
            this.zzh = j11;
            long j12 = this.zzg;
            if (j12 != C.TIME_UNSET && j11 > j12) {
                this.zzh = j12;
            }
            this.zzl = C.TIME_UNSET;
        }
    }

    public final void zzd(zzbf zzbf) {
        long j10 = zzbf.zzc;
        this.zzc = zzfk.zzp(C.TIME_UNSET);
        this.zzf = zzfk.zzp(C.TIME_UNSET);
        this.zzg = zzfk.zzp(C.TIME_UNSET);
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long j10) {
        this.zzd = j10;
        zzg();
    }
}
