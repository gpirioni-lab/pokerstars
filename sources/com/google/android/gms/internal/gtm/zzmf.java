package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmf implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11 = true;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (r2 <= 0) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        for (zzrk zzrk : zzqzArr) {
            Preconditions.checkNotNull(zzrk);
            Preconditions.checkArgument(zzrk instanceof zzrk);
            zzie.zzc(zzrk.zzk(), zzrd.zze);
        }
        return zzrd.zze;
    }
}
