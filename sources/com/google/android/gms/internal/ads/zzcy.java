package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.util.Arrays;

public final class zzcy {
    public static final zzn zza = zzcx.zza;
    private static final String zze = Integer.toString(0, 36);
    private static final String zzf = Integer.toString(1, 36);
    public final int zzb = 1;
    public final String zzc;
    public final int zzd;
    private final zzam[] zzg;
    private int zzh;

    public zzcy(String str, zzam... zzamArr) {
        this.zzc = str;
        this.zzg = zzamArr;
        int zzb2 = zzcc.zzb(zzamArr[0].zzm);
        this.zzd = zzb2 == -1 ? zzcc.zzb(zzamArr[0].zzl) : zzb2;
        zzd(zzamArr[0].zzd);
        int i10 = zzamArr[0].zzf;
    }

    private static String zzd(@Nullable String str) {
        return (str == null || str.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzcy.class == obj.getClass()) {
            zzcy zzcy = (zzcy) obj;
            if (!this.zzc.equals(zzcy.zzc) || !Arrays.equals(this.zzg, zzcy.zzg)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzh;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = ((this.zzc.hashCode() + 527) * 31) + Arrays.hashCode(this.zzg);
        this.zzh = hashCode;
        return hashCode;
    }

    public final int zza(zzam zzam) {
        for (int i10 = 0; i10 <= 0; i10++) {
            if (zzam == this.zzg[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public final zzam zzb(int i10) {
        return this.zzg[i10];
    }

    public final zzcy zzc(String str) {
        return new zzcy(str, this.zzg);
    }
}
