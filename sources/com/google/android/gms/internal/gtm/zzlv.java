package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzlv implements zzjw {
    private static zzic zza;

    public zzlv(zzic zzic) {
        zza = zzic;
    }

    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11 = true;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length != 1) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        return zza.zzc(zzqzArr[0].zzk());
    }
}
