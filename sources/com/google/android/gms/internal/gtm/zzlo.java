package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzlo extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10 = true;
        Preconditions.checkArgument(true);
        if (zzqzArr.length != 1) {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        for (zzqz zzc : zzqzArr[0].zzk()) {
            zzqz zzc2 = zzrl.zzc(zzie, zzc);
            if ((zzc2 instanceof zzrd) && (zzc2 == zzrd.zzb || zzc2 == zzrd.zzc || ((zzrd) zzc2).zzj())) {
                return zzc2;
            }
        }
        return zzrd.zze;
    }
}
