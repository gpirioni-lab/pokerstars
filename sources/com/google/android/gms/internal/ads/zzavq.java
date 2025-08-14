package com.google.android.gms.internal.ads;

import java.util.Comparator;

public final class zzavq implements Comparator {
    public zzavq(zzavr zzavr) {
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzavf zzavf = (zzavf) obj;
        zzavf zzavf2 = (zzavf) obj2;
        if (zzavf.zzd() >= zzavf2.zzd()) {
            if (zzavf.zzd() > zzavf2.zzd()) {
                return 1;
            }
            if (zzavf.zzb() >= zzavf2.zzb()) {
                if (zzavf.zzb() > zzavf2.zzb()) {
                    return 1;
                }
                float zza = (zzavf.zza() - zzavf.zzd()) * (zzavf.zzc() - zzavf.zzb());
                float zza2 = (zzavf2.zza() - zzavf2.zzd()) * (zzavf2.zzc() - zzavf2.zzb());
                if (zza <= zza2) {
                    if (zza < zza2) {
                        return 1;
                    }
                    return 0;
                }
            }
        }
        return -1;
    }
}
