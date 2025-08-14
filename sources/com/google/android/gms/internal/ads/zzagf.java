package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzagf implements zzage {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;

    private zzagf(long[] jArr, long[] jArr2, long j10, long j11) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j10;
        this.zzd = j11;
    }

    @Nullable
    public static zzagf zza(long j10, long j11, zzabu zzabu, zzfb zzfb) {
        int i10;
        int i11;
        long j12 = j10;
        zzabu zzabu2 = zzabu;
        zzfb zzfb2 = zzfb;
        zzfb2.zzH(10);
        int zzf = zzfb.zzf();
        if (zzf <= 0) {
            return null;
        }
        int i12 = zzabu2.zzd;
        if (i12 >= 32000) {
            i10 = 1152;
        } else {
            i10 = 576;
        }
        long zzq = zzfk.zzq((long) zzf, ((long) i10) * 1000000, (long) i12);
        int zzp = zzfb.zzp();
        int zzp2 = zzfb.zzp();
        int zzp3 = zzfb.zzp();
        zzfb2.zzH(2);
        long j13 = j11 + ((long) zzabu2.zzc);
        long[] jArr = new long[zzp];
        long[] jArr2 = new long[zzp];
        int i13 = 0;
        long j14 = j11;
        while (i13 < zzp) {
            int i14 = zzp2;
            jArr[i13] = (((long) i13) * zzq) / ((long) zzp);
            long j15 = j13;
            jArr2[i13] = Math.max(j14, j15);
            if (zzp3 == 1) {
                i11 = zzfb.zzl();
            } else if (zzp3 == 2) {
                i11 = zzfb.zzp();
            } else if (zzp3 == 3) {
                i11 = zzfb.zzn();
            } else if (zzp3 != 4) {
                return null;
            } else {
                i11 = zzfb.zzo();
            }
            int i15 = i14;
            j14 += ((long) i11) * ((long) i15);
            i13++;
            zzfb zzfb3 = zzfb;
            j13 = j15;
            zzp2 = i15;
            zzp = zzp;
        }
        if (!(j12 == -1 || j12 == j14)) {
            zzes.zzf("VbriSeeker", "VBRI data size mismatch: " + j12 + ", " + j14);
        }
        return new zzagf(jArr, jArr2, zzq, j14);
    }

    public final long zzb() {
        return this.zzd;
    }

    public final long zzc(long j10) {
        return this.zza[zzfk.zzc(this.zzb, j10, true, true)];
    }

    public final long zze() {
        return this.zzc;
    }

    public final zzaby zzg(long j10) {
        int zzc2 = zzfk.zzc(this.zza, j10, true, true);
        zzacb zzacb = new zzacb(this.zza[zzc2], this.zzb[zzc2]);
        if (zzacb.zzb < j10) {
            long[] jArr = this.zza;
            if (zzc2 != jArr.length - 1) {
                int i10 = zzc2 + 1;
                return new zzaby(zzacb, new zzacb(jArr[i10], this.zzb[i10]));
            }
        }
        return new zzaby(zzacb, zzacb);
    }

    public final boolean zzh() {
        return true;
    }
}
