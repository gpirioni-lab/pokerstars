package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzkv implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        zzqz zzc = zzrl.zzc(zzie, zzqzArr[0]);
        if (!zzjx.zzg(zzc)) {
            return zzc;
        }
        return zzrl.zzc(zzie, zzqzArr[1]);
    }
}
