package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.TimestampAdjuster;

public final class zzfi {
    private long zza;
    private long zzb;
    private long zzc;
    private final ThreadLocal zzd = new ThreadLocal();

    public zzfi(long j10) {
        zzf(0);
    }

    public final synchronized long zza(long j10) {
        if (!zzg()) {
            long j11 = this.zza;
            if (j11 == TimestampAdjuster.MODE_SHARED) {
                Long l10 = (Long) this.zzd.get();
                l10.getClass();
                j11 = l10.longValue();
            }
            this.zzb = j11 - j10;
            notifyAll();
        }
        this.zzc = j10;
        return j10 + this.zzb;
    }

    public final synchronized long zzb(long j10) {
        if (j10 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long j11 = this.zzc;
        if (j11 != C.TIME_UNSET) {
            long j12 = (j11 * 90000) / 1000000;
            long j13 = (4294967296L + j12) / 8589934592L;
            long j14 = ((-1 + j13) * 8589934592L) + j10;
            j10 += j13 * 8589934592L;
            if (Math.abs(j14 - j12) < Math.abs(j10 - j12)) {
                j10 = j14;
            }
        }
        return zza((j10 * 1000000) / 90000);
    }

    public final synchronized long zzc() {
        long j10 = this.zza;
        return (j10 == Long.MAX_VALUE || j10 == TimestampAdjuster.MODE_SHARED) ? C.TIME_UNSET : j10;
    }

    public final synchronized long zzd() {
        long j10;
        j10 = this.zzc;
        return j10 != C.TIME_UNSET ? j10 + this.zzb : zzc();
    }

    public final synchronized long zze() {
        return this.zzb;
    }

    public final synchronized void zzf(long j10) {
        this.zza = j10;
        this.zzb = j10 == Long.MAX_VALUE ? 0 : -9223372036854775807L;
        this.zzc = C.TIME_UNSET;
    }

    public final synchronized boolean zzg() {
        return this.zzb != C.TIME_UNSET;
    }
}
