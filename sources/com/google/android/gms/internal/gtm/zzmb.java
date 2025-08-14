package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmb extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        zzrd zzrd;
        boolean z10 = true;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length > 1) {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (length <= 0) {
            zzrd = zzrd.zze;
        } else {
            zzrd = zzqzArr[0];
        }
        return new zzrd((zzqz) zzrd);
    }
}
