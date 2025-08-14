package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzls extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10 = true;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length <= 0) {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        return zzqzArr[length - 1];
    }
}
