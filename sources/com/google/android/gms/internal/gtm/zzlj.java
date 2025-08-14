package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzlj implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        zzqz zzqz;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length == 3) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        if (zzjx.zzg(zzrl.zzc(zzie, zzqzArr[0]))) {
            zzqz = zzrl.zzc(zzie, zzqzArr[1]);
        } else {
            zzqz = zzrl.zzc(zzie, zzqzArr[2]);
        }
        if (!(zzqz instanceof zzrd) || zzqz == zzrd.zze || zzqz == zzrd.zzd) {
            return zzqz;
        }
        throw new IllegalArgumentException("Illegal InternalType passed to Ternary.");
    }
}
