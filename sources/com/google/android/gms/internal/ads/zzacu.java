package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

final class zzacu {
    protected final zzace zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long[] zzk;
    private int[] zzl;

    public zzacu(int i10, int i11, long j10, int i12, zzace zzace) {
        i11 = i11 != 1 ? 2 : i11;
        this.zzd = j10;
        this.zze = i12;
        this.zza = zzace;
        this.zzb = zzi(i10, i11 == 2 ? 1667497984 : 1651965952);
        this.zzc = i11 == 2 ? zzi(i10, 1650720768) : -1;
        this.zzk = new long[512];
        this.zzl = new int[512];
    }

    private static int zzi(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private final long zzj(int i10) {
        return (this.zzd * ((long) i10)) / ((long) this.zze);
    }

    private final zzacb zzk(int i10) {
        return new zzacb(((long) this.zzl[i10]) * zzj(1), this.zzk[i10]);
    }

    public final zzaby zza(long j10) {
        int zzj2 = (int) (j10 / zzj(1));
        int zzb2 = zzfk.zzb(this.zzl, zzj2, true, true);
        if (this.zzl[zzb2] == zzj2) {
            zzacb zzk2 = zzk(zzb2);
            return new zzaby(zzk2, zzk2);
        }
        zzacb zzk3 = zzk(zzb2);
        int i10 = zzb2 + 1;
        if (i10 < this.zzk.length) {
            return new zzaby(zzk3, zzk(i10));
        }
        return new zzaby(zzk3, zzk3);
    }

    public final void zzb(long j10) {
        if (this.zzj == this.zzl.length) {
            long[] jArr = this.zzk;
            this.zzk = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.zzl;
            this.zzl = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.zzk;
        int i10 = this.zzj;
        jArr2[i10] = j10;
        this.zzl[i10] = this.zzi;
        this.zzj = i10 + 1;
    }

    public final void zzc() {
        this.zzk = Arrays.copyOf(this.zzk, this.zzj);
        this.zzl = Arrays.copyOf(this.zzl, this.zzj);
    }

    public final void zzd() {
        this.zzi++;
    }

    public final void zze(int i10) {
        this.zzf = i10;
        this.zzg = i10;
    }

    public final void zzf(long j10) {
        if (this.zzj == 0) {
            this.zzh = 0;
            return;
        }
        this.zzh = this.zzl[zzfk.zzc(this.zzk, j10, true, true)];
    }

    public final boolean zzg(int i10) {
        return this.zzb == i10 || this.zzc == i10;
    }

    public final boolean zzh(zzabc zzabc) throws IOException {
        boolean z10;
        int i10;
        int i11 = this.zzg;
        int zze2 = i11 - this.zza.zze(zzabc, i11, false);
        this.zzg = zze2;
        if (zze2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.zzf > 0) {
                zzace zzace = this.zza;
                long zzj2 = zzj(this.zzh);
                int binarySearch = Arrays.binarySearch(this.zzl, this.zzh);
                int i12 = this.zzf;
                if (binarySearch >= 0) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                zzace.zzs(zzj2, i10, i12, 0, (zzacd) null);
            }
            this.zzh++;
        }
        return z10;
    }
}
