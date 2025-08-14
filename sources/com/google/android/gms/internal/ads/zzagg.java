package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzagg implements zzage {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    @Nullable
    private final long[] zzf;

    private zzagg(long j10, int i10, long j11, long j12, @Nullable long[] jArr) {
        this.zza = j10;
        this.zzb = i10;
        this.zzc = j11;
        this.zzf = jArr;
        this.zzd = j12;
        this.zze = j12 != -1 ? j10 + j12 : -1;
    }

    @Nullable
    public static zzagg zza(long j10, long j11, zzabu zzabu, zzfb zzfb) {
        int zzo;
        long j12 = j10;
        zzabu zzabu2 = zzabu;
        int i10 = zzabu2.zzg;
        int i11 = zzabu2.zzd;
        int zzf2 = zzfb.zzf();
        if ((zzf2 & 1) != 1 || (zzo = zzfb.zzo()) == 0) {
            return null;
        }
        int i12 = zzf2 & 6;
        long zzq = zzfk.zzq((long) zzo, ((long) i10) * 1000000, (long) i11);
        if (i12 != 6) {
            return new zzagg(j11, zzabu2.zzc, zzq, -1, (long[]) null);
        }
        long zzt = zzfb.zzt();
        long[] jArr = new long[100];
        for (int i13 = 0; i13 < 100; i13++) {
            jArr[i13] = (long) zzfb.zzl();
        }
        if (j12 != -1) {
            long j13 = j11 + zzt;
            if (j12 != j13) {
                zzes.zzf("XingSeeker", "XING data size mismatch: " + j12 + ", " + j13);
            }
        }
        return new zzagg(j11, zzabu2.zzc, zzq, zzt, jArr);
    }

    private final long zzd(int i10) {
        return (this.zzc * ((long) i10)) / 100;
    }

    public final long zzb() {
        return this.zze;
    }

    public final long zzc(long j10) {
        long j11;
        double d10;
        long j12 = j10 - this.zza;
        if (!zzh() || j12 <= ((long) this.zzb)) {
            return 0;
        }
        long[] jArr = this.zzf;
        zzdy.zzb(jArr);
        double d11 = (((double) j12) * 256.0d) / ((double) this.zzd);
        int zzc2 = zzfk.zzc(jArr, (long) d11, true, true);
        long zzd2 = zzd(zzc2);
        long j13 = jArr[zzc2];
        int i10 = zzc2 + 1;
        long zzd3 = zzd(i10);
        if (zzc2 == 99) {
            j11 = 256;
        } else {
            j11 = jArr[i10];
        }
        if (j13 == j11) {
            d10 = 0.0d;
        } else {
            d10 = (d11 - ((double) j13)) / ((double) (j11 - j13));
        }
        return zzd2 + Math.round(d10 * ((double) (zzd3 - zzd2)));
    }

    public final long zze() {
        return this.zzc;
    }

    public final zzaby zzg(long j10) {
        double d10;
        if (!zzh()) {
            zzacb zzacb = new zzacb(0, this.zza + ((long) this.zzb));
            return new zzaby(zzacb, zzacb);
        }
        long max = Math.max(0, Math.min(j10, this.zzc));
        double d11 = (((double) max) * 100.0d) / ((double) this.zzc);
        double d12 = 0.0d;
        if (d11 > 0.0d) {
            if (d11 >= 100.0d) {
                d12 = 256.0d;
            } else {
                int i10 = (int) d11;
                long[] jArr = this.zzf;
                zzdy.zzb(jArr);
                double d13 = (double) jArr[i10];
                if (i10 == 99) {
                    d10 = 256.0d;
                } else {
                    d10 = (double) jArr[i10 + 1];
                }
                d12 = d13 + ((d11 - ((double) i10)) * (d10 - d13));
            }
        }
        zzacb zzacb2 = new zzacb(max, this.zza + Math.max((long) this.zzb, Math.min(Math.round((d12 / 256.0d) * ((double) this.zzd)), this.zzd - 1)));
        return new zzaby(zzacb2, zzacb2);
    }

    public final boolean zzh() {
        return this.zzf != null;
    }
}
