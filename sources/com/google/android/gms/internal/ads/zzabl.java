package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

public final class zzabl {
    @Nullable
    public static zzbz zza(zzabc zzabc, boolean z10) throws IOException {
        zzaep zzaep;
        if (z10) {
            zzaep = null;
        } else {
            zzaep = zzaer.zza;
        }
        zzbz zza = new zzabs().zza(zzabc, zzaep);
        if (zza == null || zza.zza() == 0) {
            return null;
        }
        return zza;
    }

    public static zzabn zzb(zzfb zzfb) {
        zzfb.zzH(1);
        int zzn = zzfb.zzn();
        long zzc = (long) zzfb.zzc();
        long j10 = (long) zzn;
        int i10 = zzn / 18;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            long zzs = zzfb.zzs();
            if (zzs == -1) {
                jArr = Arrays.copyOf(jArr, i11);
                jArr2 = Arrays.copyOf(jArr2, i11);
                break;
            }
            jArr[i11] = zzs;
            jArr2[i11] = zzfb.zzs();
            zzfb.zzH(2);
            i11++;
        }
        zzfb.zzH((int) ((zzc + j10) - ((long) zzfb.zzc())));
        return new zzabn(jArr, jArr2);
    }
}
