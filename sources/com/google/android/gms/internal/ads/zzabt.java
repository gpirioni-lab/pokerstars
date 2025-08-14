package com.google.android.gms.internal.ads;

public final class zzabt implements zzaca {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final boolean zzd;

    public zzabt(long[] jArr, long[] jArr2, long j10) {
        boolean z10;
        boolean z11;
        int length = jArr.length;
        int length2 = jArr2.length;
        if (length == length2) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzd(z10);
        if (length2 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.zzd = z11;
        if (!z11 || jArr2[0] <= 0) {
            this.zza = jArr;
            this.zzb = jArr2;
        } else {
            int i10 = length2 + 1;
            long[] jArr3 = new long[i10];
            this.zza = jArr3;
            long[] jArr4 = new long[i10];
            this.zzb = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length2);
            System.arraycopy(jArr2, 0, jArr4, 1, length2);
        }
        this.zzc = j10;
    }

    public final long zze() {
        return this.zzc;
    }

    public final zzaby zzg(long j10) {
        if (!this.zzd) {
            zzacb zzacb = zzacb.zza;
            return new zzaby(zzacb, zzacb);
        }
        int zzc2 = zzfk.zzc(this.zzb, j10, true, true);
        zzacb zzacb2 = new zzacb(this.zzb[zzc2], this.zza[zzc2]);
        if (zzacb2.zzb != j10) {
            long[] jArr = this.zzb;
            if (zzc2 != jArr.length - 1) {
                int i10 = zzc2 + 1;
                return new zzaby(zzacb2, new zzacb(jArr[i10], this.zza[i10]));
            }
        }
        return new zzaby(zzacb2, zzacb2);
    }

    public final boolean zzh() {
        return this.zzd;
    }
}
