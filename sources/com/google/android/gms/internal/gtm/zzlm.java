package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzlm extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        String zzk = zzqzArr[0].zzk();
        if (zzie.zzf(zzk)) {
            zzie.zze(zzk, zzqzArr[1]);
            return zzqzArr[1];
        }
        throw new IllegalStateException("Attempting to assign to undefined variable ".concat(String.valueOf(zzk)));
    }
}
