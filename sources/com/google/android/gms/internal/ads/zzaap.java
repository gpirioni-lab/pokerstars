package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzaap implements zzaca {
    public final int zza;
    public final int[] zzb;
    public final long[] zzc;
    public final long[] zzd;
    public final long[] zze;
    private final long zzf;

    public zzaap(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.zzb = iArr;
        this.zzc = jArr;
        this.zzd = jArr2;
        this.zze = jArr3;
        int length = iArr.length;
        this.zza = length;
        if (length > 0) {
            int i10 = length - 1;
            this.zzf = jArr2[i10] + jArr3[i10];
            return;
        }
        this.zzf = 0;
    }

    public final String toString() {
        int i10 = this.zza;
        String arrays = Arrays.toString(this.zzb);
        String arrays2 = Arrays.toString(this.zzc);
        String arrays3 = Arrays.toString(this.zze);
        String arrays4 = Arrays.toString(this.zzd);
        return "ChunkIndex(length=" + i10 + ", sizes=" + arrays + ", offsets=" + arrays2 + ", timeUs=" + arrays3 + ", durationsUs=" + arrays4 + ")";
    }

    public final long zze() {
        return this.zzf;
    }

    public final zzaby zzg(long j10) {
        int zzc2 = zzfk.zzc(this.zze, j10, true, true);
        zzacb zzacb = new zzacb(this.zze[zzc2], this.zzc[zzc2]);
        if (zzacb.zzb >= j10 || zzc2 == this.zza - 1) {
            return new zzaby(zzacb, zzacb);
        }
        int i10 = zzc2 + 1;
        return new zzaby(zzacb, new zzacb(this.zze[i10], this.zzc[i10]));
    }

    public final boolean zzh() {
        return true;
    }
}
